package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum WhiteSpace implements IEnum<String> {

    /*
     *
     */
    NORMAL("normal"),

    /*
     *
     */
    NOWRAP("nowrap"),

    /*
     *
     */
    PRE("pre"),

    /*
     *
     */
    PRE_LINE("pre-line"),

    /*
     *
     */
    PRE_WRAP("pre-wrap"),

    /*
     *
     */
    BREAK_SPACES("break-spaces"),

    /*
     *
     */
    INITIAL("initial"),

    /*
     *
     */
    INHERIT("inherit");

    private String value;

    private WhiteSpace(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static WhiteSpace fromValue(String value) {
        return IEnum.fromValue(value, WhiteSpace.class);
    }

}