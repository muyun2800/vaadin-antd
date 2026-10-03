package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 供 popover、tooltip、popconfirm, dropdown 组件使用的触发方式枚举
 *
 * @author muyun
 **/
public enum TriggerAction implements IEnum<String> {

    /**
     *
     */
    HOVER("hover"),

    /**
     *
     */
    FOCUS("focus"),

    /**
     *
     */
    CLICK("click"),

    /**
     *
     */
    CONTEXT_MENU("contextMenu");


    private String value;

    private TriggerAction(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static TriggerAction fromValue(String value) {
        return IEnum.fromValue(value, TriggerAction.class);
    }

}