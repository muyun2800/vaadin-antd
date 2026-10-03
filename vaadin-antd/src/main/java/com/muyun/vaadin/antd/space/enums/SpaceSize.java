package com.muyun.vaadin.antd.space.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum SpaceSize implements IEnum<String> {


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

    private SpaceSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static SpaceSize fromValue(String value) {
        return IEnum.fromValue(value, SpaceSize.class);
    }

}