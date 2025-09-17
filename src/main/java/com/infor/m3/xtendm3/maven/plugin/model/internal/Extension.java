package com.infor.m3.xtendm3.maven.plugin.model.internal;

import lombok.Builder;
import lombok.Data;
import lombok.Singular;

import java.util.Map;

@Data
@Builder
public class Extension {
  @Singular private Map<String, ProgramModule> programModules;
  @Singular private Map<String, Utility> utilities;
  @Singular private Map<String, Source> sources;
  private String type;
  private String uuid;
  private String tableName;
  private String active;
  private String dbCreated;
  private Long modified;
  private String modifiedBy;
  private Table table;
  private String description;
}
