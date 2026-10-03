package com.muyun.vaadin.antd.demo.view.checkbox;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.checkbox.Checkbox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/checkbox1")
@Slf4j
public class CheckboxView1 extends Div {

    public CheckboxView1() {
        Checkbox checkbox = new Checkbox()
                .setText("Checkbox")
                .addChangeListener(event -> {
                    log.info("event.getChecked() = " + event.getChecked());
                });
        //
        Button button1 = new Button("获取值")
                .addClickListener(e -> log.info("checkbox.getChecked() = " + checkbox.getChecked()));
        //
        add(checkbox, button1);


    }
}
