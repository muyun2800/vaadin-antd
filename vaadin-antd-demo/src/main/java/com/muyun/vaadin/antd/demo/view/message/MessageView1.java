package com.muyun.vaadin.antd.demo.view.message;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.message.Message;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/message1")
public class MessageView1 extends Div {

    public MessageView1() {
        Button button1 = new Button("info")
                .addClickListener(e -> Message.info("Hello, Ant Design 1"));
        //
        Button button2 = new Button("warning")
                .addClickListener(e -> Message.warning("Hello, Ant Design 2"));
        //
        Button button3 = new Button("error")
                .addClickListener(e -> Message.error("Hello, Ant Design 3"));
        //
        Button button4 = new Button("success")
                .addClickListener(e -> Message.success("Hello, Ant Design 4"));
        //
        Button button5 = new Button("loading")
                .addClickListener(e -> Message.loading("Hello, Ant Design 5"));
        //
        add(button1, button2, button3, button4, button5);

    }
}
