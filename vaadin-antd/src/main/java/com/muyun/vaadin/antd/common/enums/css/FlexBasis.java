package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FlexBasis implements IEnum<String> {

    /*
     *
     */
    AUTO("auto"),

    /*
     *
     */
    MAX_CONTENT("max-content"),

    /*
     *
     */
    MIN_CONTENT("min-content"),

    /*
     *
     */
    FIT_CONTENT("fit-content"),

    /*
     *
     */
    CONTENT("content"),

    /*
     *
     */
    INITIAL("initial");

    private String value;

    private FlexBasis(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static FlexBasis fromValue(String value) {
        return IEnum.fromValue(value, FlexBasis.class);
    }

}