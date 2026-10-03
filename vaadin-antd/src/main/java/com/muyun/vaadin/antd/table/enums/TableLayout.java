package com.muyun.vaadin.antd.table.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 表格元素的 table-layout 属性，设为 fixed 表示内容不会影响列的布局
 *
 * @author muyun
 **/
public enum TableLayout implements IEnum<String> {

    /**
     * 自动布局
     */
    AUTO("auto"),

    /**
     * 固定布局
     */
    FIXED("fixed");


    private final String value;

    TableLayout(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TableLayout fromValue(String value) {
        return IEnum.fromValue(value, TableLayout.class);
    }

}