package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 形态变体
 *
 * @author muyun
 **/
public enum Variant implements IEnum<String> {

    /**
     * 外边框样式
     */
    OUTLINED("outlined"),

    /**
     * 无边框样式
     */
    BORDERLESS("borderless"),

    /**
     * 填充样式
     */
    FILLED("filled"),

    /**
     * 下划线样式
     */
    UNDERLINED("underlined");


    private final String value;

    Variant(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Variant fromValue(String value) {
        return IEnum.fromValue(value, Variant.class);
    }

}