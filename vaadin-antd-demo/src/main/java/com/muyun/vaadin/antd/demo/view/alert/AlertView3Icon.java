package com.muyun.vaadin.antd.demo.view.alert;

import com.muyun.vaadin.antd.alert.Alert;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/alert3")
public class AlertView3Icon extends Div {

    public AlertView3Icon() {
        Alert alert1 = new Alert()
                .setMessage("Success Tips")
                .setType("success")
                .setShowIcon(true);
        //
        Alert alert2 = new Alert()
                .setMessage("Informational Notes")
                .setType("info")
                .setShowIcon(true);
        //
        Alert alert3 = new Alert()
                .setMessage("Warning")
                .setType("warning")
                .setShowIcon(true)
                .setClosable(true);
        //
        Alert alert4 = new Alert()
                .setMessage("Error")
                .setType("error")
                .setShowIcon(true);
        //
        add(alert1, alert2, alert3, alert4);
    }
}
