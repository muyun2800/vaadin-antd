package com.muyun.vaadin.antd.form.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FormLayout implements IEnum<String> {

    /**
     * 垂直布局
     */
    VERTICAL("vertical"),

    /**
     * 水平布局
     */
    HORIZONTAL("horizontal"),

    /**
     * 行内布局
     */
    INLINE("inline");


    private String value;

    private FormLayout(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static FormLayout fromValue(String value) {
        for (FormLayout layout : FormLayout.values()) {
            if (layout.value.equalsIgnoreCase(value)) {
                return layout;
            }
        }
        throw new IllegalArgumentException("Unknown enum value: " + value);
    }

}