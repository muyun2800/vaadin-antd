package com.muyun.vaadin.antd.demo.view.tabs;

import com.muyun.vaadin.antd.tabs.props.TabItem;
import com.vaadin.flow.component.html.Div;

import java.util.List;

/**
 * TabsUtils
 *
 * @author muyun
 **/
public class TabsUtils {
    TabsUtils() {
        // nop
    }


    /**
     * @return
     */
    public static List<TabItem> getTabItems() {
        TabItem tabItem = new TabItem("1", "Tab 1");
        tabItem.setChildren(new Div("Content of Tab Pane 1"));
        //
        TabItem tabItem2 = new TabItem("2", "Tab 2");
        tabItem2.setChildren(new Div("Content of Tab Pane 2"));
        //
        TabItem tabItem3 = new TabItem("3", "Tab 3");
        tabItem3.setChildren(new Div("Content of Tab Pane 3"));
        //
        return List.of(tabItem, tabItem2, tabItem3);

    }
}