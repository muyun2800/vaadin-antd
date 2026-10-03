package com.muyun.vaadin.antd.table.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 表格分页器位置
 *
 * @author muyun
 **/
public enum TablePaginationPosition implements IEnum<String> {

    /**
     * 顶部左侧
     */
    TOP_LEFT("topLeft"),

    /**
     * 顶部居中
     */
    TOP_CENTER("topCenter"),

    /**
     * 顶部右侧
     */
    TOP_RIGHT("topRight"),

    /**
     * 底部左侧
     */
    BOTTOM_LEFT("bottomLeft"),

    /**
     * 底部居中
     */
    BOTTOM_CENTER("bottomCenter"),

    /**
     * 底部右侧
     */
    BOTTOM_RIGHT("bottomRight"),

    /**
     * 无分页器
     */
    NONE("none");


    private final String value;

    TablePaginationPosition(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TablePaginationPosition fromValue(String value) {
        return IEnum.fromValue(value, TablePaginationPosition.class);
    }

}