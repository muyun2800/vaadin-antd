package com.muyun.vaadin.antd.qrcode;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.qrcode.enums.QRCodeErrorLevel;
import com.muyun.vaadin.antd.qrcode.enums.QRCodeStatus;
import com.muyun.vaadin.antd.qrcode.enums.QRCodeType;
import com.muyun.vaadin.antd.qrcode.event.QRCodeRefreshEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * QRCode
 *
 * @author muyun
 **/
@JsModule("./antd/qrcode/qrcode.tsx")
@Tag("antd-qrcode")
public class QRCode extends BaseAntdComponent<QRCode> {

    public QRCode() {
        // nop
    }


    /**
     * 扫描后的文本
     **/
    public String getValue() {
        return getState(STATE_VALUE, String.class);
    }

    /**
     * 扫描后的文本
     *
     * @param value 默认值：-
     **/
    public QRCode setValue(String value) {
        setState(STATE_VALUE, value);
        return this;
    }


    /**
     * 渲染类型
     **/
    public QRCodeType getType() {
        return getState(STATE_TYPE, QRCodeType.class);
    }

    /**
     * 渲染类型
     *
     * @param type 默认值：canvas
     **/
    public QRCode setType(QRCodeType type) {
        setState(STATE_TYPE, type);
        return this;
    }


    /**
     * 二维码中图片的地址（目前只支持图片地址）
     **/
    public String getIcon() {
        return getState("icon", String.class);
    }

    /**
     * 二维码中图片的地址（目前只支持图片地址）
     *
     * @param iconUrl 默认值：-
     **/
    public QRCode setIcon(String iconUrl) {
        setState("icon", iconUrl);
        return this;
    }


    /**
     * 二维码大小
     **/
    public Double getSize() {
        return getState(STATE_SIZE, Double.class);
    }

    /**
     * 二维码大小
     *
     * @param size 默认值：160
     **/
    public QRCode setSize(Number size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 二维码中图片的大小
     **/
    public Double getIconSize() {
        return getState("iconSize", Double.class);
    }

    /**
     * 二维码中图片的大小
     *
     * @param iconSize 默认值：40
     **/
    public QRCode setIconSize(Number iconSize) {
        setState("iconSize", iconSize);
        return this;
    }


    /**
     * 二维码颜色
     **/
    public String getColor() {
        return getState("color", String.class);
    }

    /**
     * 二维码颜色
     *
     * @param color 默认值：#000
     **/
    public QRCode setColor(String color) {
        setState("color", color);
        return this;
    }


    /**
     * 二维码背景颜色
     **/
    public String getBgColor() {
        return getState("bgColor", String.class);
    }

    /**
     * 二维码背景颜色
     *
     * @param bgColor 默认值：transparent
     **/
    public QRCode setBgColor(String bgColor) {
        setState("bgColor", bgColor);
        return this;
    }


    /**
     * 是否有边框
     **/
    public Boolean getBordered() {
        return getState("bordered", Boolean.class);
    }

    /**
     * 是否有边框
     *
     * @param bordered 默认值：true
     **/
    public QRCode setBordered(Boolean bordered) {
        setState("bordered", bordered);
        return this;
    }


    /**
     * 二维码纠错等级
     **/
    public QRCodeErrorLevel getErrorLevel() {
        return getState("errorLevel", QRCodeErrorLevel.class);
    }

    /**
     * 二维码纠错等级
     *
     * @param errorLevel 默认值：M
     **/
    public QRCode setErrorLevel(QRCodeErrorLevel errorLevel) {
        setState("errorLevel", errorLevel);
        return this;
    }


    /**
     * 二维码状态
     **/
    public QRCodeStatus getStatus() {
        return getState(STATE_STATUS, QRCodeStatus.class);
    }

    /**
     * 二维码状态
     *
     * @param status 默认值：active
     **/
    public QRCode setStatus(QRCodeStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }


    /**
     * 自定义状态渲染器
     **/
    public String getStatusRender() {
        return getState("statusRender", String.class);
    }

    /**
     * 自定义状态渲染器
     *
     * @param statusRender 默认值：-
     **/
    public QRCode setStatusRender(String statusRender) {
        setState("statusRender", statusRender);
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
    public QRCode addRefreshListener(ComponentEventListener<QRCodeRefreshEvent> listener) {
        super.addListener(QRCodeRefreshEvent.class, listener);
        return this;
    }


}