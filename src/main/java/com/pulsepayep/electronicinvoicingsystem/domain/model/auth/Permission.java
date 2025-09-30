package com.pulsepayep.electronicinvoicingsystem.domain.model.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
  private Long id;
  private String name;
  private String description;
  private String moduleName;
  private String actionType;
  private String resource;
}
