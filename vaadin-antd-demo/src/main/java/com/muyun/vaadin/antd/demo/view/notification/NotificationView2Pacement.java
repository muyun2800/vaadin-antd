package com.muyun.vaadin.antd.demo.view.notification;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.event.MouseClickEvent;
import com.muyun.vaadin.antd.notification.Notification;
import com.muyun.vaadin.antd.notification.props.NotificationProps;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 使用 placement 可以配置通知从上面、下面、左上角、右上角、左下角、右下角弹出。
 *
 * @author muyun
 */
@Route("demo/notification2")
public class NotificationView2Pacement extends Div {

    NotificationProps props = new NotificationProps("Hello, Ant Design!")
            .setDescription("Hello, Ant Design!");

    public NotificationView2Pacement() {
        Button button1 = new Button("top")
                .addClickListener(this::handleClickEvent1);
        //
        Button button2 = new Button("topLeft")
                .addClickListener(this::handleClickEvent2);
        //
        Button button3 = new Button("topRight")
                .addClickListener(this::handleClickEvent3);
        //
        Button button4 = new Button("bottom")
                .addClickListener(this::handleClickEvent4);
        //
        Button button5 = new Button("bottomLeft")
                .addClickListener(this::handleClickEvent5);
        //
        Button button6 = new Button("bottomRight")
                .addClickListener(this::handleClickEvent6);
        //
        add(button1, button2, button3, button4, button5, button6);
    }

    void handleClickEvent1(MouseClickEvent event) {
        props.setPlacement("top");
        Notification.open(props);
    }

    void handleClickEvent2(MouseClickEvent event) {
        props.setPlacement("topLeft");
        Notification.open(props);
    }

    void handleClickEvent3(MouseClickEvent event) {
        props.setPlacement("topRight");
        Notification.open(props);
    }

    void handleClickEvent4(MouseClickEvent event) {
        props.setPlacement("bottom");
        Notification.open(props);
    }

    void handleClickEvent5(MouseClickEvent event) {
        props.setPlacement("bottomLeft");
        Notification.open(props);
    }

    void handleClickEvent6(MouseClickEvent event) {
        props.setPlacement("bottomRight");
        Notification.open(props);
    }


}
