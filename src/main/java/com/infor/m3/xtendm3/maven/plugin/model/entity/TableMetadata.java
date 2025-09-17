package com.infor.m3.xtendm3.maven.plugin.model.entity;

import lombok.Data;

import java.util.List;

@Data
public class TableMetadata {
  private String name;
  private String description;
  private List<TableFieldMetadata> fields;
  private List<TableIndexMetadata> indexes;
}
