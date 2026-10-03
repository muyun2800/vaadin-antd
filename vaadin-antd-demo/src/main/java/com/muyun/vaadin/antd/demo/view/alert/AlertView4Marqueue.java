package com.muyun.vaadin.antd.demo.view.alert;

import com.muyun.vaadin.antd.alert.Alert;
import com.muyun.vaadin.antd.alert.Marquee;
import com.muyun.vaadin.antd.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 配合 marquee 实现消息轮播通知栏。
 *
 * @author muyun
 */
@Route("demo/alert4")
public class AlertView4Marqueue extends Div {

    public AlertView4Marqueue() {
        // 跑马灯组件
        Marquee marquee = new Marquee()
                .setContent("轮播通知！！！")
                .setPauseOnHover(true)
                .setGradient(false);
        //
        Alert alert1 = new Alert()
                .setBanner(true)
                .setMessage(marquee);
        //
        Button button1 = new Button("marqueue使用 html片断")
                .addClickListener(e -> marquee.setContent("轮播通知1", "轮播通知2"));
        //
        Button button2 = new Button("marqueue使用 html片断")
                .addClickListener(e -> marquee.setContentHtml("""
                        <p style='color:red;'>red content</p>
                        <p style='color:blue;'>blue content</p>
                        """));
        //
        add(alert1, button1, button2);
    }
}
