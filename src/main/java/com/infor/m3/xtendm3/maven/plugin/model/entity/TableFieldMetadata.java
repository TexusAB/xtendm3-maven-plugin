package com.infor.m3.xtendm3.maven.plugin.model.entity;

import com.infor.m3.xtendm3.maven.plugin.model.type.TableFieldType;
import lombok.Data;

@Data
public class TableFieldMetadata {
  private String name;
  private TableFieldType type;
  private Integer length;
  private Integer decimals;

}
