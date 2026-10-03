package com.muyun.vaadin.antd.checkbox;

import com.muyun.vaadin.antd.checkbox.event.CheckboxChangeEvent;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Checkbox
 *
 * @author muyun
 **/
@JsModule("./antd/checkbox/checkbox.tsx")
@Tag("antd-checkbox")
public class Checkbox extends BaseAntdComponent<Checkbox> {


    private static final String STATE_CHECKED = "checked";

    public Checkbox() {
        // 注册状态监听器
        addStateChangeListener(STATE_CHECKED, Boolean.class, p -> {
        });
    }


    public Checkbox(boolean checked) {
        // 初始值
        setChecked(checked);
        // 注册状态监听器
        addStateChangeListener(STATE_CHECKED, Boolean.class, p -> {
        });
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
    public Checkbox setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 指定当前是否选中
     **/
    public Boolean getChecked() {
        return getState(STATE_CHECKED, Boolean.class);
    }

    /**
     * 指定当前是否选中
     *
     * @param checked 默认值：false
     **/
    public Checkbox setChecked(Boolean checked) {
        setState(STATE_CHECKED, checked);
        return this;
    }


    /**
     * 初始是否选中
     **/
    public Boolean getDefaultChecked() {
        return getState("defaultChecked", Boolean.class);
    }

    /**
     * 初始是否选中
     *
     * @param defaultChecked 默认值：false
     **/
    public Checkbox setDefaultChecked(Boolean defaultChecked) {
        setState("defaultChecked", defaultChecked);
        return this;
    }


    /**
     * 失效状态
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 失效状态
     *
     * @param disabled 默认值：false
     **/
    public Checkbox setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 设置 indeterminate 状态，只负责样式控制
     **/
    public Boolean getIndeterminate() {
        return getState("indeterminate", Boolean.class);
    }

    /**
     * 设置 indeterminate 状态，只负责样式控制
     *
     * @param indeterminate 默认值：false
     **/
    public Checkbox setIndeterminate(Boolean indeterminate) {
        setState("indeterminate", indeterminate);
        return this;
    }


    /**
     *
     **/
    public Checkbox setText(String text) {
        setState(STATE_TEXT, text);
        return this;
    }


    public Boolean getValue() {
        return this.getChecked();
    }


    public Checkbox setValue(Boolean value) {
        this.setChecked(value);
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
    public Checkbox addChangeListener(ComponentEventListener<CheckboxChangeEvent> listener) {
        super.addListener(CheckboxChangeEvent.class, listener);
        return this;
    }


}