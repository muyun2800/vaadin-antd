package com.muyun.vaadin.antd.cascader;

import cn.hutool.json.JSONUtil;
import elemental.json.impl.JreJsonArray;
import elemental.json.impl.JsonUtil;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * MultiCascader2
 *
 * @author muyun
 **/
public class MultiCascader<T> extends BaseCascader<MultiCascader<T>> {

    protected Class<T> valueType;

    public MultiCascader(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
        //
        setState(STATE_MULTIPLE, true);
    }


    // ************************************************ values 相关 *****************************************************

    /**
     * @return
     */
    public List<List<T>> getValue() {
        // rawValue为一个二维数组，
        JreJsonArray rawValue = (JreJsonArray) getElement().getPropertyRaw(STATE_VALUE);
        String json = JsonUtil.stringify(rawValue);
        return (List<List<T>>) (Object) JSONUtil.toList(json, List.class);
    }

    public MultiCascader<T> setValue(List<List<T>> value) {
        setState(STATE_VALUE, value);
        return this;
    }

    /**
     * @return
     */
    public List<List<T>> getDefaultValue() {
        JreJsonArray rawValue = (JreJsonArray) getElement().getPropertyRaw(STATE_DEFAULT_VALUE);
        String json = JsonUtil.stringify(rawValue);
        return (List<List<T>>) (Object) JSONUtil.toList(json, List.class);
    }


    public MultiCascader<T> setDefaultValue(List<List<T>> defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }

}