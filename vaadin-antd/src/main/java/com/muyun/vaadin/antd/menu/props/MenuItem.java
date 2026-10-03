package com.muyun.vaadin.antd.menu.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 叶子菜单
 *
 * @author muyun
 **/
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Accessors(chain = true)
public class MenuItem {

    /**
     * item 的唯一标志
     * 默认值：-
     **/
    String key;


    /**
     * 菜单项标题
     * 默认值：-
     **/
    String label;


    /**
     * 菜单图标
     * 默认值：-
     **/
    String icon;


    /**
     * 设置收缩时展示的悬浮标题
     * 默认值：-
     **/
    String title;


    /**
     * 是否禁用
     * 默认值：false
     **/
    Boolean disabled;


    /**
     * 展示错误状态样式
     * 默认值：false
     **/
    Boolean danger;


    /**
     * 额外节点
     * 默认值：-
     *
     * @since 5.21.0
     **/
    String extra;


    public MenuItem(String key, String label, String icon) {
        this.key = key;
        this.label = label;
        this.icon = icon;
    }

    public MenuItem(String key, String label) {
        this.key = key;
        this.label = label;
    }

    public MenuItem() {
    }
}