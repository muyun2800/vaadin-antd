package com.muyun.vaadin.antd.progress.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum StrokeLinecap implements IEnum<String> {

    /**
     *
     */
    ROUND("round"),

    /**
     *
     */
    BUTT("butt"),

    /**
     *
     */
    SQUARE("square");


    private final String value;

    StrokeLinecap(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static StrokeLinecap fromValue(String value) {
        return IEnum.fromValue(value, StrokeLinecap.class);
    }

}