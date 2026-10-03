package com.muyun.vaadin.antd.notification;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.notification.props.NotificationProps;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * @author muyun
 **/
@JsModule("./antd/notification/notification.js")
public class Notification {

    private Notification() {
        // nop
    }

    /**
     * @param message
     */
    public static void info(String message) {
        NotificationProps props = new NotificationProps(message);
        props.setType("info");
        open(props);
    }


    /**
     * @param message
     */
    public static void success(String message) {
        NotificationProps props = new NotificationProps(message);
        props.setType("success");
        open(props);
    }

    /**
     * @param message
     */
    public static void error(String message) {
        NotificationProps props = new NotificationProps(message);
        props.setType("error");
        open(props);
    }

    /**
     * @param message
     */
    public static void warning(String message) {
        NotificationProps props = new NotificationProps(message);
        props.setType("warning");
        open(props);
    }


    /**
     * @param notificationProps
     */
    public static void open(NotificationProps notificationProps) {
        String json = JSONUtil.toJsonStr(notificationProps);
        UI.getCurrent().getElement().executeJs("window.vaadin.antd.notification.open(" + json + ")");
    }


}