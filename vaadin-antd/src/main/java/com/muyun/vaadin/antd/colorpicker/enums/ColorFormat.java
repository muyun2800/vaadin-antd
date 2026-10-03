package com.muyun.vaadin.antd.colorpicker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 颜色格式
 *
 * @author muyun
 **/
public enum ColorFormat implements IEnum<String> {

    /**
     * RGB格式
     */
    RGB("rgb"),

    /**
     * 十六进制格式
     */
    HEX("hex"),

    /**
     * HSB格式
     */
    HSB("hsb");


    private final String value;

    ColorFormat(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ColorFormat fromValue(String value) {
        return IEnum.fromValue(value, ColorFormat.class);
    }

}