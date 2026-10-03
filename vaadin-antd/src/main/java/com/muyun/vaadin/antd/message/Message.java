package com.muyun.vaadin.antd.message;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.message.props.MessageProps;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.STATE_LOADING;

/**
 * @author muyun
 **/
@JsModule("./antd/message/message.js")
public class Message {

    private Message() {
        // nop
    }


    /**
     * @param content
     */
    public static void info(String content) {
        MessageProps props = new MessageProps(content);
        props.setType("info");
        open(props);
    }


    /**
     * @param content
     */
    public static void success(String content) {
        MessageProps props = new MessageProps(content);
        props.setType("success");
        open(props);
    }


    /**
     * @param content
     */
    public static void error(String content) {
        MessageProps props = new MessageProps(content);
        props.setType("error");
        open(props);
    }

    /**
     * @param content
     */
    public static void warning(String content) {
        MessageProps props = new MessageProps(content);
        props.setType("warning");
        open(props);
    }


    /**
     * @param content
     */
    public static void loading(String content) {
        MessageProps props = new MessageProps(content);
        props.setType(STATE_LOADING);
        open(props);
    }


    /**
     * @param notificationProps
     */
    public static void open(MessageProps notificationProps) {
        String json = JSONUtil.toJsonStr(notificationProps);
        UI.getCurrent().getElement().executeJs("window.vaadin.antd.message.open(" + json + ")");
    }
}