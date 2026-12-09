// The conformance driver: one case a line in, one result a line out. Run by
// the conformance suite's runner/run.py; it calls the generated methods
// themselves through Dispatch.java.

import com.bynn.widar.Core;
import com.bynn.widar.Json;
import com.bynn.widar.Widar;
import com.bynn.widar.WidarException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Driver {
  @SuppressWarnings("unchecked")
  static Widar client(Map<String, Object> c) {
    Core.Builder b = Widar.builder();
    if (c.get("api_key") != null) b.apiKey((String) c.get("api_key"));
    if (c.get("base_url") != null) b.baseUrl((String) c.get("base_url"));
    if (c.get("timeout") != null) b.timeout(Duration.ofMillis((long) (((Number) c.get("timeout")).doubleValue() * 1000)));
    if (c.get("max_retries") != null) b.maxRetries(((Number) c.get("max_retries")).intValue());
    if (c.get("headers") != null) ((Map<String, Object>) c.get("headers")).forEach((k, v) -> b.header(k, (String) v));
    return b.build();
  }

  static Map<String, Object> encode(Object v) {
    Map<String, Object> m = new LinkedHashMap<>();
    if (v instanceof Core.Download) {
      Core.Download d = (Core.Download) v;
      m.put("kind", "binary");
      m.put("base64", Base64.getEncoder().encodeToString(d.data));
      m.put("content_type", d.contentType);
      m.put("file_name", d.fileName);
      m.put("headers", d.headers);
    } else {
      m.put("kind", "json");
      m.put("value", v);
    }
    return m;
  }

  @SuppressWarnings("unchecked")
  static Map<String, Object> run(Map<String, Object> c) {
    Widar client = client((Map<String, Object>) c.getOrDefault("client", Map.of()));
    Map<String, Object> h = (Map<String, Object>) c.get("helper");
    if (h != null) {
      Path p = Path.of((String) h.get("path"));
      if ("upload_file".equals(h.get("name"))) return encode(client.uploadFile(p, (String) h.getOrDefault("purpose", "document")));
      if ("mark_file".equals(h.get("name"))) return encode(client.markFile(p, (Map<String, Object>) h.get("params")));
      if ("verify_file".equals(h.get("name"))) return encode(client.verifyFile(p, (Map<String, Object>) h.get("params")));
      throw new IllegalArgumentException("unknown helper " + h.get("name"));
    }
    Map<String, Object> call = (Map<String, Object>) c.get("call");
    List<String> path = new ArrayList<>();
    for (Object x : (List<Object>) call.getOrDefault("path", List.of())) path.add((String) x);
    Map<String, Object> params = (Map<String, Object>) call.get("params");
    int repeat = call.get("repeat") == null ? 1 : ((Number) call.get("repeat")).intValue();
    Object result = null;
    for (int i = 0; i < repeat; i++) {
      Core.RequestOptions o = Core.RequestOptions.create();
      Map<String, Object> opts = (Map<String, Object>) call.get("options");
      if (opts != null) {
        if (opts.get("idempotency_key") != null) o.idempotencyKey((String) opts.get("idempotency_key"));
        if (opts.get("headers") != null) ((Map<String, Object>) opts.get("headers")).forEach((k, v) -> o.header(k, (String) v));
        if (opts.get("content_file") != null) {
          try {
            o.content(Files.readAllBytes(Path.of((String) opts.get("content_file"))), (String) opts.get("content_type"));
          } catch (IOException e) {
            throw new IllegalArgumentException("cannot read the case's content file: " + e.getMessage());
          }
        }
      }
      result = Dispatch.call(client, (String) call.get("operation"), path, params, o);
    }
    return encode(result);
  }

  static String className(WidarException e) {
    String n = e.getClass().getSimpleName();
    return n.endsWith("Exception") ? n.substring(0, n.length() - "Exception".length()) + "Error" : n;
  }

  @SuppressWarnings("unchecked")
  public static void main(String[] args) throws Exception {
    BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
    String line;
    while ((line = in.readLine()) != null) {
      Map<String, Object> c = (Map<String, Object>) Json.parse(line);
      Map<String, Object> out = new LinkedHashMap<>();
      try {
        Map<String, Object> r = run(c);
        out.put("ok", true);
        out.putAll(r);
      } catch (WidarException e) {
        Map<String, Object> err = new LinkedHashMap<>();
        err.put("class", className(e));
        err.put("is_base", true);
        err.put("status", e.status());
        err.put("code", e.code());
        err.put("message", e.getMessage());
        err.put("request_id", e.requestId());
        err.put("doc_url", e.docUrl());
        err.put("retry_after", e.retryAfter());
        err.put("issues", e.issues());
        err.put("details", e.details());
        out.put("ok", false);
        out.put("error", err);
      } catch (IllegalArgumentException | ClassCastException | NullPointerException e) {
        out.put("ok", false);
        out.put("error", Map.of("class", "ArgumentError", "message", String.valueOf(e.getMessage())));
      }
      out.put("id", c.get("id"));
      System.out.println(Json.write(out));
      System.out.flush();
    }
  }
}
