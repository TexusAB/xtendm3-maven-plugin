package com.infor.m3.xtendm3.maven.plugin.model.entity;

import lombok.Data;

import java.util.List;

@Data
public class TableIndexMetadata {
  private String name;
  private Boolean unique;
  private List<TableKeyMetadata> keys;
}
