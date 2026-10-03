package com.muyun.vaadin.antd.card;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * CardGrid
 *
 * @author muyun
 **/

@JsModule("./antd/card/card-grid.tsx")
@Tag("antd-card-grid")
public class CardGrid extends BaseAntdComponent<CardGrid> implements HasChildren<CardGrid> {

    public CardGrid() {
        getElement().getStyle().set("display", "contents");
    }


    /**
     * 鼠标移过时可浮起
     **/
    public Boolean getHoverable() {
        return getState("hoverable", Boolean.class);
    }

    /**
     * 鼠标移过时可浮起
     *
     * @param hoverable 默认值：true
     **/
    public CardGrid setHoverable(Boolean hoverable) {
        setState("hoverable", hoverable);
        return this;
    }


}