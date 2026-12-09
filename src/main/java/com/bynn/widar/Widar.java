package com.bynn.widar;

/**
 * A client of the widar API: one method per operation, typed errors,
 * retries with idempotency keys, and file helpers. Safe to share between
 * threads.
 *
 * <pre>{@code
 * Widar widar = new Widar(); // reads WIDAR_API_KEY
 * Core.Download marked = (Core.Download) widar.markFile(Path.of("image.png"), Map.of("system", "sys_1"));
 * marked.headers.get("widar-mark-id");
 * }</pre>
 *
 * Every answer is the API's JSON as sent ({@code Map}, {@code List},
 * numbers exactly as written), a {@link Core.Download} for a file, or null
 * for an empty answer.
 */
public final class Widar extends Api {
  /** A client with every setting from the environment and the defaults. */
  public Widar() {
    this(new Builder());
  }

  Widar(Builder b) {
    super(b);
  }

  public static Builder builder() {
    return new Builder();
  }
}
