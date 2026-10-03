package com.muyun.vaadin.antd.demo.view.alert;

import com.muyun.vaadin.antd.alert.Alert;
import com.muyun.vaadin.antd.divider.Divider;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/alert2")
@Slf4j
public class AlertView2Close extends Div {


    public AlertView2Close() {
        Alert alert1 = new Alert()
                .setMessage("Warning Text Warning Text Warning TextW arning Text Warning Text Warning TextWarning Text")
                .setType("warning")
                .setClosable(true)
                .addCloseListener(event -> {
                    log.info("CloseEvent = " + event);
                });
        //
        Divider divider1 = new Divider();
        //
        Alert alert2 = new Alert()
                .setMessage("Error Text")
                .setDescription("Error Description Error Description Error Description Error Description Error Description Error Description")
                .setType("error")
                .setClosable(true)
                .addCloseListener(event -> {
                    log.info("CloseEvent = " + event);
                });
        //
        add(alert1, divider1, alert2);
    }
}
