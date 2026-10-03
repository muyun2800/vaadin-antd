package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum Position implements IEnum<String> {

    /*
     *
     */
    STATIC("static"),

    /*
     *
     */
    RELATIVE("relative"),

    /*
     *
     */
    ABSOLUTE("absolute"),

    /*
     *
     */
    FIXED("fixed"),

    /*
     *
     */
    STICKY("sticky");

    private String value;

    private Position(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static Position fromValue(String value) {
        return IEnum.fromValue(value, Position.class);
    }

}