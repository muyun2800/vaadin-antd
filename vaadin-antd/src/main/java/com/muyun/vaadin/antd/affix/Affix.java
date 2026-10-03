package com.muyun.vaadin.antd.affix;

import com.muyun.vaadin.antd.affix.event.AffixChangeEvent;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_TARGET;

/**
 * Affix
 *
 * @author muyun
 **/
@JsModule("./antd/affix/affix.tsx")
@Tag("antd-affix")
public class Affix extends BaseAntdComponent<Affix> implements HasChildren<Affix> {

    public Affix() {
        // nop
    }


    /**
     * 距离窗口底部达到指定偏移量后触发
     **/
    public Double getOffsetBottom() {
        return getState("offsetBottom", Double.class);
    }

    /**
     * 距离窗口底部达到指定偏移量后触发
     *
     * @param offsetBottom 默认值：-
     **/
    public Affix setOffsetBottom(Number offsetBottom) {
        setState("offsetBottom", offsetBottom);
        return this;
    }


    /**
     * 距离窗口顶部达到指定偏移量后触发
     **/
    public Double getOffsetTop() {
        return getState("offsetTop", Double.class);
    }

    /**
     * 距离窗口顶部达到指定偏移量后触发
     *
     * @param offsetTop 默认值：0
     **/
    public Affix setOffsetTop(Number offsetTop) {
        setState("offsetTop", offsetTop);
        return this;
    }


    /**
     * 设置 Affix 需要监听其滚动事件的元素，值为一个返回对应 DOM 元素的函数
     **/
    public String getTarget() {
        return getState(STATE_TARGET, String.class);
    }

    /**
     * 设置 Affix 需要监听其滚动事件的元素，值为一个返回对应 DOM 元素的函数
     *
     * @param target 默认值：() => window
     **/
    public Affix setTarget(String target) {
        setState(STATE_TARGET, target);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Affix addChangeListener(ComponentEventListener<AffixChangeEvent> listener) {
        super.addListener(AffixChangeEvent.class, listener);
        return this;
    }


}