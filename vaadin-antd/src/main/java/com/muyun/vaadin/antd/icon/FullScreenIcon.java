package com.muyun.vaadin.antd.icon;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * @author muyun
 **/
@JsModule("./antd/icon/fullscreen-icon.tsx")
@Tag("antd-fullscreen-icon")
public class FullScreenIcon extends BaseAntdComponent<FullScreenIcon> {

    public FullScreenIcon() {
    }

    public Integer getRotate() {
        return getState("rotate", Integer.class);
    }

    public FullScreenIcon setRotate(Integer rotate) {
        setState("rotate", rotate);
        return this;
    }

    public Boolean getSpin() {
        return getState("spin", Boolean.class);
    }

    public FullScreenIcon setSpin(Boolean spin) {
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
    public FullScreenIcon setTwoToneColor(String twoToneColor) {
        setState("twoToneColor", twoToneColor);
        return this;
    }


}