package com.muyun.vaadin.antd.layout;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;


@JsModule("./antd/layout/layout-content.tsx")
@Tag("antd-layout-content")
public class LayoutContent extends BaseAntdComponent<LayoutContent> implements HasChildren<LayoutContent> {


    public LayoutContent() {
        setReactStyle(ReactStyle.of("background-color", "transparent"));
    }


}