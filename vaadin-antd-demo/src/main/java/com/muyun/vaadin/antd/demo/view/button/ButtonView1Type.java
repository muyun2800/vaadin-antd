package com.muyun.vaadin.antd.demo.view.button;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.notification.Notification;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 通过 type 语法糖，使用预设的按钮样式：主按钮、次按钮、虚线按钮、文本按钮和链接按钮。推荐主按钮在同一个操作区域最多出现一次。
 *
 * @author muyun
 */
@Route("demo/button1")
@Slf4j
public class ButtonView1Type extends Div {

    public ButtonView1Type() {
        Button btn1 = new Button("Primary Button")
                .setType(ButtonType.PRIMARY)
                .addClickListener(event -> {
                    Notification.info("button clicked");
                });
        //
        Button btn2 = new Button("Default Button");
        //
        Button btn3 = new Button("Dashed Button")
                .setType(ButtonType.PRIMARY);
        //
        Button btn4 = new Button("Text Button")
                .setType(ButtonType.TEXT);
        //
        Button btn5 = new Button("Link Button")
                .setType(ButtonType.LINK);
        //
        add(btn1, btn2, btn3, btn4, btn5);

    }
}
