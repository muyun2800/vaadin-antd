package com.muyun.vaadin.antd.demo.util;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;

/**
 * StyleUtils
 *
 * @author muyun
 **/
public class StyleUtils {

    private StyleUtils() {
        // nop
    }


    public static void setViewStyle(BaseAntdComponent<?> component) {
        ReactStyle reactStyle = new ReactStyle().setMarginLeft("50px").setMarginTop("50px");
        component.setReactStyle(reactStyle);
    }


}