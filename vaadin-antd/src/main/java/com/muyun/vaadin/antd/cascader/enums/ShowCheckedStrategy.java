package com.muyun.vaadin.antd.cascader.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 校验状态
 *
 * @author muyun
 **/
public enum ShowCheckedStrategy implements IEnum<String> {

    /**
     * 显示父节点
     */
    SHOW_PARENT("SHOW_PARENT"),

    /**
     * 显示子节点
     */
    SHOW_CHILD("SHOW_CHILD");


    private final String value;

    ShowCheckedStrategy(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ShowCheckedStrategy fromValue(String value) {
        return IEnum.fromValue(value, ShowCheckedStrategy.class);
    }

}