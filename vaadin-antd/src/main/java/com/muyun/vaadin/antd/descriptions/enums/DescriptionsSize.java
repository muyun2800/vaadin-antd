package com.muyun.vaadin.antd.descriptions.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 描述列表尺寸
 *
 * @author muyun
 **/
public enum DescriptionsSize implements IEnum<String> {

    /**
     * 中等尺寸
     */
    MIDDLE("middle"),

    /**
     * 小尺寸
     */
    SMALL("small"),

    /**
     * 默认尺寸
     */
    DEFAULT("default");


    private final String value;

    DescriptionsSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DescriptionsSize fromValue(String value) {
        return IEnum.fromValue(value, DescriptionsSize.class);
    }

}