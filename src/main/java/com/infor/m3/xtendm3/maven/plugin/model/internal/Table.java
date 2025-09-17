package com.infor.m3.xtendm3.maven.plugin.model.internal;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Table {
    private String name;
    private String description;
    private List<TableIndex> indexes;
    private List<TableField> fields;
}
