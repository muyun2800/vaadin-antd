package com.muyun.vaadin.antd.layout;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;


@JsModule("./antd/layout/layout-footer.tsx")
@Tag("antd-layout-footer")
public class LayoutFooter extends BaseAntdComponent<LayoutFooter> implements HasChildren<LayoutFooter> {


    public LayoutFooter() {
        setReactStyle(ReactStyle.of("background-color", "transparent"));
    }


}