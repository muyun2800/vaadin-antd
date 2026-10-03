package com.muyun.vaadin.antd.rate;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.rate.event.RateBlurEvent;
import com.muyun.vaadin.antd.rate.event.RateChangeEvent;
import com.muyun.vaadin.antd.rate.event.RateFocusEvent;
import com.muyun.vaadin.antd.rate.event.RateHoverChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.KeyDownEvent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Rate
 *
 * @author muyun
 **/
@JsModule("./antd/rate/rate.tsx")
@Tag("antd-rate")
public class Rate extends BaseAntdComponent<Rate> {


    public Rate() {
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Boolean.class, p -> {
        });
        setHasCharacter(false);
    }


    /**
     * 是否允许再次点击后清除
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 是否允许再次点击后清除
     *
     * @param allowClear 默认值：true
     **/
    public Rate setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return this;
    }


    /**
     * 是否允许半选
     **/
    public Boolean getAllowHalf() {
        return getState("allowHalf", Boolean.class);
    }

    /**
     * 是否允许半选
     *
     * @param allowHalf 默认值：false
     **/
    public Rate setAllowHalf(Boolean allowHalf) {
        setState("allowHalf", allowHalf);
        return this;
    }


    /**
     * 自动获取焦点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 自动获取焦点
     *
     * @param autoFocus 默认值：false
     **/
    public Rate setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * star 总数
     **/
    public Double getCount() {
        return getState("count", Double.class);
    }

    /**
     * star 总数
     *
     * @param count 默认值：5
     **/
    public Rate setCount(Number count) {
        setState("count", count);
        return this;
    }


    /**
     * 默认值
     **/
    public Double getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, Double.class);
    }

    /**
     * 默认值
     *
     * @param defaultValue 默认值：0
     **/
    public Rate setDefaultValue(Number defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 只读，无法进行交互
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 只读，无法进行交互
     *
     * @param disabled 默认值：false
     **/
    public Rate setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 支持使用键盘操作
     **/
    public Boolean getKeyboard() {
        return getState("keyboard", Boolean.class);
    }

    /**
     * 支持使用键盘操作
     *
     * @param keyboard 默认值：true
     **/
    public Rate setKeyboard(Boolean keyboard) {
        setState("keyboard", keyboard);
        return this;
    }


    /**
     * 自定义每项的提示信息
     **/
    public String getTooltips() {
        return getState("tooltips", String.class);
    }

    /**
     * 自定义每项的提示信息
     *
     * @param tooltips 默认值：-
     **/
    public Rate setTooltips(String tooltips) {
        setState("tooltips", tooltips);
        return this;
    }

    /**
     * 当前数，受控值
     **/
    public Double getValue() {
        return getState(STATE_VALUE, Double.class);
    }


    public Rate setValue(Number value) {
        setState(STATE_VALUE, value);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Rate setHasCharacter(boolean hasCharacter) {
        setState("hasCharacter", hasCharacter);
        return this;
    }

    /**
     *
     **/
    public String getCharacter() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Rate setCharacter(String characterText) {
        setHasCharacter(true);
        Element characterWrapper = getContentElement("characterWrapper");
        characterWrapper.setText(characterText);
        return this;
    }

    /**
     *
     **/
    public Rate setCharacter(Component character) {
        Element characterWrapper = getContentElement("characterWrapper");
        if (character == null) {
            setHasCharacter(false);
            characterWrapper.removeAllChildren();
        } else {
            setHasCharacter(true);
            characterWrapper.removeAllChildren();
            characterWrapper.appendChild(character.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Rate addFocusListener(ComponentEventListener<RateFocusEvent> listener) {
        super.addListener(RateFocusEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Rate addBlurListener(ComponentEventListener<RateBlurEvent> listener) {
        super.addListener(RateBlurEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Rate addChangeListener(ComponentEventListener<RateChangeEvent> listener) {
        super.addListener(RateChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Rate addHoverChangeListener(ComponentEventListener<RateHoverChangeEvent> listener) {
        super.addListener(RateHoverChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Rate addKeyDownListener(ComponentEventListener<KeyDownEvent> listener) {
        super.addListener(KeyDownEvent.class, listener);
        return this;
    }


}