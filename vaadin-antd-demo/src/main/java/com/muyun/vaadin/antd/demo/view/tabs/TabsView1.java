package com.muyun.vaadin.antd.demo.view.tabs;

import com.muyun.vaadin.antd.tabs.Tabs;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.tabs.TabsUtils.getTabItems;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/tabs1")
@Slf4j
public class TabsView1 extends Div {


    public TabsView1() {
        Tabs tabs = new Tabs()
                .setItems(getTabItems())
                .setActiveKey("2")
                .addChangeListener(event -> log.info(event.getActiveKey()));
        //
        add(tabs);
    }


}
