package com.infor.m3.xtendm3.maven.plugin.model.internal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TableIndexKey {
  private String name;
  private Boolean ascending;
}
