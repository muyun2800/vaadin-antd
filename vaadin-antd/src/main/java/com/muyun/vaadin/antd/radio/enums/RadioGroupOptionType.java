package com.muyun.vaadin.antd.radio.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum RadioGroupOptionType implements IEnum<String> {

    /**
     *
     */
    DEFAULT("default"),

    /**
     *
     */
    BUTTON("button");


    private final String value;

    RadioGroupOptionType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RadioGroupOptionType fromValue(String value) {
        return IEnum.fromValue(value, RadioGroupOptionType.class);
    }

}