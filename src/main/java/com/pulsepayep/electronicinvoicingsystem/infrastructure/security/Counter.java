package com.pulsepayep.electronicinvoicingsystem.infrastructure.security;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

class Counter {
  final AtomicInteger attempts = new AtomicInteger(0);
  volatile Instant windowStart;

  Counter(Instant start) {
    this.windowStart = start;
  }
}
