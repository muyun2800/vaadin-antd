package com.muyun.vaadin.antd.grid;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.grid.enums.RowAlign;
import com.muyun.vaadin.antd.grid.enums.RowJustify;
import com.muyun.vaadin.antd.grid.props.RowGutter;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Row
 *
 * @author muyun
 **/

@JsModule("./antd/grid/row.tsx")
@Tag("antd-row")
public class Row extends BaseAntdComponent<Row> implements HasChildren<Row> {

    private static final String STATE_GUTTER = "gutter";

    private List<Integer> gutter;


    public Row() {
        getElement().getStyle().set("display", "contents");
    }

    public Row(List<Integer> gutters) {
        getElement().getStyle().set("display", "contents");
        setGutter(gutters);
    }


    /**
     * 垂直对齐方式
     **/
    public RowAlign getAlign() {
        return getState(STATE_ALIGN, RowAlign.class);
    }

    /**
     * 垂直对齐方式
     *
     * @param align 默认值：top
     **/
    public Row setAlign(RowAlign align) {
        setState(STATE_ALIGN, align);
        return this;
    }

    /**
     * 栅格间隔，可以写成像素值或支持响应式的对象写法来设置水平间隔 { xs: 8, sm: 16, md: 24}。或者使用数组形式同时设置 [水平间距, 垂直间距]
     **/
    public Integer getGutter() {
        return getState(STATE_GUTTER, Integer.class);
    }

    /**
     * 栅格间隔，可以写成像素值或支持响应式的对象写法来设置水平间隔 { xs: 8, sm: 16, md: 24}。或者使用数组形式同时设置 [水平间距, 垂直间距]
     *
     * @param gutter 默认值：0
     **/
    public Row setGutter(List<Integer> gutter) {
        if (gutter == null || gutter.size() != 2) {
            throw new IllegalArgumentException("gutter must be an array of length 2");
        }
        setState(STATE_GUTTER, gutter);
        this.gutter = gutter;
        return this;
    }

    /**
     * 栅格间隔，可以写成像素值或支持响应式的对象写法来设置水平间隔 { xs: 8, sm: 16, md: 24}。或者使用数组形式同时设置 [水平间距, 垂直间距]
     *
     * @param gutter 默认值：0
     **/
    public Row setGutter(RowGutter gutter) {
        setState(STATE_GUTTER, gutter);
        return this;
    }

    /**
     * 水平排列方式
     **/
    public RowJustify getJustify() {
        return getState(STATE_JUSTIFY, RowJustify.class);
    }

    /**
     * 水平排列方式
     *
     * @param justify 默认值：start
     **/
    public Row setJustify(RowJustify justify) {
        setState(STATE_JUSTIFY, justify);
        return this;
    }

    /**
     * 是否自动换行
     **/
    public Boolean getWrap() {
        return getState(STATE_WRAP, Boolean.class);
    }

    /**
     * 是否自动换行
     *
     * @param wrap 默认值：true
     **/
    public Row setWrap(Boolean wrap) {
        setState(STATE_WRAP, wrap);
        return this;
    }

    /**
     * 添加子元素
     *
     * @param children
     */

    @Override
    public Row add(Collection<Component> children) {
        Objects.requireNonNull(children, "Children must not be null");
        Element contentWrapper = getContentElement(CONTENT_WRAPPER);
        for (Component child : children) {
            contentWrapper.appendChild(child.getElement());
            // 变更样式
            if (gutter != null && child instanceof Col col) {
                // 水平间距
                String paddingValue = gutter.get(0) / 2 + "px";
                col.setReactStyle(new ReactStyle()
                        .setPaddingLeft(paddingValue)
                        .setPaddingRight(paddingValue)
                );
            }
        }
        return this;
    }

    @Override
    public Row add(Component... children) {
        return add(List.of(children));
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

}