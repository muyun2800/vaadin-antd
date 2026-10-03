package com.muyun.vaadin.antd.tabs.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 页签类型
 *
 * @author muyun
 **/
public enum TabType implements IEnum<String> {


    /**
     *
     */
    LINE("line"),

    /**
     *
     */
    CARD("card"),

    /**
     *
     */
    EDITABLE_CARD("editable-card");


    private final String value;

    TabType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TabType fromValue(String value) {
        return IEnum.fromValue(value, TabType.class);
    }

}