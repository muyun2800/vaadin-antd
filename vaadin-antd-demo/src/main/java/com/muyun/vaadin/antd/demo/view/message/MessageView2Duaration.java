package com.muyun.vaadin.antd.demo.view.message;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.message.Message;
import com.muyun.vaadin.antd.message.props.MessageProps;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 自定义时长 10s，默认时长为 3s。
 *
 * @author muyun
 */
@Route("demo/message2")
public class MessageView2Duaration extends Div {

    public MessageView2Duaration() {
        Button button1 = new Button("info")
                .addClickListener(e -> {
                    MessageProps props = new MessageProps("This is a prompt message for success, and it will disappear in 10 seconds")
                            .setType("info")
                            .setDuration(2);
                    Message.open(props);
                });
        //
        add(button1);
    }
}
