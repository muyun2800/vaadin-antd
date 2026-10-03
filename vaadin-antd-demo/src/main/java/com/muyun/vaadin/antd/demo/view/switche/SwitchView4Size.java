package com.muyun.vaadin.antd.demo.view.switche;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.switche.Switch;
import com.vaadin.flow.router.Route;

/**
 * size
 *
 * @author muyun
 */
@Route("demo/switch4")
public class SwitchView4Size extends Space {

    public SwitchView4Size() {
        Switch switch1 = new Switch();
        //
        Switch switch2 = new Switch()
                .setSize("small");
        //
        add(switch1, switch2);
        // Space容器
        setDirection(Direction.VERTICAL);
    }
}
