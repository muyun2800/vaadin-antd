package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * https://developer.mozilla.org/zh-CN/docs/Web/CSS/Reference/Properties/box-sizing
 *
 * @author muyun
 **/
public enum BoxSizing implements IEnum<String> {

    /**
     * 默认值，标准盒子模型
     */
    CONTENT_BOX("content-box"),

    /**
     * width 和 height 属性包括内容，内边距和边框，但不包括外边距。
     */
    BORDER_BOX("border-box"),

    /**
     *
     */
    INHERIT("inherit"),


    /**
     *
     */
    INITIAL("initial");

    private String value;

    private BoxSizing(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static BoxSizing fromValue(String value) {
        return IEnum.fromValue(value, BoxSizing.class);
    }

}