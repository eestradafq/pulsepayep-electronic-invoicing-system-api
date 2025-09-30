package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.handler;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ExceptionPayload {
  private String code;
  private String message;
  private String recommendation;
  private String traceId;
  private String timestamp;
}
