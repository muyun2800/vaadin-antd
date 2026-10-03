package com.muyun.vaadin.antd.drawer.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 预设抽屉宽度（或高度），
 *
 * @author muyun
 **/
public enum DrawerSize implements IEnum<String> {

    /**
     * 默认尺寸 378px
     */
    DEFAULT("default"),

    /**
     * 大尺寸 736px
     */
    LARGE("large");


    private final String value;

    DrawerSize(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DrawerSize fromValue(String value) {
        return IEnum.fromValue(value, DrawerSize.class);
    }

}