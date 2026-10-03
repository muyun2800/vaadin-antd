package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FontWeight implements IEnum<String> {

    /*
     *
     */
    NORMAL("normal"),

    /*
     *
     */
    LIGHTER("lighter"),

    /*
     *
     */
    BOLD("bold"),

    /*
     *
     */
    BOLDER("bolder"),

    /*
     *
     */
    INITIAL("initial"),

    /*
     *
     */
    INHERIT("inherit");

    private String value;

    private FontWeight(String value) {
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