package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum Overflow implements IEnum<String> {

    /*
     *
     */
    VISIBLE("visible"),

    /*
     *
     */
    HIDDEN("hidden"),

    /*
     *
     */
    CLIP("clip"),

    /*
     *
     */
    SCROLL("scroll"),

    /*
     *
     */
    AUTO("auto"),

    /*
     *
     */
    INITIAL("initial"),

    /*
     *
     */
    INHERIT("inherit");

    private String value;

    private Overflow(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static Overflow fromValue(String value) {
        return IEnum.fromValue(value, Overflow.class);
    }

}