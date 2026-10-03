package com.muyun.vaadin.antd.datepicker;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.datepicker.enums.DataPickerPlacement;
import com.muyun.vaadin.antd.datepicker.enums.PanelMode;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.datepicker.event.DatePickerChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.time.LocalDateTime;

import static com.muyun.vaadin.antd.common.Constants.*;
import static com.muyun.vaadin.antd.common.util.DayjsUtils.formatToUtc;
import static com.muyun.vaadin.antd.common.util.DayjsUtils.parseFromUtc;

/**
 * DatePicker
 *
 * @author muyun
 **/

@JsModule("./antd/datepicker/date-picker.tsx")
@Tag("antd-date-picker")
public class DatePicker extends BaseAntdComponent<DatePicker> {


    public DatePicker(PickerMode picker) {
        this();
        this.setPicker(picker);

    }

    public DatePicker() {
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
    public DatePicker setAllowClear(Boolean allowClear) {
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
    public DatePicker setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return this;
    }


    /**
     * 自定义单元格的内容
     **/
    public String getCellRender() {
        return getState("cellRender", String.class);
    }

    /**
     * 自定义单元格的内容
     *
     * @param cellRender 默认值：-
     **/
    public DatePicker setCellRender(String cellRender) {
        setState("cellRender", cellRender);
        return this;
    }

    /**
     * 自定义面板
     **/
    public String getComponents() {
        return getState("components", String.class);
    }

    /**
     * 自定义面板
     *
     * @param components 默认值：-
     **/
    public DatePicker setComponents(String components) {
        setState("components", components);
        return this;
    }

    /**
     * 是否默认展开控制弹层
     **/
    public Boolean getDefaultOpen() {
        return getState("defaultOpen", Boolean.class);
    }

    /**
     * 是否默认展开控制弹层
     *
     * @param defaultOpen 默认值：-
     **/
    public DatePicker setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
        return this;
    }

    /**
     * 禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用
     *
     * @param disabled 默认值：false
     **/
    public DatePicker setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }

    /**
     * 不可选择的日期
     **/
    public Boolean getDisabledDate() {
        return getState("disabledDate", Boolean.class);
    }

    /**
     * 不可选择的日期
     *
     * @param disabledDate 默认值：-
     **/
    public DatePicker setDisabledDate(Boolean disabledDate) {
        setState("disabledDate", disabledDate);
        return this;
    }

    /**
     * 设置日期格式，为数组时支持多格式匹配，展示以第一个为准。配置参考 dayjs#format。示例：自定义格式
     **/
    public String getFormat() {
        return getState("format", String.class);
    }

    /**
     * 设置日期格式，为数组时支持多格式匹配，展示以第一个为准。配置参考 dayjs#format。示例：自定义格式
     *
     * @param format 默认值：rc-picker
     **/
    public DatePicker setFormat(String format) {
        setState("format", format);
        return this;
    }

    /**
     * 多选、范围时是否自动排序
     **/
    public Boolean getOrder() {
        return getState("order", Boolean.class);
    }

    /**
     * 多选、范围时是否自动排序
     *
     * @param order 默认值：true
     **/
    public DatePicker setOrder(Boolean order) {
        setState("order", order);
        return this;
    }

    /**
     * 失去焦点是否要清空输入框内无效内容
     **/
    public Boolean getPreserveInvalidOnBlur() {
        return getState("preserveInvalidOnBlur", Boolean.class);
    }

    /**
     * 失去焦点是否要清空输入框内无效内容
     *
     * @param preserveInvalidOnBlur 默认值：false
     **/
    public DatePicker setPreserveInvalidOnBlur(Boolean preserveInvalidOnBlur) {
        setState("preserveInvalidOnBlur", preserveInvalidOnBlur);
        return this;
    }

    /**
     * 额外的弹出日历 className
     **/
    public String getPopupClassName() {
        return getState("popupClassName", String.class);
    }

    /**
     * 额外的弹出日历 className
     *
     * @param popupClassName 默认值：-
     **/
    public DatePicker setPopupClassName(String popupClassName) {
        setState("popupClassName", popupClassName);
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
    public DatePicker setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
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
    public DatePicker setInputReadOnly(Boolean inputReadOnly) {
        setState("inputReadOnly", inputReadOnly);
        return this;
    }


    /**
     * 国际化配置
     *
     * @param locale 默认值：默认配置
     **/
    public DatePicker setLocale(String locale) {
        setState("locale", locale);
        return this;
    }

    /**
     * 最小日期，同样会限制面板的切换范围
     **/
    public String getMinDate() {
        return getState("minDate", String.class);
    }

    /**
     * 最小日期，同样会限制面板的切换范围
     *
     * @param minDate 默认值：-
     **/
    public DatePicker setMinDate(String minDate) {
        setState("minDate", minDate);
        return this;
    }

    /**
     * 最大日期，同样会限制面板的切换范围
     **/
    public String getMaxDate() {
        return getState("maxDate", String.class);
    }

    /**
     * 最大日期，同样会限制面板的切换范围
     *
     * @param maxDate 默认值：-
     **/
    public DatePicker setMaxDate(String maxDate) {
        setState("maxDate", maxDate);
        return this;
    }

    /**
     * 日期面板的状态（设置后无法选择年份/月份？）
     **/
    public PanelMode getMode() {
        return getState(STATE_MODE, PanelMode.class);
    }

    /**
     * 日期面板的状态（设置后无法选择年份/月份？）
     *
     * @param mode 默认值：-
     **/
    public DatePicker setMode(PanelMode mode) {
        setState(STATE_MODE, mode);
        return this;
    }

    /**
     * 是否需要确认按钮，为 false 时失去焦点即代表选择。当设置 multiple 时默认为 false
     **/
    public Boolean getNeedConfirm() {
        return getState("needConfirm", Boolean.class);
    }

    /**
     * 是否需要确认按钮，为 false 时失去焦点即代表选择。当设置 multiple 时默认为 false
     *
     * @param needConfirm 默认值：-
     **/
    public DatePicker setNeedConfirm(Boolean needConfirm) {
        setState("needConfirm", needConfirm);
        return this;
    }

    /**
     * 控制弹层是否展开
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 控制弹层是否展开
     *
     * @param open 默认值：-
     **/
    public DatePicker setOpen(Boolean open) {
        setState(STATE_OPEN, open);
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
    public DatePicker setPanelRender(String panelRender) {
        setState("panelRender", panelRender);
        return this;
    }

    /**
     * 设置选择器类型
     **/
    public PickerMode getPicker() {
        return getState("picker", PickerMode.class);
    }

    /**
     * 设置选择器类型
     *
     * @param picker 默认值：date
     **/
    public DatePicker setPicker(PickerMode picker) {
        setState("picker", picker);
        return this;
    }

    /**
     * 输入框提示文字
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 输入框提示文字
     *
     * @param placeholder 默认值：-
     **/
    public DatePicker setPlaceholder(String placeholder) {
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
    public DatePicker setPlacement(DataPickerPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return this;
    }

    /**
     * 额外的弹出日历样式
     **/
    public ReactStyle getPopupStyle() {
        return getState("popupStyle", ReactStyle.class);
    }

    /**
     * 额外的弹出日历样式
     *
     * @param popupStyle 默认值：{}
     **/
    public DatePicker setPopupStyle(ReactStyle popupStyle) {
        setState("popupStyle", popupStyle);
        return this;
    }

    /**
     * 预设时间范围快捷选择, 自 5.8.0 起 value 支持函数返回值
     **/
    public String getPresets() {
        return getState("presets", String.class);
    }

    /**
     * 预设时间范围快捷选择, 自 5.8.0 起 value 支持函数返回值
     *
     * @param presets 默认值：-
     **/
    public DatePicker setPresets(String presets) {
        setState("presets", presets);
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
    public DatePicker setSize(SizeType size) {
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
    public DatePicker setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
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
    public DatePicker setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }

    /**
     * 默认面板日期，每次面板打开时会被重置到该日期
     **/
    public String getDefaultPickerValue() {
        return getState("defaultPickerValue", String.class);
    }

    /**
     * 默认面板日期，每次面板打开时会被重置到该日期
     *
     * @param defaultPickerValue 默认值：-
     **/
    public DatePicker setDefaultPickerValue(String defaultPickerValue) {
        setState("defaultPickerValue", defaultPickerValue);
        return this;
    }

    /**
     * 默认日期，如果开始时间或结束时间为 null 或者 undefined，日期范围将是一个开区间
     **/
    public String getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 默认日期，如果开始时间或结束时间为 null 或者 undefined，日期范围将是一个开区间
     *
     * @param defaultValue 默认值：-
     **/
//    public DatePicker setDefaultValue(String defaultValue) {
//        setState(STATE_DEFAULT_VALUE, defaultValue);
//        return this;
//    }


    /**
     * 默认日期，如果开始时间或结束时间为 null 或者 undefined，日期范围将是一个开区间
     *
     * @param defaultValue 默认值：-
     **/
    public DatePicker setDefaultValue(LocalDateTime defaultValue) {
        String utc0Time = formatToUtc(defaultValue);
        setState(STATE_DEFAULT_VALUE, utc0Time);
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
    public DatePicker setDisabledTime(String disabledTime) {
        setState("disabledTime", disabledTime);
        return this;
    }

    /**
     * 是否为多选，不支持 showTime
     **/
    public Boolean getMultiple() {
        return getState(STATE_MULTIPLE, Boolean.class);
    }

    /**
     * 是否为多选，不支持 showTime
     *
     * @param multiple 默认值：false
     **/
    public DatePicker setMultiple(Boolean multiple) {
        setState(STATE_MULTIPLE, multiple);
        return this;
    }

    /**
     * 面板日期，可以用于受控切换面板所在日期。配合 onPanelChange 使用。
     **/
    public String getPickerValue() {
        return getState("pickerValue", String.class);
    }

    /**
     * 面板日期，可以用于受控切换面板所在日期。配合 onPanelChange 使用。
     *
     * @param pickerValue 默认值：-
     **/
    public DatePicker setPickerValue(String pickerValue) {
        setState("pickerValue", pickerValue);
        return this;
    }

    /**
     * 在面板中添加额外的页脚
     **/
    public String getRenderExtraFooter() {
        return getState("renderExtraFooter", String.class);
    }

    /**
     * 在面板中添加额外的页脚
     *
     * @param renderExtraFooter 默认值：-
     **/
    public DatePicker setRenderExtraFooter(String renderExtraFooter) {
        setState("renderExtraFooter", renderExtraFooter);
        return this;
    }

    /**
     * 显示当前日期时间的快捷选择
     **/
    public Boolean getShowNow() {
        return getState("showNow", Boolean.class);
    }

    /**
     * 显示当前日期时间的快捷选择
     *
     * @param showNow 默认值：-
     **/
    public DatePicker setShowNow(Boolean showNow) {
        setState("showNow", showNow);
        return this;
    }

    /**
     * 增加时间选择功能
     **/
    public Boolean getShowTime() {
        return getState("showTime", Boolean.class);
    }

    /**
     * 增加时间选择功能
     *
     * @param showTime 默认值：TimePicker Options
     **/
    public DatePicker setShowTime(Boolean showTime) {
        setState("showTime", showTime);
        return this;
    }


    /**
     * DatePicker 下展示当前周
     **/
    public Boolean getShowWeek() {
        return getState("showWeek", Boolean.class);
    }

    /**
     * DatePicker 下展示当前周
     *
     * @param showWeek 默认值：false
     **/
    public DatePicker setShowWeek(Boolean showWeek) {
        setState("showWeek", showWeek);
        return this;
    }


    /**
     *
     **/

    public LocalDateTime getValue() {
        String dateUtc = getState(STATE_VALUE, String.class);
        if (dateUtc == null) {
            return null;
        }
        return parseFromUtc(dateUtc);
    }

    /**
     * @param localDateTime
     */

    public DatePicker setValue(LocalDateTime localDateTime) {
        String utc0Time = formatToUtc(localDateTime);
        setState(STATE_VALUE, utc0Time);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private DatePicker setHasNextIcon(boolean hasNextIcon) {
        setState("hasNextIcon", hasNextIcon);
        return this;
    }

    /**
     *
     **/
    public String getNextIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public DatePicker setNextIcon(Component nextIcon) {
        Element nextIconWrapper = getContentElement("nextIconWrapper");
        if (nextIcon == null) {
            setHasNextIcon(false);
            nextIconWrapper.removeAllChildren();
        } else {
            setHasNextIcon(true);
            nextIconWrapper.removeAllChildren();
            nextIconWrapper.appendChild(nextIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private DatePicker setHasPrefix(boolean hasPrefix) {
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
    public DatePicker setPrefix(String prefixText) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement("prefixWrapper");
        prefixWrapper.setText(prefixText);
        return this;
    }

    /**
     *
     **/
    public DatePicker setPrefix(Component prefix) {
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
    private DatePicker setHasPrevIcon(boolean hasPrevIcon) {
        setState("hasPrevIcon", hasPrevIcon);
        return this;
    }

    /**
     *
     **/
    public String getPrevIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public DatePicker setPrevIcon(Component prevIcon) {
        Element prevIconWrapper = getContentElement("prevIconWrapper");
        if (prevIcon == null) {
            setHasPrevIcon(false);
            prevIconWrapper.removeAllChildren();
        } else {
            setHasPrevIcon(true);
            prevIconWrapper.removeAllChildren();
            prevIconWrapper.appendChild(prevIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private DatePicker setHasSuffixIcon(boolean hasSuffixIcon) {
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
    public DatePicker setSuffixIcon(Component suffixIcon) {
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

    /**
     *
     **/
    private DatePicker setHasSuperNextIcon(boolean hasSuperNextIcon) {
        setState("hasSuperNextIcon", hasSuperNextIcon);
        return this;
    }

    /**
     *
     **/
    public String getSuperNextIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public DatePicker setSuperNextIcon(Component superNextIcon) {
        Element superNextIconWrapper = getContentElement("superNextIconWrapper");
        if (superNextIcon == null) {
            setHasSuperNextIcon(false);
            superNextIconWrapper.removeAllChildren();
        } else {
            setHasSuperNextIcon(true);
            superNextIconWrapper.removeAllChildren();
            superNextIconWrapper.appendChild(superNextIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private DatePicker setHasSuperPrevIcon(boolean hasSuperPrevIcon) {
        setState("hasSuperPrevIcon", hasSuperPrevIcon);
        return this;
    }

    /**
     *
     **/
    public String getSuperPrevIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public DatePicker setSuperPrevIcon(Component superPrevIcon) {
        Element superPrevIconWrapper = getContentElement("superPrevIconWrapper");
        if (superPrevIcon == null) {
            setHasSuperPrevIcon(false);
            superPrevIconWrapper.removeAllChildren();
        } else {
            setHasSuperPrevIcon(true);
            superPrevIconWrapper.removeAllChildren();
            superPrevIconWrapper.appendChild(superPrevIcon.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public DatePicker addChangeListener(ComponentEventListener<DatePickerChangeEvent> listener) {
        super.addListener(DatePickerChangeEvent.class, listener);
        return this;
    }


}