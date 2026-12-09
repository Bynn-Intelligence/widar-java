package com.bynn.widar;

import java.net.http.HttpHeaders;
import java.util.List;
import java.util.Map;

/**
 * The base of every error the SDK throws. {@link #status()} is null when no
 * answer came. Its subclasses, one a kind of answer, are nested here.
 */
public class WidarException extends RuntimeException {
  private final Integer status;
  private final String code;
  private final String requestId;
  private final String docUrl;
  private final List<Object> issues;
  private final Map<String, Object> details;
  private final Double retryAfter;

  public WidarException(String message, Integer status, String code, String requestId, String docUrl, List<Object> issues, Map<String, Object> details, Double retryAfter, Throwable cause) {
    super(message, cause);
    this.status = status;
    this.code = code;
    this.requestId = requestId;
    this.docUrl = docUrl;
    this.issues = issues;
    this.details = details;
    this.retryAfter = retryAfter;
  }

  public WidarException(String message, Integer status, String code) {
    this(message, status, code, null, null, null, null, null, null);
  }

  public Integer status() { return status; }
  public String code() { return code; }
  public String requestId() { return requestId; }
  public String docUrl() { return docUrl; }
  public List<Object> issues() { return issues; }
  public Map<String, Object> details() { return details; }
  /** The wait the API asked for, in seconds; null when none. */
  public Double retryAfter() { return retryAfter; }

  private static final class F {
    String m; Integer s; String c; String r; String d; List<Object> i; Map<String, Object> det; Double ra; Throwable cause;
  }

  /** 400: the call is not well formed. */
  public static class BadRequestException extends WidarException { BadRequestException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 401: no key, or a key the API does not accept. */
  public static class AuthenticationException extends WidarException { AuthenticationException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 402: the workspace has nothing left to pay with. */
  public static class InsufficientCreditException extends WidarException { InsufficientCreditException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 403: the key or its workspace may not make this call. */
  public static class PermissionDeniedException extends WidarException { PermissionDeniedException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 404: no such object in this workspace and mode. */
  public static class NotFoundException extends WidarException { NotFoundException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 409: the object is not in a state that allows the call. */
  public static class ConflictException extends WidarException { ConflictException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 413: the body or the file is too large. */
  public static class RequestTooLargeException extends WidarException { RequestTooLargeException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 422: a value does not fit; issues says which. */
  public static class ValidationException extends WidarException { ValidationException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 429: too many calls; wait retryAfter seconds. */
  public static class RateLimitException extends WidarException { RateLimitException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** 503: not now; wait retryAfter seconds. */
  public static class ServiceUnavailableException extends WidarException { ServiceUnavailableException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** Any other 5xx. */
  public static class ServerException extends WidarException { ServerException(F f) { super(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, f.cause); } }
  /** The API could not be reached; no answer came. */
  public static class APIConnectionException extends WidarException {
    public APIConnectionException(String message, Throwable cause) { super(message, null, null, null, null, null, null, null, cause); }
  }
  /** No answer came within the timeout. */
  public static class APITimeoutException extends APIConnectionException {
    public APITimeoutException(String message, Throwable cause) { super(message, cause); }
  }

  static Double retryAfterOf(HttpHeaders h) {
    String ms = h.firstValue("retry-after-ms").orElse(null);
    if (ms != null) {
      try { return Double.parseDouble(ms) / 1000.0; } catch (NumberFormatException ignored) { }
    }
    String ra = h.firstValue("retry-after").orElse(null);
    if (ra != null) {
      try { return Double.parseDouble(ra); } catch (NumberFormatException ignored) { }
    }
    return null;
  }

  @SuppressWarnings("unchecked")
  static WidarException fromResponse(int status, HttpHeaders headers, byte[] body) {
    F f = new F();
    f.s = status;
    f.r = headers.firstValue("x-request-id").orElse(headers.firstValue("x-widar-request-id").orElse(null));
    f.ra = retryAfterOf(headers);
    Object parsed = null;
    try {
      parsed = body.length == 0 ? null : Json.parse(new String(body, java.nio.charset.StandardCharsets.UTF_8));
    } catch (RuntimeException ignored) {
      parsed = null;
    }
    Object err = parsed instanceof Map ? ((Map<String, Object>) parsed).get("error") : null;
    if (err instanceof Map) {
      Map<String, Object> e = (Map<String, Object>) err;
      f.m = e.get("message") instanceof String ? (String) e.get("message") : "";
      f.c = e.get("code") instanceof String ? (String) e.get("code") : null;
      f.d = e.get("doc_url") instanceof String ? (String) e.get("doc_url") : null;
      f.i = e.get("issues") instanceof List ? (List<Object>) e.get("issues") : null;
      f.det = e.get("details") instanceof Map ? (Map<String, Object>) e.get("details") : null;
    } else {
      f.m = "The API answered " + status + " with no error body.";
    }
    switch (status) {
      case 400: return new BadRequestException(f);
      case 401: return new AuthenticationException(f);
      case 402: return new InsufficientCreditException(f);
      case 403: return new PermissionDeniedException(f);
      case 404: return new NotFoundException(f);
      case 409: return new ConflictException(f);
      case 413: return new RequestTooLargeException(f);
      case 422: return new ValidationException(f);
      case 429: return new RateLimitException(f);
      case 503: return new ServiceUnavailableException(f);
      default:
        if (status >= 500) return new ServerException(f);
        return new WidarException(f.m, f.s, f.c, f.r, f.d, f.i, f.det, f.ra, null);
    }
  }
}
