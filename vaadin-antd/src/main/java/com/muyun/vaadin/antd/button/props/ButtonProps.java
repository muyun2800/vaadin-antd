package com.muyun.vaadin.antd.button.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.button.enums.*;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.icon.Icon;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ButtonProps
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ButtonProps {


    /**
     * 语法糖，设置按钮类型
     */
    ButtonType type;


    /**
     * 设置按钮是否隐藏
     */
    boolean hidden;

    /**
     * 设置按钮的样式
     */
    ReactStyle style;

    /**
     * 设置按钮的变体
     */
    ButtonVariant variant;


    /**
     * 将按钮宽度调整为其父宽度的选项
     */
    Boolean block;


    /**
     * 设置按钮的颜色
     */
    ButtonColor color;


    /**
     * 语法糖，设置危险按钮。当设置 color 时会以后者为准
     */
    Boolean danger;


    /**
     * 设置按钮失效状态
     */
    Boolean disabled;


    /**
     * 设置按钮的图标组件
     */
    Icon icon;


    /**
     * 设置按钮图标组件的位置
     */
    ButtonIconPosition iconPosition;


    /**
     * 设置按钮形状
     */
    ButtonShape shape;


    /**
     * 设置按钮大小
     */
    ButtonSize size;


}