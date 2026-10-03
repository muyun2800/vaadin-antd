package com.muyun.vaadin.antd.collapse.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 所有子面板是否可折叠或指定可折叠触发区域
 *
 * @author muyun
 **/
public enum CollapsibleType implements IEnum<String> {

    /**
     * 点击头部可折叠
     */
    HEADER("header"),

    /**
     * 点击图标可折叠
     */
    ICON("icon"),

    /**
     * 不可折叠
     */
    DISABLED("disabled");


    private final String value;

    CollapsibleType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CollapsibleType fromValue(String value) {
        return IEnum.fromValue(value, CollapsibleType.class);
    }

}