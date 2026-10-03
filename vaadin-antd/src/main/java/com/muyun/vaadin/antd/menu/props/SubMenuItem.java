package com.muyun.vaadin.antd.menu.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubMenuItem extends MenuItem {

    /**
     * 子菜单的菜单项 默认值：-
     **/
    List<MenuItem> children;


    /**
     * 子菜单样式，mode="inline" 时无效 默认值：-
     **/
    String popupClassName;

    /**
     * 子菜单偏移量，mode="inline" 时无效 默认值：-
     **/
    Integer popupOffset;

    /**
     * 点击子菜单标题 默认值：-
     **/
    String onTitleClick;

    /**
     * 设置子菜单的主题，默认从 Menu 上继承 默认值：-
     **/
    String theme;

    public SubMenuItem() {
    }

    public SubMenuItem(String key, String label, String icon) {
        this.key = key;
        this.label = label;
        this.icon = icon;
    }

}