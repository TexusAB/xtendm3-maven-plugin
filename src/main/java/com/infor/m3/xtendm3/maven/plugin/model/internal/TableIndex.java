package com.infor.m3.xtendm3.maven.plugin.model.internal;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TableIndex {
  private String name;
  private List<TableIndexKey> keys;
  private Boolean unique;
}
