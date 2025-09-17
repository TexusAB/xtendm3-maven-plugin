package com.infor.m3.xtendm3.maven.plugin.model.type;

public enum TableFieldType {
  DECIMAL("DECIMAL"), STRING("STRING"), CHAR("CHAR");
  private final String code;

  TableFieldType(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}
