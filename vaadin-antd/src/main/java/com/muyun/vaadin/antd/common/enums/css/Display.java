package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * @author muyun
 **/
public enum Display implements IEnum<String> {

    /**
     *
     */
    INLINE("inline"),

    /**
     *
     */
    BLOCK("block"),

    /**
     *
     */
    CONTENTS("contents"),

    /**
     *
     */
    FLEX("flex"),

    /**
     *
     */
    GRID("grid"),

    /**
     *
     */
    INLINE_BLOCK("inline-block"),

    /**
     *
     */
    INLINE_FLEX("inline-flex"),

    /**
     *
     */
    INLINE_GRID("inline-grid"),

    /**
     *
     */
    INLINE_TABLE("inline-table"),

    /**
     *
     */
    LIST_ITEM("list-item"),

    /**
     *
     */
    RUN_IN("run-in"),

    /**
     *
     */
    TABLE("table"),

    /**
     *
     */
    TABLE_CAPTION("table-caption"),

    /**
     *
     */
    TABLE_COLUMN_GROUP("table-column-group"),

    /**
     *
     */
    TABLE_HEADER_GROUP("table-header-group"),

    /**
     *
     */
    TABLE_FOOTER_GROUP("table-footer-group"),

    /**
     *
     */
    TABLE_ROW_GROUP("table-row-group"),

    /**
     *
     */
    TABLE_CELL("table-cell"),

    /**
     *
     */
    TABLE_COLUMN("table-column"),

    /**
     *
     */
    TABLE_ROW("table-row"),

    /**
     *
     */
    NONE("none"),

    /**
     *
     */
    INITIAL("initial"),

    /**
     *
     */
    INHERIT("inherit");

    private String value;

    private Display(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }


    @JsonCreator
    public static Display fromValue(String value) {
        return IEnum.fromValue(value, Display.class);
    }

}