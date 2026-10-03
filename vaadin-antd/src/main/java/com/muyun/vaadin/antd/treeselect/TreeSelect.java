package com.muyun.vaadin.antd.treeselect;

import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.STATE_DEFAULT_VALUE;
import static com.muyun.vaadin.antd.common.Constants.STATE_VALUE;

/**
 * TreeSelect
 *
 * @author muyun
 **/


public class TreeSelect<T> extends BaseTreeSelect<TreeSelect<T>> {


    protected Class<T> valueType;


    public TreeSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }


    // ************************************************ values 相关 *****************************************************

    /**
     * 获取当前选中的条目。 r
     **/
    public T getValue() {
        return getState(STATE_VALUE, valueType);
    }


    /**
     * 指定当前选中的条目
     *
     * @param value 默认值：-
     **/
    public TreeSelect<T> setValue(T value) {
        setState(STATE_VALUE, value);
        return this;
    }


    /**
     * 指定默认选中的条目
     **/
    public T getDefaultValue() {
        return (T) getState(STATE_DEFAULT_VALUE, Object.class);
    }

    /**
     * 指定默认选中的条目
     *
     * @param defaultValue 默认值：-
     **/
    public TreeSelect<T> setDefaultValue(T defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }
}