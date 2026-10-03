package com.muyun.vaadin.antd.breadcrumb;

import com.muyun.vaadin.antd.breadcrumb.props.BreadcrumbItem;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.STATE_ITEMS;

/**
 * Breadcrumb
 *
 * @author muyun
 **/
@JsModule("./antd/breadcrumb/breadcrumb.tsx")
@Tag("antd-breadcrumb")
public class Breadcrumb extends BaseAntdComponent<Breadcrumb> {

    public Breadcrumb() {
        // nop
    }

    public String getItemRender() {
        return getState("itemRender", String.class);
    }

    /**
     * 自定义链接函数，和 react-router 配置使用
     *
     * @param itemRender 默认值：-
     **/
    public Breadcrumb setItemRender(String itemRender) {
        setState("itemRender", itemRender);
        return this;
    }

    public String getParams() {
        return getState("params", String.class);
    }

    /**
     * 路由的参数
     *
     * @param params 默认值：-
     **/
    public Breadcrumb setParams(String params) {
        setState("params", params);
        return this;
    }

    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 路由栈信息
     *
     * @param items 默认值：-
     **/
    public Breadcrumb setItems(Collection<BreadcrumbItem> items) {
        setState(STATE_ITEMS, items);
        return this;
    }

    public Breadcrumb setItems(BreadcrumbItem... items) {
        return setItems(Arrays.asList(items));
    }


    public String getSeparator() {
        return getState("separator", String.class);
    }

    /**
     * 分隔符自定义
     *
     * @param separator 默认值：/
     **/
    public Breadcrumb setSeparator(String separator) {
        setState("separator", separator);
        return this;
    }

}