package com.muyun.vaadin.antd.progress.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum ProgressSize implements IEnum<String> {

    /**
     *
     */
    SMALL("small"),


    /**
     *
     */
    DEFAULT("default");


    private final String value;

    ProgressSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProgressSize fromValue(String value) {
        return IEnum.fromValue(value, ProgressSize.class);
    }

}