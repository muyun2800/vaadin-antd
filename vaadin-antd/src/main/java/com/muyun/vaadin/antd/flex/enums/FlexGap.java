package com.muyun.vaadin.antd.flex.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FlexGap implements IEnum<String> {

    /**
     *
     */
    SMALL("small"),

    /**
     *
     */
    MIDDLE("middle"),

    /**
     *
     */
    LARGE("large");

    private String value;

    private FlexGap(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static FlexGap fromValue(String value) {
        return IEnum.fromValue(value, FlexGap.class);
    }

}