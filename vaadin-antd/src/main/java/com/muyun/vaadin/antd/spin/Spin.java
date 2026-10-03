package com.muyun.vaadin.antd.spin;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.STATE_SIZE;

/**
 * Spin
 *
 * @author muyun
 **/
@JsModule("./antd/spin/spin.tsx")
@Tag("antd-spin")
public class Spin extends BaseAntdComponent<Spin> implements HasChildren<Spin> {

    public Spin() {
        // nop
    }


    /**
     * 延迟显示加载效果的时间（防止闪烁）
     **/
    public Double getDelay() {
        return getState("delay", Double.class);
    }

    /**
     * 延迟显示加载效果的时间（防止闪烁）
     *
     * @param delay 默认值：-
     **/
    public Spin setDelay(Number delay) {
        setState("delay", delay);
        return this;
    }


    /**
     * 显示带有 Spin 组件的背景
     **/
    public Boolean getFullscreen() {
        return getState("fullscreen", Boolean.class);
    }

    /**
     * 显示带有 Spin 组件的背景
     *
     * @param fullscreen 默认值：false
     **/
    public Spin setFullscreen(Boolean fullscreen) {
        setState("fullscreen", fullscreen);
        return this;
    }


    /**
     * 展示进度，当设置 percent="auto" 时会预估一个永远不会停止的进度
     **/
    public Double getPercent() {
        return getState("percent", Double.class);
    }

    /**
     * 展示进度，当设置 percent="auto" 时会预估一个永远不会停止的进度
     *
     * @param percent 默认值：-
     **/
    public Spin setPercent(Number percent) {
        setState("percent", percent);
        return this;
    }

    /**
     * 展示进度，当设置 percent="auto" 时会预估一个永远不会停止的进度
     **/
    public Spin setPercentAuto() {
        setState("percent", "auto");
        return this;
    }


    /**
     * 组件大小，可选值为 small default large
     **/
    public String getSize() {
        return getState(STATE_SIZE, String.class);
    }

    /**
     * 组件大小，可选值为 small default large
     *
     * @param size 默认值：default
     **/
    public Spin setSize(String size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 是否为加载中状态
     **/
    public Boolean getSpinning() {
        return getState("spinning", Boolean.class);
    }

    /**
     * 是否为加载中状态
     *
     * @param spinning 默认值：true
     **/
    public Spin setSpinning(Boolean spinning) {
        setState("spinning", spinning);
        return this;
    }


    /**
     * 包装器的类属性
     **/
    public String getWrapperClassName() {
        return getState("wrapperClassName", String.class);
    }

    /**
     * 包装器的类属性
     *
     * @param wrapperClassName 默认值：-
     **/
    public Spin setWrapperClassName(String wrapperClassName) {
        setState("wrapperClassName", wrapperClassName);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Spin setHasIndicator(boolean hasIndicator) {
        setState("hasIndicator", hasIndicator);
        return this;
    }

    /**
     *
     **/
    public String getIndicator() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Spin setIndicator(String indicatorText) {
        setHasIndicator(true);
        Element indicatorWrapper = getContentElement("indicatorWrapper");
        indicatorWrapper.setText(indicatorText);
        return this;
    }

    /**
     *
     **/
    public Spin setIndicator(Component indicator) {
        Element indicatorWrapper = getContentElement("indicatorWrapper");
        if (indicator == null) {
            setHasIndicator(false);
            indicatorWrapper.removeAllChildren();
        } else {
            setHasIndicator(true);
            indicatorWrapper.removeAllChildren();
            indicatorWrapper.appendChild(indicator.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Spin setHasTip(boolean hasTip) {
        setState("hasTip", hasTip);
        return this;
    }

    /**
     *
     **/
    public String getTip() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Spin setTip(String tipText) {
        setHasTip(true);
        Element tipWrapper = getContentElement("tipWrapper");
        tipWrapper.setText(tipText);
        return this;
    }

    /**
     *
     **/
    public Spin setTip(Component tip) {
        Element tipWrapper = getContentElement("tipWrapper");
        if (tip == null) {
            setHasTip(false);
            tipWrapper.removeAllChildren();
        } else {
            setHasTip(true);
            tipWrapper.removeAllChildren();
            tipWrapper.appendChild(tip.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}