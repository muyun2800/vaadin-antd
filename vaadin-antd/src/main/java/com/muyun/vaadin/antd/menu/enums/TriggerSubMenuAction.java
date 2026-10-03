package com.muyun.vaadin.antd.menu.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum TriggerSubMenuAction implements IEnum<String> {

    /**
     *
     */
    CLICK("click"),

    /**
     *
     */
    HOVER("hover");


    private final String value;

    TriggerSubMenuAction(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TriggerSubMenuAction fromValue(String value) {
        return IEnum.fromValue(value, TriggerSubMenuAction.class);
    }

}
