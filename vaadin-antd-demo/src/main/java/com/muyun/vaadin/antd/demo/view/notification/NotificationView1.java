package com.muyun.vaadin.antd.demo.view.notification;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.notification.Notification;
import com.muyun.vaadin.antd.notification.props.NotificationProps;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/notification1")
public class NotificationView1 extends Div {

    NotificationProps notificationProps = new NotificationProps("Hello, Ant Design!")
            .setDescription("Hello, Ant Design!");

    public NotificationView1() {
        Button button1 = new Button("info")
                .addClickListener(e -> {
                    notificationProps.setType("info");
                    Notification.open(notificationProps);
                });
        //
        Button button2 = new Button("warning")
                .addClickListener(e -> {
                    notificationProps.setType("warning");
                    Notification.open(notificationProps);
                });
        //
        Button button3 = new Button("error")
                .addClickListener(e -> {
                    notificationProps.setType("error");
                    Notification.open(notificationProps);
                });
        //
        Button button4 = new Button("success")
                .addClickListener(e -> {
                    notificationProps.setType("success");
                    Notification.open(notificationProps);

                });
        //
        add(button1, button2, button3, button4);
    }
}
