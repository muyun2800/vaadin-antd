package com.muyun.vaadin.antd.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Tooltip 弹出位置枚举
 * <p>定义了 Tooltip 组件相对于目标元素的所有可能的弹出位置</p>
 *
 * @author muyun
 **/
public enum TooltipPlacement implements IEnum<String> {

    /**
     * 顶部显示（水平居中）
     */
    TOP("top"),

    /**
     * 左侧显示（垂直居中）
     */
    LEFT("left"),

    /**
     * 右侧显示（垂直居中）
     */
    RIGHT("right"),

    /**
     * 底部显示（水平居中）
     */
    BOTTOM("bottom"),

    /**
     * 顶部靠左显示
     */
    TOP_LEFT("topLeft"),

    /**
     * 顶部靠右显示
     */
    TOP_RIGHT("topRight"),

    /**
     * 底部靠左显示
     */
    BOTTOM_LEFT("bottomLeft"),

    /**
     * 底部靠右显示
     */
    BOTTOM_RIGHT("bottomRight"),

    /**
     * 左侧靠上显示
     */
    LEFT_TOP("leftTop"),

    /**
     * 左侧靠下显示
     */
    LEFT_BOTTOM("leftBottom"),

    /**
     * 右侧靠上显示
     */
    RIGHT_TOP("rightTop"),


    /**
     * 右侧靠下显示
     */
    RIGHT_BOTTOM("rightBottom");


    /**
     * 位置值
     */
    private String value;

    /**
     * 构造函数
     *
     * @param value 位置对应的字符串值
     */
    private TooltipPlacement(String value) {
        this.value = value;
    }

    /**
     * 获取位置值
     *
     * @return JSON 序列化时使用的位置字符串
     */
    @JsonValue
    public String getValue() {
        return value;
    }


    /**
     * 根据字符串值获取对应的枚举实例
     *
     * @param value 位置字符串值（不区分大小写）
     * @return 对应的 Placement 枚举实例
     * @throws IllegalArgumentException 当传入未知的位置值时抛出此异常
     */
    @JsonCreator
    public static TooltipPlacement fromValue(String value) {
        for (TooltipPlacement layout : TooltipPlacement.values()) {
            if (layout.value.equalsIgnoreCase(value)) {
                return layout;
            }
        }
        throw new IllegalArgumentException("Unknown enum value: " + value);
    }

}