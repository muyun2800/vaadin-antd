package com.muyun.vaadin.antd.collapse.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 设置图标位置
 *
 * @author muyun
 **/
public enum ExpandIconPosition implements IEnum<String> {

    /**
     * 图标在开始位置
     */
    START("start"),

    /**
     * 图标在结束位置
     */
    END("end");


    private final String value;

    ExpandIconPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExpandIconPosition fromValue(String value) {
        return IEnum.fromValue(value, ExpandIconPosition.class);
    }

}