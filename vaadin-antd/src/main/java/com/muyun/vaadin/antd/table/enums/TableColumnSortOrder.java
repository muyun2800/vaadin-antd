package com.muyun.vaadin.antd.table.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum TableColumnSortOrder implements IEnum<String> {


    /**
     *
     */
    ASCEND("ascend"),

    /**
     *
     */
    DESCEND("descend");


    private String value;

    private TableColumnSortOrder(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static TableColumnSortOrder fromValue(String value) {
        return IEnum.fromValue(value, TableColumnSortOrder.class);
    }

}