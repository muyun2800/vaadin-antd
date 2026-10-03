package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum Visibility implements IEnum<String> {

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
    COLLAPSE("collapse"),

    /*
     *
     */
    INITIAL("initial"),

    /*
     *
     */
    INHERIT("inherit");

    private String value;

    private Visibility(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static Visibility fromValue(String value) {
        return IEnum.fromValue(value, Visibility.class);
    }

}