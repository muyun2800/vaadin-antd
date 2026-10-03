package com.muyun.vaadin.antd.checkbox;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.checkbox.event.CheckboxGroupChangeEvent;
import com.muyun.vaadin.antd.checkbox.props.CheckboxOption;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * CheckboxGroup
 *
 * @author muyun
 **/
@JsModule("./antd/checkbox/checkbox-group.tsx")
@CssImport(value = "./antd/checkbox/checkbox-group.css")
@Tag("antd-checkbox-group")
public class CheckboxGroup<T> extends BaseAntdComponent<CheckboxGroup<T>> {

    private Class<T> valueType;


    public CheckboxGroup(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }


//    public CheckboxGroup(Collection<T> value) {
//        setValue(value);
//        // 注册状态监听器
//        addStateChangeListener(STATE_VALUE, Object.class, p -> {
//        });
//    }


    /**
     * 默认选中的选项
     **/
    public Double getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, Double.class);
    }


    /**
     * 默认选中的选项
     *
     * @param defaultValue 默认值：[]
     **/
    public CheckboxGroup<T> setDefaultValue(Collection<T> defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }

    /**
     * 默认选中的选项
     *
     * @param defaultValue 默认值：[]
     **/

    @SafeVarargs
    public final CheckboxGroup<T> setDefaultValue(T... defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 整组失效
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 整组失效
     *
     * @param disabled 默认值：false
     **/
    public CheckboxGroup<T> setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    /**
     * CheckboxGroup 下所有 input[type="checkbox"] 的 name 属性
     **/
    public String getName() {
        return getState(STATE_NAME, String.class);
    }

    /**
     * CheckboxGroup 下所有 input[type="checkbox"] 的 name 属性
     *
     * @param name 默认值：-
     **/
    public CheckboxGroup<T> setName(String name) {
        setState(STATE_NAME, name);
        return this;
    }


    /**
     * 指定可选项
     *
     * @param options 默认值：[]
     **/
    public CheckboxGroup<T> setOptions(Collection<CheckboxOption<T>> options) {
        setState(STATE_OPTIONS, options);
        return this;
    }


    /**
     * 自定义属性。 vertical |  horizontal。 默认值：horizontal
     **/
    public String getLayout() {
        return getState(STATE_LAYOUT, String.class);
    }

    /**
     * 自定义属性。 vertical |  horizontal。 默认值：horizontal
     **/
    public CheckboxGroup<T> setLayout(Layout layout) {
        // 如果是垂直布局，则添加样式 group-vertical
        if (Layout.VERTICAL == layout) {
            addClassName("group-vertical");
        } else {
            removeClassName("group-vertical");
        }
        return this;
    }


    /**
     * 指定选中的选项
     **/

    public List<T> getValue() {
        return getState(STATE_VALUE, new TypeReference<List<T>>() {
        });
    }


    /**
     * 指定选中的选项
     *
     * @param value 默认值：[]
     **/

    public CheckboxGroup<T> setValue(List<T> value) {
        setState(STATE_VALUE, value);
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
    public CheckboxGroup<T> addChangeListener(ComponentEventListener<CheckboxGroupChangeEvent> listener) {
        super.addListener(CheckboxGroupChangeEvent.class, listener);
        return this;
    }


}