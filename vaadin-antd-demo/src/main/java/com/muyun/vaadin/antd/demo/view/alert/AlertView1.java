package com.muyun.vaadin.antd.demo.view.alert;

import com.muyun.vaadin.antd.alert.Alert;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/alert1")
@SuppressWarnings("java:S1199")
public class AlertView1 extends Div {

    public AlertView1() {
        Alert alert = new Alert()
                .setMessage("Success Text")
                .setType("success");
        //
        add(alert);
    }
}
