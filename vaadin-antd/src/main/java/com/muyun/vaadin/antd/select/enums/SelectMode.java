package com.muyun.vaadin.antd.select.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 用于设置 Select 的模式为多选或标签
 *
 * @author muyun
 **/
public enum SelectMode implements IEnum<String> {

    /**
     * 多选模式
     */
    MULTIPLE("multiple"),

    /**
     * 标签模式
     */
    TAGS("tags");


    private final String value;

    SelectMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SelectMode fromValue(String value) {
        return IEnum.fromValue(value, SelectMode.class);
    }

}