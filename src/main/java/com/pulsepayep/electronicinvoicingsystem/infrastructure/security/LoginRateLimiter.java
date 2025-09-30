package com.pulsepayep.electronicinvoicingsystem.infrastructure.security;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LoginRateLimiter {
  private final ConcurrentHashMap<String, Counter> counters = new ConcurrentHashMap<>();

  @Value("${app.rate-limit.login.max-attempts}")
  private int maxAttempts;

  @Value("${app.rate-limit.login.window-seconds}")
  private int windowSeconds;

  public boolean isBlocked(String key) {
    Instant now = Instant.now();
    AtomicInteger latestAttempt = new AtomicInteger();

    counters.compute(
        key,
        (k, c) -> {
          if (c == null || Duration.between(c.windowStart, now).getSeconds() >= windowSeconds) {
            c = new Counter(now);
          }
          latestAttempt.set(c.attempts.incrementAndGet());
          return c;
        });

    return latestAttempt.get() > maxAttempts;
  }
}
