package com.muyun.vaadin.antd.tabs.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 页签操作
 *
 * @author muyun
 **/
public enum TabAction implements IEnum<String> {

    /**
     * 添加页签
     */
    ADD("add"),

    /**
     * 删除页签
     */
    REMOVE("remove");


    private final String value;

    TabAction(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TabAction fromValue(String value) {
        return IEnum.fromValue(value, TabAction.class);
    }

}