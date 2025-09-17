package com.infor.m3.xtendm3.maven.plugin.model.type;

public enum TableOrderType {
  ASCENDING("ASCENDING"), DESCENDING("DESCENDING");
  private final String code;

  TableOrderType(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}
