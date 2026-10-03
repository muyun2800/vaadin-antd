package com.muyun.vaadin.antd.colorpicker;

import com.muyun.vaadin.antd.colorpicker.enums.ColorFormat;
import com.muyun.vaadin.antd.colorpicker.enums.ColorMode;
import com.muyun.vaadin.antd.colorpicker.enums.ColorPickerTrigger;
import com.muyun.vaadin.antd.colorpicker.event.*;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.TooltipPlacement;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * ColorPicker
 *
 * @author muyun
 **/

@JsModule("./antd/colorpicker/color-picker.tsx")
@Tag("antd-color-picker")
public class ColorPicker extends BaseAntdComponent<ColorPicker> {


    public ColorPicker() {
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }


    /**
     * 允许清除选择的颜色
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 允许清除选择的颜色
     *
     * @param allowClear 默认值：false
     **/
    public ColorPicker setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return this;
    }


    /**
     * 配置弹出的箭头
     **/
    public Boolean getArrow() {
        return getState(STATE_ARROW, Boolean.class);
    }

    /**
     * 配置弹出的箭头
     *
     * @param arrow 默认值：true
     **/
    public ColorPicker setArrow(Boolean arrow) {
        setState(STATE_ARROW, arrow);
        return this;
    }


    /**
     * 颜色选择器的触发器
     **/
    public String getReactChildren() {
        return getState("reactChildren", String.class);
    }

    /**
     * 颜色选择器的触发器
     *
     * @param reactChildren 默认值：-
     **/
    public ColorPicker setReactChildren(String reactChildren) {
        setState("reactChildren", reactChildren);
        return this;
    }


    /**
     * 颜色默认的值
     **/
    public String getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 颜色默认的值
     *
     * @param defaultValue 默认值：-
     **/
    public ColorPicker setDefaultValue(String defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 颜色格式默认的值
     **/
    public ColorFormat getDefaultFormat() {
        return getState("defaultFormat", ColorFormat.class);
    }

    /**
     * 颜色格式默认的值
     *
     * @param defaultFormat 默认值：hex
     **/
    public ColorPicker setDefaultFormat(ColorFormat defaultFormat) {
        setState("defaultFormat", defaultFormat);
        return this;
    }


    /**
     * 禁用颜色选择器
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用颜色选择器
     *
     * @param disabled 默认值：-
     **/
    public ColorPicker setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 禁用透明度
     **/
    public Boolean getDisabledAlpha() {
        return getState("disabledAlpha", Boolean.class);
    }

    /**
     * 禁用透明度
     *
     * @param disabledAlpha 默认值：-
     **/
    public ColorPicker setDisabledAlpha(Boolean disabledAlpha) {
        setState("disabledAlpha", disabledAlpha);
        return this;
    }


    /**
     * 禁用选择颜色格式
     **/
    public Boolean getDisabledFormat() {
        return getState("disabledFormat", Boolean.class);
    }

    /**
     * 禁用选择颜色格式
     *
     * @param disabledFormat 默认值：-
     **/
    public ColorPicker setDisabledFormat(Boolean disabledFormat) {
        setState("disabledFormat", disabledFormat);
        return this;
    }


    /**
     * 关闭后是否销毁弹窗
     **/
    public Boolean getDestroyOnHidden() {
        return getState("destroyOnHidden", Boolean.class);
    }

    /**
     * 关闭后是否销毁弹窗
     *
     * @param destroyOnHidden 默认值：false
     **/
    public ColorPicker setDestroyOnHidden(Boolean destroyOnHidden) {
        setState("destroyOnHidden", destroyOnHidden);
        return this;
    }


    /**
     * 颜色格式
     **/
    public ColorFormat getFormat() {
        return getState("format", ColorFormat.class);
    }

    /**
     * 颜色格式
     *
     * @param format 默认值：-
     **/
    public ColorPicker setFormat(ColorFormat format) {
        setState("format", format);
        return this;
    }


    /**
     * 选择器模式，用于配置单色与渐变
     **/
    public ColorMode getMode() {
        return getState(STATE_MODE, ColorMode.class);
    }

    /**
     * 选择器模式，用于配置单色与渐变
     *
     * @param mode 默认值：single
     **/
    public ColorPicker setMode(ColorMode mode) {
        setState(STATE_MODE, mode);
        return this;
    }

    /**
     * 选择器模式，用于配置单色与渐变
     *
     * @param mode 默认值：single
     **/
    public ColorPicker setMode(ColorMode[] mode) {
        setState(STATE_MODE, mode);
        return this;
    }


    /**
     * 是否显示弹出窗口
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 是否显示弹出窗口
     *
     * @param open 默认值：-
     **/
    public ColorPicker setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }


    /**
     * 预设的颜色
     **/
    public Boolean getPresets() {
        return getState("presets", Boolean.class);
    }

    /**
     * 预设的颜色
     *
     * @param presets 默认值：-
     **/
    public ColorPicker setPresets(Boolean presets) {
        setState("presets", presets);
        return this;
    }


    /**
     * 弹出窗口的位置
     **/
    public TooltipPlacement getPlacement() {
        return getState(STATE_PLACEMENT, TooltipPlacement.class);
    }

    /**
     * 弹出窗口的位置
     *
     * @param placement 默认值：bottomLeft
     **/
    public ColorPicker setPlacement(TooltipPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }


    /**
     * 自定义渲染面板
     **/
    public String getPanelRender() {
        return getState("panelRender", String.class);
    }

    /**
     * 自定义渲染面板
     *
     * @param panelRender 默认值：-
     **/
    public ColorPicker setPanelRender(String panelRender) {
        setState("panelRender", panelRender);
        return this;
    }


    /**
     * 显示颜色文本
     **/
    public Boolean getShowText() {
        return getState("showText", Boolean.class);
    }

    /**
     * 显示颜色文本
     *
     * @param showText 默认值：-
     **/
    public ColorPicker setShowText(Boolean showText) {
        setState("showText", showText);
        return this;
    }


    /**
     * 设置触发器大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 设置触发器大小
     *
     * @param size 默认值：middle
     **/
    public ColorPicker setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 颜色选择器的触发模式
     **/
    public ColorPickerTrigger getTrigger() {
        return getState(STATE_TRIGGER, ColorPickerTrigger.class);
    }

    /**
     * 颜色选择器的触发模式
     *
     * @param trigger 默认值：click
     **/
    public ColorPicker setTrigger(ColorPickerTrigger trigger) {
        setState(STATE_TRIGGER, trigger);
        return this;
    }

    /**
     * 颜色的值,  hex值, 比如 #fcf6d6
     **/
    public String getValue() {
        return getState(STATE_VALUE, String.class);
    }


    /**
     * 颜色的值
     *
     * @param value hex值, 比如 #fcf6d6
     **/
    public ColorPicker setValue(String value) {
        setState(STATE_VALUE, value);
        return this;
    }

    /**
     * @return
     */
    public Boolean getReadOnly() {
        return getState(STATE_READ_ONLY, Boolean.class);
    }


    /**
     * @param readOnly
     * @return
     */
    public ColorPicker setReadOnly(Boolean readOnly) {
        setState(STATE_READ_ONLY, readOnly);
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
    public ColorPicker addChangeListener(ComponentEventListener<ColorPickerChangeEvent> listener) {
        super.addListener(ColorPickerChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public ColorPicker addChangeCompleteListener(ComponentEventListener<ColorPickerChangeCompleteEvent> listener) {
        super.addListener(ColorPickerChangeCompleteEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public ColorPicker addFormatChangeListener(ComponentEventListener<ColorPickerFormatChangeEvent> listener) {
        super.addListener(ColorPickerFormatChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public ColorPicker addOpenChangeListener(ComponentEventListener<ColorPickerOpenChangeEvent> listener) {
        super.addListener(ColorPickerOpenChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public ColorPicker addClearListener(ComponentEventListener<ColorPickerClearEvent> listener) {
        super.addListener(ColorPickerClearEvent.class, listener);
        return this;
    }


}