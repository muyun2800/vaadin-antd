package com.muyun.vaadin.antd.cascader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.util.TypeUtils;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.STATE_DEFAULT_VALUE;
import static com.muyun.vaadin.antd.common.Constants.STATE_VALUE;

/**
 * MultiCascader2
 *
 * @author muyun
 **/
public class Cascader<T> extends BaseCascader<Cascader<T>> {

    protected Class<T> valueType;

    public Cascader(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });

    }


    // ************************************************ values 相关 *****************************************************


    public Cascader<T> setValue(List<T> value) {
        setState(STATE_VALUE, value);
        return this;
    }


    /**
     * 指定选中项
     **/

    public List<T> getValue() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_VALUE, listTypeReference);
    }

    /**
     * 默认的选中项
     **/
    public List<T> getDefaultValue() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_DEFAULT_VALUE, listTypeReference);


    }

    /**
     * 默认的选中项
     *
     * @param defaultValue 默认值：[]
     **/
    public Cascader<T> setDefaultValue(List<T> defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


}