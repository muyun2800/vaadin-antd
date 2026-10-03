package com.muyun.vaadin.antd.select;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.STATE_DEFAULT_VALUE;
import static com.muyun.vaadin.antd.common.Constants.STATE_VALUE;

/**
 * Upload
 *
 * @author muyun
 **/


public class Select<T> extends BaseSelect<Select<T>> {


    protected Class<T> valueType;


    public Select(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });

    }


    // ************************************************ values 相关 *****************************************************

    /**
     * 指定当前选中的条目，多选时为一个数组。（value 数组引用未变化时，Select 不会更新）
     **/

    public T getValue() {

        return (T) getState(STATE_VALUE, Object.class);

    }


    public Select<T> setValue(T value) {
        setState(STATE_VALUE, value);
        return this;
    }

    /**
     * @return
     */
    public List<T> getDefaultValue() {
        return (List<T>) getState(STATE_DEFAULT_VALUE, Object.class);
    }


    public Select<T> setDefaultValue(T defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


}