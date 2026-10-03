package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum TextAlign implements IEnum<String> {

    /**
     *
     */
    LEFT("left"),

    /**
     *
     */
    RIGHT("right"),

    /**
     *
     */
    CENTER("center"),

    /**
     *
     */
    JUSTIFY("justify"),

    /**
     *
     */
    INITIAL("initial"),

    /**
     *
     */
    INHERIT("inherit");

    private String value;

    private TextAlign(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static TextAlign fromValue(String value) {
        return IEnum.fromValue(value, TextAlign.class);
    }

}