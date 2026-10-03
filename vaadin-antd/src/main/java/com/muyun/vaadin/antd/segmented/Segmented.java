package com.muyun.vaadin.antd.segmented;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.segmented.enums.SegmentedShape;
import com.muyun.vaadin.antd.segmented.event.SegmentedChangeEvent;
import com.muyun.vaadin.antd.segmented.props.SegmentedOption;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Segmented
 *
 * @author muyun
 **/
@JsModule("./antd/segmented/segmented.tsx")
@Tag("antd-segmented")
public class Segmented<T> extends BaseAntdComponent<Segmented<T>> {

    private Class<T> valueType;


    public Segmented(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }


    /**
     * 将宽度调整为父元素宽度的选项
     **/
    public Boolean getBlock() {
        return getState(STATE_BLOCK, Boolean.class);
    }

    /**
     * 将宽度调整为父元素宽度的选项
     *
     * @param block 默认值：false
     **/
    public Segmented<T> setBlock(Boolean block) {
        setState(STATE_BLOCK, block);
        return this;
    }


    /**
     * 默认选中的值
     **/
    public Double getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, Double.class);
    }


    /**
     * 默认选中的值
     *
     * @param defaultValue 默认值：-
     **/
    public Segmented<T> setDefaultValue(T defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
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
    public Segmented<T> setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 数据化配置选项内容
     **/
    public Double getOptions() {
        return getState(STATE_OPTIONS, Double.class);
    }

    /**
     * 数据化配置选项内容
     *
     * @param options 默认值：[]
     **/
    public Segmented<T> setOptionValues(Collection<T> options) {
        setState(STATE_OPTIONS, options);
        return this;
    }

    public Segmented<T> setOptionValues(T... options) {
        return setOptionValues(Arrays.asList(options));
    }


    /**
     * 数据化配置选项内容
     *
     * @param options 默认值：-
     **/
    public <T2> Segmented<T> setOptions(Collection<SegmentedOption<T2>> options) {
        setState(STATE_OPTIONS, options);
        return this;
    }

    /**
     * 数据化配置选项内容
     *
     * @param options 默认值：-
     **/
    @SafeVarargs
    public final <T2> Segmented<T> setOptions(SegmentedOption<T2>... options) {
        setOptions(List.of(options));
        return this;
    }


    /**
     * 控件尺寸
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 控件尺寸
     *
     * @param size 默认值：middle
     **/
    public Segmented<T> setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 排列方向
     **/
    public Boolean getVertical() {
        return getState("vertical", Boolean.class);
    }

    /**
     * 排列方向
     *
     * @param vertical 默认值：false
     **/
    public Segmented<T> setVertical(Boolean vertical) {
        setState("vertical", vertical);
        return this;
    }


    /**
     * 形状
     **/
    public SegmentedShape getShape() {
        return getState(STATE_SHAPE, SegmentedShape.class);
    }

    /**
     * 形状
     *
     * @param shape 默认值：default
     **/
    public Segmented<T> setShape(SegmentedShape shape) {
        setState(STATE_SHAPE, shape);
        return this;
    }


    /**
     * Segmented 下所有 input[type="radio"] 的 name 属性。若未设置，则将回退到随机生成的名称
     **/
    public String getName() {
        return getState(STATE_NAME, String.class);
    }

    /**
     * Segmented 下所有 input[type="radio"] 的 name 属性。若未设置，则将回退到随机生成的名称
     *
     * @param name 默认值：
     **/
    public Segmented<T> setName(String name) {
        setState(STATE_NAME, name);
        return this;
    }


    /**
     * 当前选中的值
     **/
    public T getValue() {
        try {
            return (T) getState(STATE_VALUE, Object.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * 当前选中的值
     *
     * @param value 默认值：
     **/
    public Segmented<T> setValue(T value) {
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
    public Segmented<T> addChangeListener(ComponentEventListener<SegmentedChangeEvent> listener) {
        super.addListener(SegmentedChangeEvent.class, listener);
        return this;
    }


}