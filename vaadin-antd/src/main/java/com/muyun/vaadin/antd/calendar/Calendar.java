package com.muyun.vaadin.antd.calendar;

import com.muyun.vaadin.antd.calendar.event.CalendarChangeEvent;
import com.muyun.vaadin.antd.calendar.event.CalendarPanelChangeEvent;
import com.muyun.vaadin.antd.calendar.event.CalendarSelectEvent;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Calendar
 *
 * @author muyun
 **/
@JsModule("./antd/calendar/calendar.tsx")
@Tag("antd-calendar")
public class Calendar extends BaseAntdComponent<Calendar> {


    public Calendar() {
        // 注册状态监听器
        addStateChangeListener(STATE_VALUE, Object.class, p -> {
        });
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
    public Calendar setCellRender(String cellRender) {
        setState("cellRender", cellRender);
        return this;
    }


    /**
     * 自定义单元格的内容
     **/
    public String getFullCellRender() {
        return getState("fullCellRender", String.class);
    }

    /**
     * 自定义单元格的内容
     *
     * @param fullCellRender 默认值：-
     **/
    public Calendar setFullCellRender(String fullCellRender) {
        setState("fullCellRender", fullCellRender);
        return this;
    }


    /**
     * 默认展示的日期
     **/
    public String getDefaultValue() {
        return getState(STATE_DEFAULT_VALUE, String.class);
    }

    /**
     * 默认展示的日期
     *
     * @param defaultValue 默认值：-
     **/
    public Calendar setDefaultValue(String defaultValue) {
        setState(STATE_DEFAULT_VALUE, defaultValue);
        return this;
    }


    /**
     * 不可选择的日期，参数为当前 value，注意使用时不要直接修改
     **/
    public Boolean getDisabledDate() {
        return getState("disabledDate", Boolean.class);
    }

    /**
     * 不可选择的日期，参数为当前 value，注意使用时不要直接修改
     *
     * @param disabledDate 默认值：-
     **/
    public Calendar setDisabledDate(Boolean disabledDate) {
        setState("disabledDate", disabledDate);
        return this;
    }


    /**
     * 是否全屏显示
     **/
    public Boolean getFullscreen() {
        return getState("fullscreen", Boolean.class);
    }

    /**
     * 是否全屏显示
     *
     * @param fullscreen 默认值：true
     **/
    public Calendar setFullscreen(Boolean fullscreen) {
        setState("fullscreen", fullscreen);
        return this;
    }


    /**
     * 是否显示周数列
     **/
    public Boolean getShowWeek() {
        return getState("showWeek", Boolean.class);
    }

    /**
     * 是否显示周数列
     *
     * @param showWeek 默认值：false
     **/
    public Calendar setShowWeek(Boolean showWeek) {
        setState("showWeek", showWeek);
        return this;
    }


    /**
     * 自定义头部内容
     **/
    public String getHeaderRender() {
        return getState("headerRender", String.class);
    }

    /**
     * 自定义头部内容
     *
     * @param headerRender 默认值：-
     **/
    public Calendar setHeaderRender(String headerRender) {
        setState("headerRender", headerRender);
        return this;
    }


    /**
     * 国际化配置
     *
     * @param locale 默认值：(默认配置)
     **/
    public Calendar setLocale(String locale) {
        setState("locale", locale);
        return this;
    }


    /**
     * 初始模式
     **/
    public String getMode() {
        return getState(STATE_MODE, String.class);
    }

    /**
     * 初始模式
     *
     * @param mode 默认值：month
     **/
    public Calendar setMode(String mode) {
        setState(STATE_MODE, mode);
        return this;
    }


    /**
     * 设置可以显示的日期
     **/
    public String getValidRange() {
        return getState("validRange", String.class);
    }

    /**
     * 设置可以显示的日期
     *
     * @param validRange 默认值：-
     **/
    public Calendar setValidRange(String validRange) {
        setState("validRange", validRange);
        return this;
    }


    /**
     * 展示日期
     **/
    public String getValue() {
        return getState(STATE_VALUE, String.class);
    }

    /**
     * 展示日期
     *
     * @param value 默认值：-
     **/
    public Calendar setValue(String value) {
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
    public Calendar addChangeListener(ComponentEventListener<CalendarChangeEvent> listener) {
        super.addListener(CalendarChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Calendar addPanelChangeListener(ComponentEventListener<CalendarPanelChangeEvent> listener) {
        super.addListener(CalendarPanelChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Calendar addSelectListener(ComponentEventListener<CalendarSelectEvent> listener) {
        super.addListener(CalendarSelectEvent.class, listener);
        return this;
    }


}