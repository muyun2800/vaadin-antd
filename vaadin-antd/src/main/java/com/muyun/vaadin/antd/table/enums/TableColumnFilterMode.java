package com.muyun.vaadin.antd.table.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum TableColumnFilterMode implements IEnum<String> {


    /**
     *
     */
    MENU("menu"),

    /**
     *
     */
    TREE("tree");


    private String value;

    private TableColumnFilterMode(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static TableColumnFilterMode fromValue(String value) {
        return IEnum.fromValue(value, TableColumnFilterMode.class);
    }

}