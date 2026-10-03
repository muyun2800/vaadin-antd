package com.muyun.vaadin.antd.select;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.util.TypeUtils;
import com.muyun.vaadin.antd.select.enums.SelectMode;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Upload
 *
 * @author muyun
 **/


public class MultiSelect<T> extends BaseSelect<MultiSelect<T>> {


    protected Class<T> valueType;


    public MultiSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });

    }


    // ************************************************ values 相关 *****************************************************

    /**
     * @return
     */
    public List<T> getValue() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_VALUE, listTypeReference);
    }

    public MultiSelect<T> setValue(List<T> value) {
        setState(STATE_VALUE, value);
        return this;
    }

    /**
     * @return
     */
    public List<T> getDefaultValue() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_DEFAULT_VALUE, listTypeReference);
    }


    public MultiSelect<T> setDefaultValue(List<T> defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    // ************************************************ multi 特有的 *****************************************************

    /**
     * 设置 Select 的模式为多选或标签
     **/
    public SelectMode getMode() {
        return getState(STATE_MODE, SelectMode.class);
    }

    /**
     * 设置 Select 的模式为多选或标签
     *
     * @param mode 默认值：-
     **/
    public MultiSelect<T> setMode(SelectMode mode) {
        setState(STATE_MODE, mode);
        return this;
    }


}