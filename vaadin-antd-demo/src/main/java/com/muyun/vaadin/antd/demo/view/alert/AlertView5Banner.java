package com.muyun.vaadin.antd.demo.view.alert;

import com.muyun.vaadin.antd.alert.Alert;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 页面顶部通告形式，默认有图标且 type 为 'warning'。
 *
 * @author muyun
 */
@Route("demo/alert5")
public class AlertView5Banner extends Div {

    public AlertView5Banner() {
        Alert alert1 = new Alert()
                .setMessage("Success Text")
                .setBanner(true);
        //
        Alert alert2 = new Alert()
                .setMessage("Very long warning text warning text text text text text text text")
                .setBanner(true)
                .setClosable(true);
        //
        add(alert1, alert2);
    }
}
