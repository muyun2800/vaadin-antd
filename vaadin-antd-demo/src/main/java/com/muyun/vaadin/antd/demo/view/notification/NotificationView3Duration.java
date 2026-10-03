package com.muyun.vaadin.antd.demo.view.notification;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.event.MouseClickEvent;
import com.muyun.vaadin.antd.notification.Notification;
import com.muyun.vaadin.antd.notification.props.NotificationProps;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 自定义通知框自动关闭的延时，默认 4.5s，取消自动关闭只要将该值设为 0 即可。
 *
 * @author muyun
 */
@Route("demo/notification3")
public class NotificationView3Duration extends Div {

    public NotificationView3Duration() {
        Button button1 = new Button("Duration")
                .addClickListener(this::handleClickEvent);
        //
        add(button1);

    }

    private void handleClickEvent(MouseClickEvent event) {
        NotificationProps props = new NotificationProps("Hello, Ant Design!")
                .setDescription("Hello, Ant Design!")
                .setDuration(2.0);
        Notification.open(props);
    }
}
