package com.infor.m3.xtendm3.maven.plugin.model.internal;

import com.infor.m3.xtendm3.maven.plugin.model.type.TableFieldType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TableField {
  private String name;
  private int length;
  private int nrOfDecimals;
  private TableFieldType dataType;
}
