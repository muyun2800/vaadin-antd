package com.muyun.vaadin.antd.demo.view.input;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.input.Input;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/input1")
@Slf4j
public class InputView1 extends Div {

    public InputView1() {
        Input input = new Input()
                .setPlaceholder("Basic usage")
                .setAddonAfter(new Icon("SearchOutlined"))
                .addChangeListener(event -> {
                    log.info("change event:{}", event.getValue());
                })
                .addPressEnterListener(event -> {
                    log.info("press enter event...");
                })
                .addClearListener(event -> {
                    log.info("clear event...");
                });

        //
        Button button1 = new Button("remove AddonAfter")
                .addClickListener(e -> input.setAddonAfter(false));
        //
        Button button2 = new Button("set icon 1")
                .addClickListener(e -> input.setAddonAfter(new Icon("HomeOutlined")));
        //
        Button button3 = new Button("set icon 2")
                .addClickListener(e -> input.setAddonAfter(new Icon("LoadingOutlined")));
        //
        Button button4 = new Button("set text")
                .addClickListener(e -> input.setAddonAfter(".com"));
        //
        Button button5 = new Button("set small")
                .addClickListener(e -> input.setSize(SizeType.SMALL));
        //
        Button button6 = new Button("set large")
                .addClickListener(e -> input.setSize(SizeType.LARGE));
        //
        Button button7 = new Button("set readOnly(true)")
                .addClickListener(e -> input.setReadOnly(true));
        //
        Button button8 = new Button("set readOnly(false)")
                .addClickListener(e -> input.setReadOnly(false));


        add(input, button1, button2, button3, button4, button5, button6, button7, button8);
        // 容器样式
        getStyle().setWidth("400px");

    }
}
