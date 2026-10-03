package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 布局, horizontal | vertical
 *
 * @author muyun
 **/
public enum Layout implements IEnum<String> {

    /**
     * 水平布局
     */
    HORIZONTAL("horizontal"),

    /**
     * 竖直布局
     */
    VERTICAL("vertical");


    private final String value;

    Layout(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Layout fromValue(String value) {
        return IEnum.fromValue(value, Layout.class);
    }

}