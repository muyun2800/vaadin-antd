package com.muyun.vaadin.antd.demo.view.floatbutton;

import com.muyun.vaadin.antd.button.FloatButton;
import com.muyun.vaadin.antd.message.Message;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/float-button1")
public class FloatButtonView1 extends Div {

    public FloatButtonView1() {
        FloatButton floatButton = new FloatButton()
                .addClickListener(event -> {
                    Message.info("Clicked");
                });
        //
        add(floatButton);
    }
}
