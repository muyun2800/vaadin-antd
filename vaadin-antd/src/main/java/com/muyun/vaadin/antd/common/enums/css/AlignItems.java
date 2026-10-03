package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 设置元素在交叉轴方向上的对齐方式
 * https://developer.mozilla.org/zh-CN/docs/Web/CSS/Reference/Properties/align-items
 *
 * @author muyun
 **/
public enum AlignItems implements IEnum<String> {

    /**
     *
     */
    INITIAL("initial"),

    /**
     *
     */
    INHERIT("inherit"),
    /**
     *
     */
    REVERT("revert"),

    /**
     *
     */
    REVERT_LAYER("revert-layer"),

    /**
     *
     */
    UNSET("unset"),

    /**
     *
     */
    STRETCH("stretch"),

    /**
     *
     */
    NORMAL("normal"),

    /**
     *
     */
    START("start"),

    /**
     *
     */
    CENTER("center"),


    /**
     *
     */
    END("end"),

    /**
     *
     */
    FLEX_START("flex-start"),

    /**
     *
     */
    FLEX_END("flex-end"),


    /**
     *
     */
    SELF_START("self-start"),

    /**
     *
     */
    SELF_END("self-end"),


    /**
     *
     */
    ANCHOR_CENTER("anchor-center"),

    /**
     *
     */
    BASELINE("baseline");


    private String value;

    private AlignItems(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static AlignItems fromValue(String value) {
        return IEnum.fromValue(value, AlignItems.class);
    }

}