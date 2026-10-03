package com.muyun.vaadin.antd.demo.view.menu;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.menu.Menu;
import com.muyun.vaadin.antd.menu.enums.MenuMode;
import com.muyun.vaadin.antd.menu.props.DividerMenuItem;
import com.muyun.vaadin.antd.menu.props.GroupMenuItem;
import com.muyun.vaadin.antd.menu.props.MenuItem;
import com.muyun.vaadin.antd.menu.props.SubMenuItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/menu1")
@Slf4j
public class MenuView1 extends Div {

    public MenuView1() {
        Menu menu = new Menu()
                .setItems(getItems())
                .setReactStyle(ReactStyle.of("width", "256px"))
                .setDefaultSelectedKeys("1")
                .setDefaultOpenKeys("sub1")
                .setMode(MenuMode.INLINE)
                .addClickListener(e -> {
                    log.info("clickEvent:" + e);
                });
        add(menu);
    }


    /**
     * @return
     */
    private List<MenuItem> getItems() {
        SubMenuItem subMenu1 = new SubMenuItem("sub1", "Navigation One", "MailOutlined");
        {
            GroupMenuItem group1 = new GroupMenuItem("g1", "Item 1");
            {
                MenuItem item1 = new MenuItem("1", "Option 1");
                MenuItem item2 = new MenuItem("2", "Option 2");
                group1.setChildren((List.of(item1, item2)));
            }
            GroupMenuItem group2 = new GroupMenuItem("g2", "Item 2");
            {
                MenuItem item3 = new MenuItem("3", "Option 3");
                MenuItem item4 = new MenuItem("4", "Option 4");
                group2.setChildren((List.of(item3, item4)));
            }
            //
            subMenu1.setChildren(List.of(group1, group2));
        }
        //
        SubMenuItem subMenu2 = new SubMenuItem("sub2", "Navigation Two", "AppstoreOutlined");
        {
            MenuItem item5 = new MenuItem("5", "Option 5");
            MenuItem item6 = new MenuItem("6", "Option 6");
            //
            SubMenuItem subMenu3 = new SubMenuItem("sub21", "Navigation Two_1", "SettingOutlined");
            {
                MenuItem item7 = new MenuItem("7", "Option 7");
                MenuItem item8 = new MenuItem("8", "Option 8");
                subMenu3.setChildren(List.of(item7, item8));
            }
            subMenu2.setChildren(List.of(item5, item6, subMenu3));
        }

        //
        DividerMenuItem menuDivider = new DividerMenuItem();
        //
        SubMenuItem subMenu4 = new SubMenuItem("sub3", "Navigation Three", "SettingOutlined");
        {
            MenuItem item9 = new MenuItem("9", "Option 9");
            MenuItem item10 = new MenuItem("10", "Option 10");
            MenuItem item11 = new MenuItem("11", "Option 11");
            MenuItem item12 = new MenuItem("12", "Option 12");
            subMenu4.setChildren(List.of(item9, item10, item11, item12));
        }
        //
        GroupMenuItem group3 = new GroupMenuItem("g3", "Item 3");
        {
            MenuItem item13 = new MenuItem("13", "Option 13");
            MenuItem item14 = new MenuItem("14", "Option 14");
            group3.setChildren(List.of(item13, item14));
        }
        List<MenuItem> items = List.of(subMenu1, subMenu2, menuDivider, subMenu4, group3);
        return items;
    }

}
