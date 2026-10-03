package com.muyun.vaadin.antd.cascader.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 次级菜单的展开方式
 *
 * @author muyun
 **/
public enum ExpandTrigger implements IEnum<String> {

    /**
     * 点击展开
     */
    CLICK("click"),

    /**
     * 悬停展开
     */
    HOVER("hover");


    private final String value;

    ExpandTrigger(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExpandTrigger fromValue(String value) {
        return IEnum.fromValue(value, ExpandTrigger.class);
    }

}