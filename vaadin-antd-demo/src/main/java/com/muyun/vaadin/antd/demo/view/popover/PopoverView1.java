package com.muyun.vaadin.antd.demo.view.popover;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.popover.Popover;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/popover1")
@Slf4j
@SuppressWarnings("java:S1199")
public class PopoverView1 extends Div {

    public PopoverView1() {
        Popover popover = new Popover()
                .setTitle("title")
                .setContent(new Div("hello!"))
                .addOpenChangeListener(event -> log.info("OpenChange = " + event))
                .add(new Button("打开"));

        //
        // Button button1 = new Button("打开")
        //   .addClickListener(e -> popover.setOpen(true));
        //
        add(popover);
        // 容器样式
        getStyle().setMarginTop("100px").setMarginLeft("100px");
    }
}
