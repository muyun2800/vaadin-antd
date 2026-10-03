package com.muyun.vaadin.antd.form.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * label 标签的文本对齐方式
 *
 * @author muyun
 **/
public enum FormLabelAlign implements IEnum<String> {

    /**
     * 左对齐
     */
    LEFT("left"),

    /**
     * 右对齐
     */
    RIGHT("right");


    private final String value;

    FormLabelAlign(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FormLabelAlign fromValue(String value) {
        return IEnum.fromValue(value, FormLabelAlign.class);
    }

}