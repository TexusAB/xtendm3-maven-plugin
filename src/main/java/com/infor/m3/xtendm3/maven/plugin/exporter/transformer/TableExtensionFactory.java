package com.infor.m3.xtendm3.maven.plugin.exporter.transformer;

import com.infor.m3.xtendm3.maven.plugin.model.entity.BaseExtensionMetadata;
import com.infor.m3.xtendm3.maven.plugin.model.entity.TableExtensionMetadata;
import com.infor.m3.xtendm3.maven.plugin.model.entity.TableFieldMetadata;
import com.infor.m3.xtendm3.maven.plugin.model.entity.TableIndexMetadata;
import com.infor.m3.xtendm3.maven.plugin.model.entity.TableKeyMetadata;
import com.infor.m3.xtendm3.maven.plugin.model.internal.Extension;
import com.infor.m3.xtendm3.maven.plugin.model.internal.Table;
import com.infor.m3.xtendm3.maven.plugin.model.internal.TableIndex;
import com.infor.m3.xtendm3.maven.plugin.model.internal.TableField;
import com.infor.m3.xtendm3.maven.plugin.model.internal.TableIndexKey;
import com.infor.m3.xtendm3.maven.plugin.model.type.TableFieldType;
import com.infor.m3.xtendm3.maven.plugin.model.type.TableOrderType;
import org.apache.maven.plugin.MojoFailureException;

import java.io.File;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TableExtensionFactory implements ExtensionFactory  {
    @Override
    public Extension create(BaseExtensionMetadata extensionMetadata, File extension) throws MojoFailureException {
        TableExtensionMetadata metadata = (TableExtensionMetadata) extensionMetadata;
        List<TableIndex> indexes = buildIndexes(metadata.getIndexes());
        List<TableField> fields = buildFields(metadata.getFields());
        Table table = buildTable(metadata, indexes, fields);
        return buildExtension(metadata, table);
    }
    private List<TableField> buildFields(List<TableFieldMetadata> fieldsMetadata) {
        List<TableField> fields = new ArrayList<>();
        if(fieldsMetadata == null) {
            return fields;
        }
        for (TableFieldMetadata fieldMetadata : fieldsMetadata) {
            if(fieldMetadata.getType() == TableFieldType.DECIMAL) {
                fields.add(TableField.builder()
                        .name(fieldMetadata.getName())
                        .length(fieldMetadata.getLength())
                        .nrOfDecimals(fieldMetadata.getDecimals())
                        .dataType(fieldMetadata.getType())
                        .build());
            } else {
                fields.add(TableField.builder()
                        .name(fieldMetadata.getName())
                        .length(fieldMetadata.getLength())
                        .dataType(fieldMetadata.getType() == TableFieldType.STRING ? TableFieldType.CHAR : fieldMetadata.getType())
                        .build());
            }

        }
        return fields;
    }
    private List<TableIndex> buildIndexes(List<TableIndexMetadata> indexesMetadata) {
        List<TableIndex> indexes = new ArrayList<>();
        if(indexesMetadata == null) {
            return indexes;
        }
        for (TableIndexMetadata indexMetadata : indexesMetadata) {
            List<TableIndexKey> keys = buildIndexKey(indexMetadata.getKeys());
            indexes.add(TableIndex.builder()
                    .name(indexMetadata.getName())
                    .keys(keys)
                    .unique(indexMetadata.getUnique())
                    .build());
        }
        return indexes;
    }
    private List<TableIndexKey> buildIndexKey(List<TableKeyMetadata> keysMetadata) {
        List<TableIndexKey> keys = new ArrayList<>();
        if(keysMetadata == null) {
            return keys;
        }
        for (TableKeyMetadata keyMetadata : keysMetadata) {
            keys.add(TableIndexKey.builder()
                    .name(keyMetadata.getName())
                    .ascending(keyMetadata.getOrder() == TableOrderType.ASCENDING ? true : false)
                    .build());
        }
        return keys;
    }

    private Table buildTable(TableExtensionMetadata metadata, List<TableIndex> indexes, List<TableField> fields) {
        return Table.builder()
                .name(metadata.getName())
                .description("CUSTOM DATABASE TABLE")
                .indexes(indexes)
                .fields(fields)
                .build();
    }

    private Extension buildExtension(TableExtensionMetadata metadata, Table table) {
        return Extension.builder()
                .type("DYNAMIC_TABLE")
                .uuid(UUID.randomUUID().toString())
                .tableName(metadata.getName())
                .active("1")
                .dbCreated("1")
                .modified(Instant.now().toEpochMilli())
                .modifiedBy("XTENDM3DEV")
                .table(table)
                .description(metadata.getDescription())
                .build();
    }
}
