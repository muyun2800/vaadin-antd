package com.muyun.vaadin.antd.timepicker;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.datepicker.enums.DataPickerPlacement;
import com.muyun.vaadin.antd.timepicker.event.TimePickerCalendarChangeEvent;
import com.muyun.vaadin.antd.timepicker.event.TimePickerChangeEvent;
import com.muyun.vaadin.antd.timepicker.event.TimePickerOpenChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import static com.muyun.vaadin.antd.common.Constants.*;
import static com.muyun.vaadin.antd.common.util.DayjsUtils.formatToUtc;
import static com.muyun.vaadin.antd.common.util.DayjsUtils.parseFromUtc;

/**
 * TimePicker
 *
 * @author muyun
 **/
@JsModule("./antd/timepicker/time-picker.tsx")
@Tag("antd-time-picker")
public class TimePicker extends BaseAntdComponent<TimePicker> {


    public TimePicker() {
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
    }


    /**
     * 自定义清除按钮
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 自定义清除按钮
     *
     * @param allowClear 默认值：true
     **/
    public TimePicker setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return this;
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
    public TimePicker setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 自定义单元格的内容
     **/
    public Double getCellRender() {
        return getState("cellRender", Double.class);
    }

    /**
     * 自定义单元格的内容
     *
     * @param cellRender 默认值：-
     **/
    public TimePicker setCellRender(Number cellRender) {
        setState("cellRender", cellRender);
        return this;
    }


    /**
     * 在滚动时改变选择值
     **/
    public Boolean getChangeOnScroll() {
        return getState("changeOnScroll", Boolean.class);
    }

    /**
     * 在滚动时改变选择值
     *
     * @param changeOnScroll 默认值：false
     **/
    public TimePicker setChangeOnScroll(Boolean changeOnScroll) {
        setState("changeOnScroll", changeOnScroll);
        return this;
    }


    /**
     * 默认时间
     **/
    public String getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 默认时间
     *
     * @param defaultValue 默认值：-
     **/
    public TimePicker setDefaultValue(String defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }

    /**
     * 默认时间
     *
     * @param defaultValue 默认值：-
     **/
    public TimePicker setDefaultValue(LocalTime defaultValue) {
        // 补齐日期部分
        LocalDateTime localDateTime = LocalDateTime.of(LocalDate.now(), defaultValue);
        String utc0Time = formatToUtc(localDateTime);
        //
        setState(STATE_DEFAULT_VALUE, utc0Time);
        return this;
    }


    /**
     * 禁用全部操作
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用全部操作
     *
     * @param disabled 默认值：false
     **/
    public TimePicker setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 不可选择的时间
     **/
    public String getDisabledTime() {
        return getState("disabledTime", String.class);
    }

    /**
     * 不可选择的时间
     *
     * @param disabledTime 默认值：-
     **/
    public TimePicker setDisabledTime(String disabledTime) {
        setState("disabledTime", disabledTime);
        return this;
    }


    /**
     * 展示的时间格式
     **/
    public String getFormat() {
        return getState("format", String.class);
    }

    /**
     * 展示的时间格式
     *
     * @param format 默认值：HH:mm:ss
     **/
    public TimePicker setFormat(String format) {
        setState("format", format);
        return this;
    }


    /**
     * 定义浮层的容器，默认为 body 上新建 div
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 定义浮层的容器，默认为 body 上新建 div
     *
     * @param getPopupContainer 默认值：-
     **/
    public TimePicker setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }


    /**
     * 隐藏禁止选择的选项
     **/
    public Boolean getHideDisabledOptions() {
        return getState("hideDisabledOptions", Boolean.class);
    }

    /**
     * 隐藏禁止选择的选项
     *
     * @param hideDisabledOptions 默认值：false
     **/
    public TimePicker setHideDisabledOptions(Boolean hideDisabledOptions) {
        setState("hideDisabledOptions", hideDisabledOptions);
        return this;
    }


    /**
     * 小时选项间隔
     **/
    public Double getHourStep() {
        return getState("hourStep", Double.class);
    }

    /**
     * 小时选项间隔
     *
     * @param hourStep 默认值：1
     **/
    public TimePicker setHourStep(Number hourStep) {
        setState("hourStep", hourStep);
        return this;
    }


    /**
     * 设置输入框为只读（避免在移动设备上打开虚拟键盘）
     **/
    public Boolean getInputReadOnly() {
        return getState("inputReadOnly", Boolean.class);
    }

    /**
     * 设置输入框为只读（避免在移动设备上打开虚拟键盘）
     *
     * @param inputReadOnly 默认值：false
     **/
    public TimePicker setInputReadOnly(Boolean inputReadOnly) {
        setState("inputReadOnly", inputReadOnly);
        return this;
    }


    /**
     * 分钟选项间隔
     **/
    public Double getMinuteStep() {
        return getState("minuteStep", Double.class);
    }

    /**
     * 分钟选项间隔
     *
     * @param minuteStep 默认值：1
     **/
    public TimePicker setMinuteStep(Number minuteStep) {
        setState("minuteStep", minuteStep);
        return this;
    }


    /**
     * 是否需要确认按钮，为 false 时失去焦点即代表选择
     **/
    public Boolean getNeedConfirm() {
        return getState("needConfirm", Boolean.class);
    }

    /**
     * 是否需要确认按钮，为 false 时失去焦点即代表选择
     *
     * @param needConfirm 默认值：-
     **/
    public TimePicker setNeedConfirm(Boolean needConfirm) {
        setState("needConfirm", needConfirm);
        return this;
    }


    /**
     * 面板是否打开
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 面板是否打开
     *
     * @param open 默认值：false
     **/
    public TimePicker setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return this;
    }


    /**
     * 没有值的时候显示的内容
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 没有值的时候显示的内容
     *
     * @param placeholder 默认值：请选择时间
     **/
    public TimePicker setPlaceholder(String placeholder) {
        setState(STATE_PLACEHOLDER, placeholder);
        return this;
    }


    /**
     * 选择框弹出的位置
     **/
    public DataPickerPlacement getPlacement() {
        return getState(STATE_PLACEMENT, DataPickerPlacement.class);
    }

    /**
     * 选择框弹出的位置
     *
     * @param placement 默认值：bottomLeft
     **/
    public TimePicker setPlacement(DataPickerPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }


    /**
     * 弹出层类名
     **/
    public String getPopupClassName() {
        return getState("popupClassName", String.class);
    }

    /**
     * 弹出层类名
     *
     * @param popupClassName 默认值：-
     **/
    public TimePicker setPopupClassName(String popupClassName) {
        setState("popupClassName", popupClassName);
        return this;
    }


    /**
     * 弹出层样式对象
     **/
    public String getPopupStyle() {
        return getState("popupStyle", String.class);
    }

    /**
     * 弹出层样式对象
     *
     * @param popupStyle 默认值：-
     **/
    public TimePicker setPopupStyle(String popupStyle) {
        setState("popupStyle", popupStyle);
        return this;
    }


    /**
     * 选择框底部显示自定义的内容
     **/
    public String getRenderExtraFooter() {
        return getState("renderExtraFooter", String.class);
    }

    /**
     * 选择框底部显示自定义的内容
     *
     * @param renderExtraFooter 默认值：-
     **/
    public TimePicker setRenderExtraFooter(String renderExtraFooter) {
        setState("renderExtraFooter", renderExtraFooter);
        return this;
    }


    /**
     * 秒选项间隔
     **/
    public Double getSecondStep() {
        return getState("secondStep", Double.class);
    }

    /**
     * 秒选项间隔
     *
     * @param secondStep 默认值：1
     **/
    public TimePicker setSecondStep(Number secondStep) {
        setState("secondStep", secondStep);
        return this;
    }


    /**
     * 面板是否显示“此刻”按钮
     **/
    public Boolean getShowNow() {
        return getState("showNow", Boolean.class);
    }

    /**
     * 面板是否显示“此刻”按钮
     *
     * @param showNow 默认值：-
     **/
    public TimePicker setShowNow(Boolean showNow) {
        setState("showNow", showNow);
        return this;
    }


    /**
     * 输入框大小，large 高度为 40px，small 为 24px，默认是 32px
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 输入框大小，large 高度为 40px，small 为 24px，默认是 32px
     *
     * @param size 默认值：-
     **/
    public TimePicker setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 设置校验状态
     **/
    public InputStatus getStatus() {
        return getState(STATE_STATUS, InputStatus.class);
    }

    /**
     * 设置校验状态
     *
     * @param status 默认值：-
     **/
    public TimePicker setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }


    /**
     * 使用 12 小时制，为 true 时 format 默认为 h:mm:ss a
     **/
    public Boolean getUse12Hours() {
        return getState("use12Hours", Boolean.class);
    }

    /**
     * 使用 12 小时制，为 true 时 format 默认为 h:mm:ss a
     *
     * @param use12Hours 默认值：false
     **/
    public TimePicker setUse12Hours(Boolean use12Hours) {
        setState("use12Hours", use12Hours);
        return this;
    }


    /**
     * 形态变体
     **/
    public Variant getVariant() {
        return getState(STATE_VARIANT, Variant.class);
    }

    /**
     * 形态变体
     *
     * @param variant 默认值：outlined
     **/
    public TimePicker setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }


    /**
     * 当前时间
     **/
    public LocalTime getValue() {
        String dateUtc = getState(STATE_VALUE, String.class);
        if (dateUtc == null) {
            return null;
        }
        LocalDateTime localDateTime = parseFromUtc(dateUtc);
        return localDateTime.toLocalTime();
    }

    /**
     * 当前时间
     *
     * @param localTimeValue 默认值：-
     **/
    public TimePicker setValue(LocalTime localTimeValue) {
        // 补齐日期部分
        LocalDateTime localDateTime = LocalDateTime.of(LocalDate.now(), localTimeValue);
        String utc0Time = formatToUtc(localDateTime);
        //
        setState(STATE_VALUE, utc0Time);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private TimePicker setHasPrefix(boolean hasPrefix) {
        setState("hasPrefix", hasPrefix);
        return this;
    }

    /**
     *
     **/
    public String getPrefix() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public TimePicker setPrefix(String prefixText) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement("prefixWrapper");
        prefixWrapper.setText(prefixText);
        return this;
    }

    /**
     *
     **/
    public TimePicker setPrefix(Component prefix) {
        Element prefixWrapper = getContentElement("prefixWrapper");
        if (prefix == null) {
            setHasPrefix(false);
            prefixWrapper.removeAllChildren();
        } else {
            setHasPrefix(true);
            prefixWrapper.removeAllChildren();
            prefixWrapper.appendChild(prefix.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private TimePicker setHasSuffixIcon(boolean hasSuffixIcon) {
        setState("hasSuffixIcon", hasSuffixIcon);
        return this;
    }

    /**
     *
     **/
    public String getSuffixIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public TimePicker setSuffixIcon(Component suffixIcon) {
        Element suffixIconWrapper = getContentElement("suffixIconWrapper");
        if (suffixIcon == null) {
            setHasSuffixIcon(false);
            suffixIconWrapper.removeAllChildren();
        } else {
            setHasSuffixIcon(true);
            suffixIconWrapper.removeAllChildren();
            suffixIconWrapper.appendChild(suffixIcon.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public TimePicker addCalendarChangeListener(ComponentEventListener<TimePickerCalendarChangeEvent> listener) {
        super.addListener(TimePickerCalendarChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public TimePicker addChangeListener(ComponentEventListener<TimePickerChangeEvent> listener) {
        super.addListener(TimePickerChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public TimePicker addOpenChangeListener(ComponentEventListener<TimePickerOpenChangeEvent> listener) {
        super.addListener(TimePickerOpenChangeEvent.class, listener);
        return this;
    }


}