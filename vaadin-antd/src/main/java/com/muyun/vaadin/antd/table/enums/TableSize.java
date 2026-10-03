package com.muyun.vaadin.antd.table.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 表格大小
 *
 * @author muyun
 **/
public enum TableSize implements IEnum<String> {

    /**
     * 大尺寸
     */
    LARGE("large"),

    /**
     * 中等尺寸
     */
    MIDDLE("middle"),

    /**
     * 小尺寸
     */
    SMALL("small");


    private final String value;

    TableSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TableSize fromValue(String value) {
        return IEnum.fromValue(value, TableSize.class);
    }

}