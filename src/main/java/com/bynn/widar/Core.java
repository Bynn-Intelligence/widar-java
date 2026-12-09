package com.bynn.widar;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** The hand-written core: configuration, the request, retries and uploads. */
public abstract class Core {
  public static final String VERSION = "1.0.0";
  public static final String DEFAULT_BASE_URL = "https://api.widar.com";
  public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(60);
  public static final int DEFAULT_MAX_RETRIES = 2;
  private static final double MAX_WAIT = 60.0;
  private static final Map<String, String> CONTENT_TYPES = Map.ofEntries(
      Map.entry(".pdf", "application/pdf"), Map.entry(".jpg", "image/jpeg"), Map.entry(".jpeg", "image/jpeg"),
      Map.entry(".png", "image/png"), Map.entry(".gif", "image/gif"), Map.entry(".webp", "image/webp"),
      Map.entry(".avif", "image/avif"), Map.entry(".heic", "image/heic"), Map.entry(".heif", "image/heif"),
      Map.entry(".tif", "image/tiff"), Map.entry(".tiff", "image/tiff"), Map.entry(".mp3", "audio/mpeg"),
      Map.entry(".m4a", "audio/mp4"), Map.entry(".wav", "audio/wav"), Map.entry(".flac", "audio/flac"),
      Map.entry(".ogg", "audio/ogg"), Map.entry(".mp4", "video/mp4"), Map.entry(".mov", "video/quicktime"),
      Map.entry(".webm", "video/webm"), Map.entry(".txt", "text/plain"), Map.entry(".md", "text/markdown"),
      Map.entry(".c2pa", "application/c2pa"),
      Map.entry(".dng", "image/x-adobe-dng"),
      Map.entry(".jxl", "image/jxl"),
      Map.entry(".svg", "image/svg+xml"),
      Map.entry(".aac", "audio/aac"),
      Map.entry(".opus", "audio/opus"),
      Map.entry(".avi", "video/x-msvideo"),
      Map.entry(".markdown", "text/markdown"),
      Map.entry(".epub", "application/epub+zip"),
      Map.entry(".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"),
      Map.entry(".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"),
      Map.entry(".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"),
      Map.entry(".odt", "application/vnd.oasis.opendocument.text"),
      Map.entry(".ods", "application/vnd.oasis.opendocument.spreadsheet"),
      Map.entry(".odp", "application/vnd.oasis.opendocument.presentation"),
      Map.entry(".odg", "application/vnd.oasis.opendocument.graphics"),
      Map.entry(".oxps", "application/oxps"));

  /**
   * A file the API answered with: its bytes, type, name and the answer's
   * headers (lower-case names), which carry the ids of a marking.
   */
  public static final class Download {
    public final byte[] data;
    public final String contentType;
    public final String fileName;
    public final Map<String, String> headers;

    Download(byte[] data, String contentType, String fileName, Map<String, String> headers) {
      this.data = data;
      this.contentType = contentType;
      this.fileName = fileName;
      this.headers = headers;
    }
  }

  /** Options of one call. */
  public static final class RequestOptions {
    String idempotencyKey;
    final Map<String, String> headers = new LinkedHashMap<>();
    Duration timeout;
    byte[] content;
    String contentType;

    public static RequestOptions create() { return new RequestOptions(); }
    /**
     * A file's bytes as the call's body, sent as they are with their media
     * type; the params then go in the query. For a marking or a verification.
     */
    public RequestOptions content(byte[] data, String mediaType) { this.content = data; this.contentType = mediaType; return this; }
    /** The key that makes a write safe to repeat; one is made for every write that has none. */
    public RequestOptions idempotencyKey(String key) { this.idempotencyKey = key; return this; }
    public RequestOptions header(String name, String value) { headers.put(name, value); return this; }
    public RequestOptions timeout(Duration d) { this.timeout = d; return this; }
  }

  /** Builds a client. Every setting is optional. */
  public static final class Builder {
    String apiKey;
    String baseUrl;
    Duration timeout;
    Integer maxRetries;
    final Map<String, String> headers = new LinkedHashMap<>();

    /** The key; WIDAR_API_KEY when not given. */
    public Builder apiKey(String key) { this.apiKey = key; return this; }
    /** The address; WIDAR_BASE_URL, then the default. */
    public Builder baseUrl(String url) { this.baseUrl = url; return this; }
    public Builder timeout(Duration d) { this.timeout = d; return this; }
    public Builder maxRetries(int n) { this.maxRetries = n; return this; }
    public Builder header(String name, String value) { headers.put(name, value); return this; }
    public Widar build() { return new Widar(this); }
  }

  private final String apiKey;
  private final String baseUrl;
  private final Duration timeout;
  private final int maxRetries;
  private final Map<String, String> headers;
  private final HttpClient http;

  protected Core(Builder b) {
    this.apiKey = blank(b.apiKey) != null ? b.apiKey : blank(System.getenv("WIDAR_API_KEY"));
    String base = blank(b.baseUrl) != null ? b.baseUrl : blank(System.getenv("WIDAR_BASE_URL"));
    this.baseUrl = checkBaseUrl(base == null ? DEFAULT_BASE_URL : base);
    this.timeout = b.timeout == null ? DEFAULT_TIMEOUT : b.timeout;
    if (this.timeout.isZero() || this.timeout.isNegative()) throw new IllegalArgumentException("timeout must be above 0");
    this.maxRetries = b.maxRetries == null ? DEFAULT_MAX_RETRIES : b.maxRetries;
    if (this.maxRetries < 0) throw new IllegalArgumentException("maxRetries must be 0 or more");
    this.headers = new LinkedHashMap<>(b.headers);
    this.http = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NEVER).connectTimeout(this.timeout).build();
  }

  private static String blank(String s) {
    return s == null || s.isEmpty() ? null : s;
  }

  /** What stands in for an address that cannot be read, so cannot be cut. */
  static final String WITHHELD = "[address withheld]";

  /** An address's scheme, authority and path, at its start. */
  private static final Pattern ADDRESS = Pattern.compile("^([A-Za-z][A-Za-z0-9+.-]*)://([^/?#]*)([^?#]*)");

  /**
   * A character no address holds: a space or a control character, a quote, a backslash (an escape
   * in quoted text), and the others RFC 3986 leaves out.
   */
  private static final Pattern UNREADABLE = Pattern.compile("[\\x00-\\x20\\x7f\"<>\\\\^`{|}]");

  private static final Pattern USERINFO = Pattern.compile("[A-Za-z0-9._~%!$&'()*+,;=:-]*");
  private static final Pattern HOST = Pattern.compile("(?:\\[[A-Za-z0-9:._~%-]*\\]|[A-Za-z0-9._~%!$&'()*+,;=-]*)(?::[0-9]*)?");
  private static final Pattern PATH = Pattern.compile("[A-Za-z0-9._~%!$&'()*+,;=:@/-]*");

  /**
   * An address in an error's text: one already withheld; one in double quotes, read whole, escapes
   * and all; one with a user, read to its last @ before its path, spaces and all; or one written as
   * it is, up to a space, a quote or an angle bracket.
   */
  private static final Pattern URL_IN_TEXT = Pattern.compile(
      "[A-Za-z][A-Za-z0-9+.-]*://\\[address withheld\\]"
          + "|\"[A-Za-z][A-Za-z0-9+.-]*://(?:[^\"\\\\]|\\\\.)*\""
          + "|[A-Za-z][A-Za-z0-9+.-]*://[^/?#\"'<>\\r\\n]*@[^\\s\"'<>]*"
          + "|[A-Za-z][A-Za-z0-9+.-]*://[^\\s\"'<>]*");

  /**
   * One address cut to its scheme, host and path: never its user, query or fragment. An address
   * that does not read as one (a space, a control character or a second @ in it, a host or path no
   * address has) is withheld but for its scheme, since what in it is a user or a query cannot be
   * told.
   */
  static String redactUrl(String raw) {
    Matcher m = ADDRESS.matcher(raw == null ? "" : raw);
    if (!m.find()) return WITHHELD;
    String scheme = m.group(1);
    String authority = m.group(2);
    String cut = scheme + "://" + WITHHELD;
    if (UNREADABLE.matcher(raw).find()) return cut;
    int at = authority.lastIndexOf('@');
    if (at >= 0) {
      if (!USERINFO.matcher(authority.substring(0, at)).matches()) return cut;
      authority = authority.substring(at + 1);
    }
    if (!HOST.matcher(authority).matches() || !PATH.matcher(m.group(3)).matches()) return cut;
    return scheme + "://" + authority + m.group(3);
  }

  /**
   * The text with every address in it cut as {@link #redactUrl} cuts it: a signed address's query
   * (its signature), fragment and user never reach an error.
   */
  static String redactUrls(String text) {
    if (text == null) return "";
    return URL_IN_TEXT.matcher(text).replaceAll(r -> {
      String found = r.group();
      String cut = found.startsWith("\"") ? "\"" + redactUrl(found.substring(1, found.length() - 1)) + "\"" : redactUrl(found);
      return Matcher.quoteReplacement(cut);
    });
  }

  private static boolean isLoopback(String host) {
    return "localhost".equals(host) || "127.0.0.1".equals(host) || "[::1]".equals(host) || "::1".equals(host);
  }

  static String checkBaseUrl(String raw) {
    URI u;
    try {
      u = URI.create(raw);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("baseUrl is not an address: " + redactUrl(raw));
    }
    if (("https".equals(u.getScheme()) && u.getHost() != null) || ("http".equals(u.getScheme()) && isLoopback(u.getHost()))) {
      return raw.replaceAll("/+$", "");
    }
    throw new IllegalArgumentException("baseUrl must be https (http only on this machine), got " + redactUrl(raw));
  }

  private static String segment(String v) {
    return URLEncoder.encode(v, StandardCharsets.UTF_8).replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
  }

  private static String queryValue(Object v) {
    if (v instanceof Boolean) return ((Boolean) v) ? "true" : "false";
    if (v instanceof Iterable) {
      List<String> parts = new ArrayList<>();
      for (Object x : (Iterable<?>) v) parts.add(queryValue(x));
      return String.join(",", parts);
    }
    if (v instanceof Map) return Json.write(v);
    if (v instanceof Double || v instanceof Float || v instanceof Number) {
      String w = Json.write(v);
      return w;
    }
    return String.valueOf(v);
  }

  /** Calls one operation of the API by its id, "systems.get". */
  public Object request(String operation, List<String> path, Map<String, ?> params, RequestOptions options) {
    Operations.Operation op = Operations.ALL.get(operation);
    if (op == null) throw new IllegalArgumentException("no operation " + operation);
    if (path == null) path = List.of();
    if (path.size() != op.pathParams.size()) {
      throw new IllegalArgumentException(operation + " takes " + op.pathParams.size() + " path parameters, got " + path.size());
    }
    RequestOptions o = options == null ? new RequestOptions() : options;
    boolean read = op.method.equals("GET") || op.method.equals("DELETE");
    if (o.content != null && read) throw new IllegalArgumentException("a " + op.method + " call takes no content");
    String p = op.path;
    for (int k = 0; k < path.size(); k++) {
      String v = path.get(k);
      if (v == null || v.isEmpty()) throw new IllegalArgumentException(op.pathParams.get(k) + " is required");
      // a dot segment is folded away by URL parsers and a slash reaches
      // another route under the same key; no id holds either
      if (v.equals(".") || v.equals("..") || v.indexOf('/') >= 0 || v.indexOf('\\') >= 0) {
        throw new IllegalArgumentException(op.pathParams.get(k) + " is not an id: \"" + v + "\"");
      }
      p = p.replace("{" + op.pathParams.get(k) + "}", segment(v));
    }
    StringBuilder url = new StringBuilder(baseUrl).append(p);
    Map<String, String> sent = new LinkedHashMap<>();
    sent.put("User-Agent", "widar-java/" + VERSION);
    if (apiKey != null) sent.put("Authorization", "Bearer " + apiKey);
    byte[] body = null;
    if (read || o.content != null) {
      List<String> pairs = new ArrayList<>();
      if (params != null) {
        for (Map.Entry<String, ?> e : params.entrySet()) {
          if (e.getValue() == null) continue;
          pairs.add(segment(e.getKey()) + "=" + segment(queryValue(e.getValue())));
        }
      }
      if (!pairs.isEmpty()) url.append('?').append(String.join("&", pairs));
      if (o.content != null) {
        body = o.content;
        sent.put("Content-Type", o.contentType != null ? o.contentType : "application/octet-stream");
      }
    } else {
      body = Json.write(params == null ? Map.of() : params).getBytes(StandardCharsets.UTF_8);
      sent.put("Content-Type", "application/json");
    }
    if (!op.method.equals("GET")) sent.put("Idempotency-Key", o.idempotencyKey != null ? o.idempotencyKey : UUID.randomUUID().toString());
    sent.putAll(headers);
    sent.putAll(o.headers);
    Duration t = o.timeout != null ? o.timeout : timeout;
    HttpResponse<byte[]> r = send(op.method, url.toString(), sent, body, t);
    return parse(r);
  }

  private HttpResponse<byte[]> attempt(String method, String url, Map<String, String> headers, byte[] body, Duration t) {
    HttpRequest.Builder rb = HttpRequest.newBuilder(URI.create(url)).timeout(t)
        .method(method, body == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofByteArray(body));
    headers.forEach(rb::setHeader);
    try {
      return http.send(rb.build(), HttpResponse.BodyHandlers.ofByteArray());
    } catch (HttpTimeoutException e) {
      throw new WidarException.APITimeoutException("No answer within " + t.toMillis() / 1000.0 + " seconds.", e);
    } catch (IOException e) {
      throw new WidarException.APIConnectionException("Could not reach the API: " + redactUrls(e.toString()), e);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new WidarException.APIConnectionException("Interrupted.", e);
    }
  }

  private static boolean shouldRetry(HttpResponse<byte[]> r) {
    String mark = r.headers().firstValue("x-widar-should-retry").orElse("").toLowerCase(Locale.ROOT);
    if (mark.equals("true")) return true;
    if (mark.equals("false")) return false;
    return r.statusCode() == 408 || r.statusCode() == 429 || r.statusCode() >= 500;
  }

  static double waitOf(HttpHeaders h, int attempt) {
    if (h != null) {
      String ms = h.firstValue("retry-after-ms").orElse(null);
      if (ms != null) {
        try { return Math.min(Math.max(Double.parseDouble(ms) / 1000.0, 0), MAX_WAIT); } catch (NumberFormatException ignored) { }
      }
      String ra = h.firstValue("retry-after").orElse(null);
      if (ra != null) {
        try { return Math.min(Math.max(Double.parseDouble(ra), 0), MAX_WAIT); } catch (NumberFormatException ignored) { }
        try {
          ZonedDateTime at = ZonedDateTime.parse(ra, DateTimeFormatter.RFC_1123_DATE_TIME);
          double s = (at.toInstant().toEpochMilli() - System.currentTimeMillis()) / 1000.0;
          return Math.min(Math.max(s, 0), MAX_WAIT);
        } catch (RuntimeException ignored) { }
      }
    }
    double base = Math.min(0.5 * Math.pow(2, attempt), 8);
    return base * (0.5 + ThreadLocalRandom.current().nextDouble() * 0.5);
  }

  private static void sleep(double seconds) {
    try {
      Thread.sleep((long) (seconds * 1000));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new WidarException.APIConnectionException("Interrupted.", e);
    }
  }

  private HttpResponse<byte[]> send(String method, String url, Map<String, String> headers, byte[] body, Duration t) {
    for (int attempt = 0; ; attempt++) {
      HttpResponse<byte[]> r = null;
      WidarException failure;
      boolean retry;
      try {
        r = attempt(method, url, headers, body, t);
        if (r.statusCode() >= 200 && r.statusCode() < 300) return r;
        failure = WidarException.fromResponse(r.statusCode(), r.headers(), r.body());
        retry = shouldRetry(r);
      } catch (WidarException.APIConnectionException e) {
        failure = e;
        retry = true;
      }
      if (retry && attempt < maxRetries) {
        sleep(waitOf(r == null ? null : r.headers(), attempt));
        continue;
      }
      throw failure;
    }
  }

  private static Object parse(HttpResponse<byte[]> r) {
    if (r.statusCode() == 204 || r.body().length == 0) return null;
    String kind = r.headers().firstValue("content-type").orElse("").split(";")[0].trim().toLowerCase(Locale.ROOT);
    if (kind.equals("application/json") || kind.endsWith("+json")) {
      try {
        return Json.parse(new String(r.body(), StandardCharsets.UTF_8));
      } catch (RuntimeException e) {
        throw new WidarException("The API answered " + r.statusCode() + " with a body that is not JSON.", r.statusCode(), null);
      }
    }
    Map<String, String> headers = new LinkedHashMap<>();
    r.headers().map().forEach((k, v) -> {
      if (!v.isEmpty()) headers.put(k.toLowerCase(Locale.ROOT), String.join(", ", v));
    });
    return new Download(r.body(), kind.isEmpty() ? "application/octet-stream" : kind, fileNameOf(r.headers().firstValue("content-disposition").orElse(null)), headers);
  }

  private static String fileNameOf(String disposition) {
    if (disposition == null) return null;
    for (String part : disposition.split(";")) {
      String p = part.trim();
      if (p.toLowerCase(Locale.ROOT).startsWith("filename=")) return p.substring(9).trim().replaceAll("^\"|\"$", "");
    }
    return null;
  }

  private static String contentTypeOf(String name) {
    int dot = name.lastIndexOf('.');
    String ext = dot < 0 ? "" : name.substring(dot).toLowerCase(Locale.ROOT);
    return CONTENT_TYPES.getOrDefault(ext, "application/octet-stream");
  }

  private static String digest(String algorithm, byte[] data) {
    try {
      return Base64.getEncoder().encodeToString(MessageDigest.getInstance(algorithm).digest(data));
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException(e);
    }
  }

  private static byte[] read(Path path) {
    try {
      return Files.readAllBytes(path);
    } catch (IOException e) {
      throw new IllegalArgumentException("cannot read " + path + ": " + e.getMessage());
    }
  }

  /**
   * Marks, signs and timestamps one file (markings.create): its bytes sent
   * as they are, the params (system among them) in the query. Answers the
   * marked file as a {@link Download}, its ids in the headers
   * (widar-mark-id, widar-manifest-id, widar-timestamp-id).
   */
  public Object markFile(Path path, Map<String, ?> params) {
    return request("markings.create", List.of(), params, RequestOptions.create().content(read(path), contentTypeOf(path.getFileName().toString())));
  }

  /** Verifies one file (verifications.create): its bytes sent as they are, the params in the query. */
  public Object verifyFile(Path path, Map<String, ?> params) {
    return request("verifications.create", List.of(), params, RequestOptions.create().content(read(path), contentTypeOf(path.getFileName().toString())));
  }

  /**
   * Uploads one file and answers its upload: "upload_id" to name in a
   * marking batch (purpose document, the default), a check of a large file (verification) or a long audio or video marking (marking).
   */
  @SuppressWarnings("unchecked")
  public Map<String, Object> uploadFile(Path path, String purpose) {
    byte[] data = read(path);
    Map<String, Object> file = new LinkedHashMap<>();
    file.put("file_name", path.getFileName().toString());
    file.put("content_type", contentTypeOf(path.getFileName().toString()));
    file.put("byte_size", (long) data.length);
    file.put("checksum", digest("MD5", data));
    file.put("sha256", digest("SHA-256", data));
    Map<String, Object> params = new LinkedHashMap<>();
    params.put("purpose", purpose == null ? "document" : purpose);
    params.put("files", List.of(file));
    Map<String, Object> answer = (Map<String, Object>) request("uploads.create", List.of(), params, null);
    Map<String, Object> upload = (Map<String, Object>) ((List<Object>) answer.get("uploads")).get(0);
    put(upload, data);
    return upload;
  }

  @SuppressWarnings("unchecked")
  private void put(Map<String, Object> upload, byte[] data) {
    String url = String.valueOf(upload.get("url"));
    URI u;
    try {
      u = URI.create(url);
    } catch (IllegalArgumentException e) {
      throw new WidarException("The upload address is not an address; nothing was sent.", null, "upload_failed");
    }
    // An https address with no host is refused here: the request would refuse it with its whole text, signature and all.
    if (!(("https".equals(u.getScheme()) && u.getHost() != null) || ("http".equals(u.getScheme()) && isLoopback(u.getHost())))) {
      throw new WidarException("The upload address is not https; nothing was sent.", null, "upload_failed");
    }
    Map<String, String> h = new LinkedHashMap<>();
    Object given = upload.get("headers");
    if (given instanceof Map) ((Map<String, Object>) given).forEach((k, v) -> h.put(k, String.valueOf(v)));
    for (int attempt = 0; ; attempt++) {
      HttpResponse<byte[]> r = null;
      WidarException failure;
      boolean retry;
      try {
        r = attempt("PUT", url, h, data, timeout);
        if (r.statusCode() >= 200 && r.statusCode() < 300) return;
        failure = new WidarException("The storage refused the file (" + r.statusCode() + ").", r.statusCode(), "upload_failed");
        retry = r.statusCode() >= 500 || r.statusCode() == 429;
      } catch (WidarException.APIConnectionException e) {
        failure = new WidarException("Could not reach the storage: " + redactUrls(e.getMessage()), null, "upload_failed", null, null, null, null, null, e);
        retry = true;
      }
      if (retry && attempt < maxRetries) {
        sleep(waitOf(r == null ? null : r.headers(), attempt));
        continue;
      }
      throw failure;
    }
  }
}
