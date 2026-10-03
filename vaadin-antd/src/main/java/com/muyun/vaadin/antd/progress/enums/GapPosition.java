package com.muyun.vaadin.antd.progress.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum GapPosition implements IEnum<String> {

    /**
     *
     */
    TOP("top"),

    /**
     *
     */
    BOTTOM("bottom"),

    /**
     *
     */
    LEFT("left"),

    /**
     *
     */
    RIGHT("right");


    private final String value;

    GapPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static GapPosition fromValue(String value) {
        return IEnum.fromValue(value, GapPosition.class);
    }

}