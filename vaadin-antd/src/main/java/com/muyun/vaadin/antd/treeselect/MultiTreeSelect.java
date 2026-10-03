package com.muyun.vaadin.antd.treeselect;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.util.TypeUtils;

import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * TreeSelect
 *
 * @author muyun
 **/


public class MultiTreeSelect<T> extends BaseTreeSelect<MultiTreeSelect<T>> {


    protected Class<T> valueType;


    public MultiTreeSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
        // 设置为多选
        super.setState(STATE_MULTIPLE, true);
    }


    // ************************************************ values 相关 *****************************************************

    /**
     * @return
     */
    public List<T> getValue() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_VALUE, listTypeReference);
    }

    public MultiTreeSelect<T> setValue(List<T> value) {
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


    public MultiTreeSelect<T> setDefaultValue(List<T> defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }
}