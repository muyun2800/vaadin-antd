package com.muyun.vaadin.antd.slider;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.slider.event.SliderChangeCompleteEvent;
import com.muyun.vaadin.antd.slider.event.SliderChangeEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Map;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Slider
 *
 * @author muyun
 **/
@JsModule("./antd/slider/slider.tsx")
@Tag("antd-slider")
public class Slider extends BaseAntdComponent<Slider> {


    public Slider() {
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Boolean.class, p -> {
        });
    }

    public Slider(Number defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Boolean.class, p -> {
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
    public Slider setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 设置初始取值。当 range 为 false 时，使用 number，否则用 [number, number]
     **/
    public Double getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, Double.class);
    }

    /**
     * 设置初始取值。当 range 为 false 时，使用 number，否则用 [number, number]
     *
     * @param defaultValue 默认值：0 | [0, 0]
     **/
    public Slider setDefaultValue(Number defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 值为 true 时，滑块为禁用状态
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 值为 true 时，滑块为禁用状态
     *
     * @param disabled 默认值：false
     **/
    public Slider setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 支持使用键盘操作 handler
     **/
    public Boolean getKeyboard() {
        return getState("keyboard", Boolean.class);
    }

    /**
     * 支持使用键盘操作 handler
     *
     * @param keyboard 默认值：true
     **/
    public Slider setKeyboard(Boolean keyboard) {
        setState("keyboard", keyboard);
        return this;
    }


    /**
     * 是否只能拖拽到刻度上
     **/
    public Boolean getDots() {
        return getState("dots", Boolean.class);
    }

    /**
     * 是否只能拖拽到刻度上
     *
     * @param dots 默认值：false
     **/
    public Slider setDots(Boolean dots) {
        setState("dots", dots);
        return this;
    }


    /**
     * marks 不为空对象时有效，值为 true 时表示值为包含关系，false 表示并列
     **/
    public Boolean getIncluded() {
        return getState("included", Boolean.class);
    }

    /**
     * marks 不为空对象时有效，值为 true 时表示值为包含关系，false 表示并列
     *
     * @param included 默认值：true
     **/
    public Slider setIncluded(Boolean included) {
        setState("included", included);
        return this;
    }


    /**
     * 刻度标记，key 的类型必须为 number 且取值在闭区间 [min, max] 内，每个标签可以单独设置样式
     **/
    public String getMarks() {
        return getState("marks", String.class);
    }

    /**
     * 刻度标记，key 的类型必须为 number 且取值在闭区间 [min, max] 内，每个标签可以单独设置样式
     *
     * @param marks 默认值：{ number: ReactNode } or { number: { style: CSSProperties, label: ReactNode } }
     **/
    public Slider setMarks(Map<Number, String> marks) {
        setState("marks", marks);
        return this;
    }


    /**
     * 最大值
     **/
    public Double getMax() {
        return getState("max", Double.class);
    }

    /**
     * 最大值
     *
     * @param max 默认值：100
     **/
    public Slider setMax(Number max) {
        setState("max", max);
        return this;
    }


    /**
     * 最小值
     **/
    public Double getMin() {
        return getState("min", Double.class);
    }

    /**
     * 最小值
     *
     * @param min 默认值：0
     **/
    public Slider setMin(Number min) {
        setState("min", min);
        return this;
    }


    /**
     * 双滑块模式
     **/
    public Boolean getRange() {
        return getState("range", Boolean.class);
    }

    /**
     * 双滑块模式
     *
     * @param range 默认值：false
     **/
    public Slider setRange(Boolean range) {
        setState("range", range);
        return this;
    }


    /**
     * 反向坐标轴
     **/
    public Boolean getReverse() {
        return getState("reverse", Boolean.class);
    }

    /**
     * 反向坐标轴
     *
     * @param reverse 默认值：false
     **/
    public Slider setReverse(Boolean reverse) {
        setState("reverse", reverse);
        return this;
    }


    /**
     * 步长，取值必须大于 0，并且可被 (max - min) 整除。当 marks 不为空对象时，可以设置 step 为 null，此时 Slider 的可选值仅有 marks、min 和 max
     **/
    public Double getStep() {
        return getState("step", Double.class);
    }

    /**
     * 步长，取值必须大于 0，并且可被 (max - min) 整除。当 marks 不为空对象时，可以设置 step 为 null，此时 Slider 的可选值仅有 marks、min 和 max
     *
     * @param step 默认值：1
     **/
    public Slider setStep(Number step) {
        setState("step", step);
        return this;
    }


    /**
     * 设置 Tooltip 相关属性
     **/
    public String getTooltip() {
        return getState("tooltip", String.class);
    }

    /**
     * 设置 Tooltip 相关属性
     *
     * @param tooltip 默认值：-
     **/
    public Slider setTooltip(String tooltip) {
        setState("tooltip", tooltip);
        return this;
    }


    /**
     * 值为 true 时，Slider 为垂直方向
     **/
    public Boolean getVertical() {
        return getState("vertical", Boolean.class);
    }

    /**
     * 值为 true 时，Slider 为垂直方向
     *
     * @param vertical 默认值：false
     **/
    public Slider setVertical(Boolean vertical) {
        setState("vertical", vertical);
        return this;
    }


    /**
     * 设置当前取值。当 range 为 false 时，使用 number，否则用 [number, number]
     **/

    public Double getValue() {
        return getState(STATE_VALUE, Double.class);
    }


    /**
     * 设置当前取值。当 range 为 false 时，使用 number，否则用 [number, number]
     *
     * @param value 默认值：-
     **/

    public Slider setValue(Number value) {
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
    public Slider addChangeCompleteListener(ComponentEventListener<SliderChangeCompleteEvent> listener) {
        super.addListener(SliderChangeCompleteEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Slider addChangeListener(ComponentEventListener<SliderChangeEvent> listener) {
        super.addListener(SliderChangeEvent.class, listener);
        return this;
    }


}