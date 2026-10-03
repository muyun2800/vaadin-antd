package com.muyun.vaadin.antd.switche;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.switche.event.SwitchChangeEvent;
import com.muyun.vaadin.antd.switche.event.SwitchClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Switch
 *
 * @author muyun
 **/
@JsModule("./antd/switch/switch.tsx")
@Tag("antd-switch")
public class Switch extends BaseAntdComponent<Switch> {


    public Switch() {
        this(false);
    }

    public Switch(boolean checked) {
        // 初始值
        setValue(checked);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Boolean.class, p -> {
        });

    }

    /**
     * 组件自动获取焦点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 组件自动获取焦点
     *
     * @param autoFocus 默认值：false
     **/
    public Switch setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 是否禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 是否禁用
     *
     * @param disabled 默认值：false
     **/
    public Switch setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    public Boolean getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, Boolean.class);
    }


    public Switch setDefaultValue(Boolean defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 加载中的开关
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 加载中的开关
     *
     * @param loading 默认值：false
     **/
    public Switch setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }

    /**
     * 开关大小，可选值：default small
     **/
    public String getSize() {
        return getState(STATE_SIZE, String.class);
    }

    /**
     * 开关大小，可选值：default small
     *
     * @param size 默认值：default
     **/
    public Switch setSize(String size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * checked 的别名
     **/
    public Boolean getValue() {
        return getState(STATE_VALUE, Boolean.class);
    }

    /**
     * checked 的别名
     *
     * @param value 默认值：-
     **/
    public Switch setValue(Boolean value) {
        setState(STATE_VALUE, value);
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Switch setHasCheckedChildren(boolean hasCheckedChildren) {
        setState("hasCheckedChildren", hasCheckedChildren);
        return this;
    }

    /**
     *
     **/
    public String getCheckedChildren() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Switch setCheckedChildren(String checkedChildrenText) {
        setHasCheckedChildren(true);
        Element checkedChildrenWrapper = getContentElement("checkedChildrenWrapper");
        checkedChildrenWrapper.setText(checkedChildrenText);
        return this;
    }

    /**
     *
     **/
    public Switch setCheckedChildren(Component checkedChildren) {
        Element checkedChildrenWrapper = getContentElement("checkedChildrenWrapper");
        if (checkedChildren == null) {
            setHasCheckedChildren(false);
            checkedChildrenWrapper.removeAllChildren();
        } else {
            setHasCheckedChildren(true);
            checkedChildrenWrapper.removeAllChildren();
            checkedChildrenWrapper.appendChild(checkedChildren.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Switch setHasUnCheckedChildren(boolean hasUnCheckedChildren) {
        setState("hasUnCheckedChildren", hasUnCheckedChildren);
        return this;
    }

    /**
     *
     **/
    public String getUnCheckedChildren() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Switch setUnCheckedChildren(String unCheckedChildrenText) {
        setHasUnCheckedChildren(true);
        Element unCheckedChildrenWrapper = getContentElement("unCheckedChildrenWrapper");
        unCheckedChildrenWrapper.setText(unCheckedChildrenText);
        return this;
    }

    /**
     *
     **/
    public Switch setUnCheckedChildren(Component unCheckedChildren) {
        Element unCheckedChildrenWrapper = getContentElement("unCheckedChildrenWrapper");
        if (unCheckedChildren == null) {
            setHasUnCheckedChildren(false);
            unCheckedChildrenWrapper.removeAllChildren();
        } else {
            setHasUnCheckedChildren(true);
            unCheckedChildrenWrapper.removeAllChildren();
            unCheckedChildrenWrapper.appendChild(unCheckedChildren.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Switch addChangeListener(ComponentEventListener<SwitchChangeEvent> listener) {
        super.addListener(SwitchChangeEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Switch addClickListener(ComponentEventListener<SwitchClickEvent> listener) {
        super.addListener(SwitchClickEvent.class, listener);
        return this;
    }


}