package com.muyun.vaadin.antd.button.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum ButtonIconPosition implements IEnum<String> {

    /**
     *
     */
    START("start"),

    /**
     *
     */
    END("end");


    private String value;

    private ButtonIconPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static ButtonIconPosition fromValue(String value) {
        return IEnum.fromValue(value, ButtonIconPosition.class);
    }

}