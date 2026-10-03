package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * https://developer.mozilla.org/zh-CN/docs/Web/CSS/Reference/Properties/clear
 *
 * @author muyun
 **/
public enum Clear implements IEnum<String> {

    /*
     *
     */
    NONE("none"),

    /*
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
    BOTH("both"),

    /**
     *
     */
    INHERIT("inherit"),


    /**
     *
     */
    INITIAL("initial");

    private String value;

    private Clear(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static Clear fromValue(String value) {
        return IEnum.fromValue(value, Clear.class);
    }

}