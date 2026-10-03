package com.muyun.vaadin.antd.grid;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_OFFSET;

/**
 * Col
 *
 * @author muyun
 **/
@JsModule("./antd/grid/col.tsx")
@Tag("antd-col")
public class Col extends BaseAntdComponent<Col> implements HasChildren<Col> {

    public Col() {
        getElement().getStyle().set("display", "contents");
    }

    public Col(int span) {
        getElement().getStyle().set("display", "contents");
        setSpan(span);
    }


    /**
     * flex 布局属性
     **/
    public Double getFlex() {
        return getState("flex", Double.class);
    }

    /**
     * flex 布局属性
     *
     * @param flex 默认值：-
     **/
    public Col setFlex(Number flex) {
        setState("flex", flex);
        return this;
    }

    /**
     * 栅格左侧的间隔格数，间隔内不可以有栅格
     **/
    public Double getOffset() {
        return getState(STATE_OFFSET, Double.class);
    }

    /**
     * 栅格左侧的间隔格数，间隔内不可以有栅格
     *
     * @param offset 默认值：0
     **/
    public Col setOffset(Number offset) {
        setState(STATE_OFFSET, offset);
        return this;
    }

    /**
     * 栅格顺序
     **/
    public Double getOrder() {
        return getState("order", Double.class);
    }

    /**
     * 栅格顺序
     *
     * @param order 默认值：0
     **/
    public Col setOrder(Number order) {
        setState("order", order);
        return this;
    }

    /**
     * 栅格向左移动格数
     **/
    public Double getPull() {
        return getState("pull", Double.class);
    }

    /**
     * 栅格向左移动格数
     *
     * @param pull 默认值：0
     **/
    public Col setPull(Number pull) {
        setState("pull", pull);
        return this;
    }

    /**
     * 栅格向右移动格数
     **/
    public Double getPush() {
        return getState("push", Double.class);
    }

    /**
     * 栅格向右移动格数
     *
     * @param push 默认值：0
     **/
    public Col setPush(Number push) {
        setState("push", push);
        return this;
    }

    /**
     * 栅格占位格数，为 0 时相当于 display: none
     **/
    public Double getSpan() {
        return getState("span", Double.class);
    }

    /**
     * 栅格占位格数，为 0 时相当于 display: none
     *
     * @param span 默认值：-
     **/
    public Col setSpan(Integer span) {
        setState("span", span);
        return this;
    }

    /**
     * 窗口宽度 < 576px 响应式栅格，可为栅格数或一个包含其他属性的对象
     **/
    public Double getXs() {
        return getState("xs", Double.class);
    }

    /**
     * 窗口宽度 < 576px 响应式栅格，可为栅格数或一个包含其他属性的对象
     *
     * @param xs 默认值：-
     **/
    public Col setXs(Number xs) {
        setState("xs", xs);
        return this;
    }

    /**
     * 窗口宽度 ≥ 576px 响应式栅格，可为栅格数或一个包含其他属性的对象
     **/
    public Double getSm() {
        return getState("sm", Double.class);
    }

    /**
     * 窗口宽度 ≥ 576px 响应式栅格，可为栅格数或一个包含其他属性的对象
     *
     * @param sm 默认值：-
     **/
    public Col setSm(Number sm) {
        setState("sm", sm);
        return this;
    }

    /**
     * 窗口宽度 ≥ 768px 响应式栅格，可为栅格数或一个包含其他属性的对象
     **/
    public Double getMd() {
        return getState("md", Double.class);
    }

    /**
     * 窗口宽度 ≥ 768px 响应式栅格，可为栅格数或一个包含其他属性的对象
     *
     * @param md 默认值：-
     **/
    public Col setMd(Number md) {
        setState("md", md);
        return this;
    }

    /**
     * 窗口宽度 ≥ 992px 响应式栅格，可为栅格数或一个包含其他属性的对象
     **/
    public Double getLg() {
        return getState("lg", Double.class);
    }

    /**
     * 窗口宽度 ≥ 992px 响应式栅格，可为栅格数或一个包含其他属性的对象
     *
     * @param lg 默认值：-
     **/
    public Col setLg(Number lg) {
        setState("lg", lg);
        return this;
    }

    /**
     * 窗口宽度 ≥ 1200px 响应式栅格，可为栅格数或一个包含其他属性的对象
     **/
    public Double getXl() {
        return getState("xl", Double.class);
    }

    /**
     * 窗口宽度 ≥ 1200px 响应式栅格，可为栅格数或一个包含其他属性的对象
     *
     * @param xl 默认值：-
     **/
    public Col setXl(Number xl) {
        setState("xl", xl);
        return this;
    }

    /**
     * 窗口宽度 ≥ 1600px 响应式栅格，可为栅格数或一个包含其他属性的对象
     **/
    public Double getXxl() {
        return getState("xxl", Double.class);
    }

    /**
     * 窗口宽度 ≥ 1600px 响应式栅格，可为栅格数或一个包含其他属性的对象
     *
     * @param xxl 默认值：-
     **/
    public Col setXxl(Number xxl) {
        setState("xxl", xxl);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

}