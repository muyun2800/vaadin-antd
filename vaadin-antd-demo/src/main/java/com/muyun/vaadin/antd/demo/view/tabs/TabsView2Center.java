package com.muyun.vaadin.antd.demo.view.tabs;

import com.muyun.vaadin.antd.tabs.Tabs;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.tabs.TabsUtils.getTabItems;

/**
 * 标签居中展示。
 *
 * @author muyun
 */
@Route("demo/tabs2")
@Slf4j
public class TabsView2Center extends Div {

    public TabsView2Center() {
        Tabs tabs = new Tabs()
                .setItems(getTabItems())
                .setActiveKey("2")
                .setCentered(true)
                .addChangeListener(event -> log.info(event.getActiveKey()));

        add(tabs);
    }


}
