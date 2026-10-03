package com.muyun.vaadin.antd.drawer.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum DrawerPlacement implements IEnum<String> {

    /**
     *
     */
    TOP("top"),

    /**
     *
     */
    RIGHT("right"),

    /**
     *
     */
    BOTTOM("bottom"),

    /**
     *
     */
    LEFT("left");


    private final String value;

    DrawerPlacement(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DrawerPlacement fromValue(String value) {
        return IEnum.fromValue(value, DrawerPlacement.class);
    }

}