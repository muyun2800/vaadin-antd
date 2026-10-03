package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * CSS 的 flex-wrap 属性指定 flex 元素单行显示还是多行显示
 * https://developer.mozilla.org/zh-CN/docs/Web/CSS/Reference/Properties/flex-wrap
 *
 * @author muyun
 **/
public enum FlexWrap implements IEnum<String> {

    /**
     *
     */
    NOWRAP("nowrap"),

    /**
     *
     */
    FLEX_WRAP("wrap"),

    /**
     *
     */
    WRAP_REVERSE("wrap-reverse");

    private String value;

    private FlexWrap(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static FlexWrap fromValue(String value) {
        return IEnum.fromValue(value, FlexWrap.class);
    }

}