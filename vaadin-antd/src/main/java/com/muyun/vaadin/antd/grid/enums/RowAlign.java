package com.muyun.vaadin.antd.grid.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum RowAlign implements IEnum<String> {

    /**
     *
     */
    TOP("top"),

    /**
     *
     */
    MIDDLE("middle"),

    /**
     *
     */
    BOTTOM("bottom"),

    /**
     *
     */
    STRETCH("stretch");


    private final String value;

    RowAlign(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RowAlign fromValue(String value) {
        return IEnum.fromValue(value, RowAlign.class);
    }

}