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
@Route("demo/notification4")
public class NotificationView4Progress extends Div {

    public NotificationView4Progress() {
        Button button1 = new Button("showProgress")
                .addClickListener(this::handleClickEvent1);
        //
        add(button1);
    }

    void handleClickEvent1(MouseClickEvent event) {
        NotificationProps props = new NotificationProps("Hello, Ant Design!")
                .setDescription("Hello, Ant Design!")
                .setShowProgress(true)
                .setPauseOnHover(true);
        Notification.open(props);
    }
}
