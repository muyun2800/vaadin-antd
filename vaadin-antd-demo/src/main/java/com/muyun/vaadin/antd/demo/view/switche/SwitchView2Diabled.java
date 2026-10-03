package com.muyun.vaadin.antd.demo.view.switche;

import com.muyun.vaadin.antd.switche.Switch;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * disabled
 *
 * @author muyun
 */
@Route("demo/switch2")
public class SwitchView2Diabled extends Div {

    public SwitchView2Diabled() {
        Switch switch1 = new Switch()
                .setDisabled(true);
        //
        add(switch1);
    }
}
