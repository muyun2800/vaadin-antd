package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 主题颜色
 *
 * @author muyun
 **/
public enum ThemeType implements IEnum<String> {

    /**
     *
     */
    LIGHT("light"),

    /**
     *
     */
    DARK("dark");


    private final String value;

    ThemeType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ThemeType fromValue(String value) {
        return IEnum.fromValue(value, ThemeType.class);
    }

}
