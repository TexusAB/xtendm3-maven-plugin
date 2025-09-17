package com.infor.m3.xtendm3.maven.plugin.model.entity;

import com.infor.m3.xtendm3.maven.plugin.model.type.TableOrderType;
import lombok.Data;

@Data
public class TableKeyMetadata {
  private String name;
  private TableOrderType order;
}
