package com.muyun.vaadin.antd.colorpicker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 颜色模式
 *
 * @author muyun
 **/
public enum ColorMode implements IEnum<String> {

    /**
     * 单色模式
     */
    SINGLE("single"),

    /**
     * 渐变模式
     */
    GRADIENT("gradient");


    private final String value;

    ColorMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ColorMode fromValue(String value) {
        return IEnum.fromValue(value, ColorMode.class);
    }

}