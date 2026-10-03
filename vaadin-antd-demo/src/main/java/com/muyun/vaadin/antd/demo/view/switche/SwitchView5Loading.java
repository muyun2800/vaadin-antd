package com.muyun.vaadin.antd.demo.view.switche;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.switche.Switch;
import com.vaadin.flow.router.Route;

/**
 * 标识开关操作仍在执行中。
 *
 * @author muyun
 */
@Route("demo/switch5")
public class SwitchView5Loading extends Space {


    public SwitchView5Loading() {
        Switch switch1 = new Switch();
        //
        Switch switch2 = new Switch()
                .setSize("small")
                .setLoading(true);
        //
        add(switch1, switch2);
        // Space容器
        setDirection(Direction.VERTICAL);

    }
}
