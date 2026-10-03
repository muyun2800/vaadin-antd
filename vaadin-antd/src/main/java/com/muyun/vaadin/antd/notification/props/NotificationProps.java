package com.muyun.vaadin.antd.notification.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * MessageParm
 *
 * @author muyun
 **/
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Accessors(chain = true)
public class NotificationProps {

    /**
     * 息通知的类型，可以是 'info'、'success'、'error'、'warning' 或 'loading'
     */
    String type;

    /**
     * 通知提醒标题，必选
     */
    String message;

    String description;

    /**
     * 消息通知持续显示的时间。 单位是秒，默认4.5
     */
    Double duration;

    /**
     * 位置， 可选值有：top, topLeft, topRight, bottom, bottomLeft, bottomRight
     */
    String placement;


    /**
     * 是否显示进度条
     */
    Boolean showProgress;

    /**
     *
     */
    Boolean pauseOnHover;


    public NotificationProps() {
    }

    public NotificationProps(String message) {
        this.message = message;
    }
}