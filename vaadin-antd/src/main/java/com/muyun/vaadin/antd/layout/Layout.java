package com.muyun.vaadin.antd.layout;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.dom.Style;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.CONTENT_WRAPPER;


@JsModule("./antd/layout/layout.tsx")
@Tag("antd-layout")
public class Layout extends BaseAntdComponent<Layout> implements HasChildren<Layout> {

    public Layout() {
        //
        getElement().getStyle().setDisplay(Style.Display.CONTENTS);
        // .setWidth("100%").
        setReactStyle(ReactStyle.of("background-color", "transparent"));
    }


    public Boolean getHasSider() {
        return getState("hasSider", Boolean.class);
    }

    public Layout setHasSider(Boolean hasSider) {
        setState("hasSider", hasSider);
        return this;
    }

    /**
     * 添加子元素
     *
     * @param children
     */
    @Override
    public Layout add(Collection<Component> children) {
        // todo 代码优化 NPX
        boolean hasSider = children.stream().anyMatch(LayoutSider.class::isInstance);
        // 如果有一个是 Sider，则设置本组件(layout)的hasSider为true
        if (hasSider) {
            this.setHasSider(true);
            // 若为child为 content， 则修改其样式，让其支持flex布局
            for (Component child : children) {
                if (child instanceof LayoutContent layoutContent) {
                    layoutContent.getElement().getStyle()
                                 .set("flex-basis", "auto")
                                 .set("flex-grow", "1")
                                 .set("flex-shrink", "1");
                }
            }
        }
        Element contentWrapper = getContentElement(CONTENT_WRAPPER);
        for (Component child : children) {
            contentWrapper.appendChild(child.getElement());
        }
        return this;
    }

    @Override
    public Layout add(Component... children) {
        return add(Arrays.asList(children));
    }
}