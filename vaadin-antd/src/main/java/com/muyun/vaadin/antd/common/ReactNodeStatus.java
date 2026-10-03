package com.muyun.vaadin.antd.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * ReactNodeStatus
 *
 * @author muyun
 **/
public enum ReactNodeStatus implements IEnum<Integer> {

    /**
     * 对应js的 undefined
     */
    UNDEFINED(0),

    /**
     * 对应js的 null
     */
    NULL(1),

    /**
     *
     */
    HAS_VALUE(2);


    private final int value;

    ReactNodeStatus(int value) {
        this.value = value;
    }

    @JsonValue
    public Integer getValue() {
        return value;
    }


    @JsonCreator
    public static ReactNodeStatus fromValue(String value) {
        return IEnum.fromValue(value, ReactNodeStatus.class);
    }

}