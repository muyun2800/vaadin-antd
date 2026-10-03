package com.muyun.vaadin.antd.watermark.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FontWeight implements IEnum<String> {

    /**
     *
     */
    NORMAL("normal"),

    /**
     *
     */
    LIGHT("light"),

    /**
     *
     */
    WEIGHT("weight");


    private final String value;

    FontWeight(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FontWeight fromValue(String value) {
        return IEnum.fromValue(value, FontWeight.class);
    }

}