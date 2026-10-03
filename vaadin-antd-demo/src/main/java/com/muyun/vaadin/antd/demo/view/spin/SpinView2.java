package com.muyun.vaadin.antd.demo.view.spin;

import com.muyun.vaadin.antd.alert.Alert;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.spin.Spin;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/spin2")
public class SpinView2 extends Flex {

    public SpinView2() {
        Spin spin = new Spin()
                .setSpinning(true)
                .add(getAlert());
        //
        add(spin);
        // Flex容器
        setGap("middle");
        setVertical(true);

    }

    private static Alert getAlert() {
        Alert alert = new Alert()
                .setType("info")
                .setMessage("Alert message title")
                .setDescription("Further details about the context of this alert.");
        return alert;
    }
}
