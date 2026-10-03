package com.muyun.vaadin.antd.menu.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum MenuMode implements IEnum<String> {

    /**
     *
     */
    HORIZONTAL("horizontal"),

    /**
     *
     */
    VERTICAL("vertical"),

    /**
     *
     */
    INLINE("inline");


    private final String value;

    MenuMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static MenuMode fromValue(String value) {
        return IEnum.fromValue(value, MenuMode.class);
    }

}
