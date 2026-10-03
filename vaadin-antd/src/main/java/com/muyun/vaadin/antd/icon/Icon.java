package com.muyun.vaadin.antd.icon;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.Clickable;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * Icon <a href="https://ant.design/components/icon-cn>图标</a>
 *
 * @author muyun
 **/
@JsModule("./antd/icon/icon.tsx")
@Tag("antd-icon")
public class Icon extends BaseAntdComponent<Icon> implements Clickable<Icon> {

    public Icon() {
    }

    public Icon(String iconName) {
        setIcon(iconName);
    }


    public Integer getRotate() {
        return getState("rotate", Integer.class);
    }

    public Icon setRotate(Integer rotate) {
        setState("rotate", rotate);
        return this;
    }

    public Boolean getSpin() {
        return getState("spin", Boolean.class);
    }

    public Icon setSpin(Boolean spin) {
        setState("spin", spin);
        return this;
    }


    public String getTwoToneColor() {
        return getState("twoToneColor", String.class);
    }

    /**
     * 仅适用双色图标。设置双色图标的主要颜色，支持设置十六进制颜色字符串
     *
     * @param twoToneColor
     */
    public Icon setTwoToneColor(String twoToneColor) {
        setState("twoToneColor", twoToneColor);
        return this;
    }

    public String getIconName() {
        return getState("iconName", String.class);
    }

    public Icon setIcon(String iconName) {
        setState("iconName", iconName);
        return this;
    }

    public Icon setIcon(IconName iconName) {
        setState("iconName", iconName.getValue());
        return this;
    }
    // *****************************************************************************************************************
    // ********************************************** 静态方法创建对象   **************************************************
    // *****************************************************************************************************************

    public static Icon of(String iconName) {
        Icon icon = new Icon();
        icon.setIcon(iconName);
        return icon;
    }


    public static Icon of(IconName iconName) {
        Icon icon = new Icon();
        icon.setIcon(iconName.getValue());
        return icon;
    }


}