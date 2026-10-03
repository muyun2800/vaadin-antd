package com.muyun.vaadin.antd.table.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 设置列的对齐方式
 *
 * @author muyun
 **/
public enum TableColumnAlign implements IEnum<String> {

    /**
     * 左对齐
     */
    LEFT("left"),

    /**
     * 右对齐
     */
    RIGHT("right"),

    /**
     * 居中对齐
     */
    CENTER("center");


    private final String value;

    TableColumnAlign(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TableColumnAlign fromValue(String value) {
        return IEnum.fromValue(value, TableColumnAlign.class);
    }

}