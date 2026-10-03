package com.muyun.vaadin.antd.dropdown.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;
import com.muyun.vaadin.antd.common.enums.TooltipPlacement;

/**
 * @author muyun
 **/
public enum DropdownTriggerAction implements IEnum<String> {

    /**
     *
     */
    HOVER("hover"),

    /**
     *
     */
    CLICK("click"),

    /**
     *
     */
    CONTEXT_MENU("contextMenu");


    private String value;

    private DropdownTriggerAction(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static TooltipPlacement fromValue(String value) {
        return IEnum.fromValue(value, TooltipPlacement.class);
    }

}