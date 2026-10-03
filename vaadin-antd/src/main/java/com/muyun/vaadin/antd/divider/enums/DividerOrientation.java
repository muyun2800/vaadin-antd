package com.muyun.vaadin.antd.divider.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 分割线标题的位置
 *
 * @author muyun
 **/
public enum DividerOrientation implements IEnum<String> {


    /**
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
    START("start"),

    /**
     *
     */
    END("end"),

    /**
     *
     */
    CENTER("center");


    private final String value;

    DividerOrientation(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DividerOrientation fromValue(String value) {
        return IEnum.fromValue(value, DividerOrientation.class);
    }

}