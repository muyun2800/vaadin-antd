package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum FlexDirection implements IEnum<String> {

    /*
     *
     */
    ROW("row"),

    /*
     *
     */
    ROW_REVERSE("row-reverse"),

    /*
     *
     */
    COLUMN("column"),

    /*
     *
     */
    COLUMN_REVERSE("column-reverse"),

    /*
     *
     */
    INITIAL("initial");

    private String value;

    private FlexDirection(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static FlexDirection fromValue(String value) {
        return IEnum.fromValue(value, FlexDirection.class);
    }

}