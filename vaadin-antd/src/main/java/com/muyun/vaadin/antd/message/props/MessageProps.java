package com.muyun.vaadin.antd.message.props;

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
public class MessageProps {


    String content;


    /**
     * 消息通知持续显示的时间
     */
    Number duration;


    /**
     * 息通知的类型，可以是 'info'、'success'、'error'、'warning' 或 'loading'
     */
    String type;


    public MessageProps() {
    }

    public MessageProps(String content) {
        this.content = content;
    }


}