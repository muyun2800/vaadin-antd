package com.muyun.vaadin.antd.layout;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;


@JsModule("./antd/layout/layout-header.tsx")
@Tag("antd-layout-header")
public class LayoutHeader extends BaseAntdComponent<LayoutHeader> implements HasChildren<LayoutHeader> {


    public LayoutHeader() {
        setReactStyle(ReactStyle.of("background-color", "transparent"));
    }


}