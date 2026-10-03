package com.muyun.vaadin.antd.common.enums.css;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 设置元素在主轴方向上的对齐方式  React.CSSProperties['justifyContent'];
 * CSS justify-content 属性定义浏览器如何沿着弹性容器的主轴和网格容器的行向轴分配内容元素之间和周围的空间。
 * https://developer.mozilla.org/zh-CN/docs/Web/CSS/Reference/Properties/justify-content
 *
 * @author muyun
 **/
public enum JustifyContent implements IEnum<String> {

    /**
     * Pack items from the left
     */
    LEFT("left"),

    /**
     * Pack items from the right
     */
    RIGHT("right"),

    /**
     *
     */
    INITIAL("initial"),

    /**
     *
     */
    INHERIT("inherit"),

    /**
     *
     */
    REVERT("revert"),

    /**
     *
     */
    REVERT_LAYER("revert-layer"),


    /**
     *
     */
    UNSET("unset"),


    /**
     * 均匀排列每个元素
     * 每个元素周围分配相同的空间
     */
    SPACE_AROUND("space-around"),


    /**
     * 均匀排列每个元素
     * 首个元素放置于起点，末尾元素放置于终点
     */
    SPACE_BETWEEN("space-between"),

    /**
     * 均匀排列每个元素
     * 每个元素之间的间隔相等
     */
    SPACE_EVENLY("space-evenly"),

    /**
     *
     */
    STRETCH("stretch"),

    /**
     * 居中排列
     */
    CENTER("center"),


    /**
     * Pack items from the start
     */
    START("start"),


    /**
     * Pack items from the end
     */
    END("end"),

    /**
     * 从行首起始位置开始排列
     */
    FLEX_START("flex-start"),

    /**
     * 从行尾位置开始排列
     */
    FLEX_END("flex-end"),


    /**
     *
     */
    NORMAL("normal");


    private final String value;

    JustifyContent(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static JustifyContent fromValue(String value) {
        return IEnum.fromValue(value, JustifyContent.class);
    }

}