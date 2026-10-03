package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 按钮大小
 *
 * @author muyun
 **/
public enum ButtonSize implements IEnum<String> {

    /**
     * 大
     */
    LARGE("large"),

    /**
     * 中。默认值。
     */
    MIDDLE("middle"),

    /**
     * 小
     */
    SMALL("small");

    private String value;

    private ButtonSize(String value) {
        this.value = value;
    }

    @Override
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ButtonSize fromValue(String value) {
        return IEnum.fromValue(value, ButtonSize.class);
    }

}