package com.muyun.vaadin.antd.demo.view.drawer;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.drawer.Drawer;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/drawer1")
@Slf4j
public class DrawerView1 extends Div {

    public DrawerView1() {
        Drawer drawer = new Drawer()
                .setTitle("Basic Drawer")
                .addCloseListener(e -> log.info("closeEvent = " + e))
                .add(new Div("1 ssssss"),
                        new Div("2 Some contents..."),
                        new Div("3 Some contents...")
                );
        //
        Button button1 = new Button("showDrawer", ButtonType.PRIMARY)
                .addClickListener(e -> drawer.setOpen(true));
        //
        add(button1, drawer);
    }
}
