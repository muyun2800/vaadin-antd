package com.muyun.vaadin.antd.demo.view.switche;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.switche.Switch;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/switch1")
@Slf4j
public class SwitchView1 extends Div {

    public SwitchView1() {
        Switch switch1 = new Switch(true)
                .addClickListener(event -> log.info("switch click event: :" + event))
                .addChangeListener(event -> log.info("switch change event:" + event));
        //
        Button button1 = new Button("获取值")
                .addClickListener(event -> log.info("switch1.getValue():" + switch1.getValue()));
        //
        add(switch1, button1);
    }
}
