package com.muyun.vaadin.antd.demo.view.menu;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.ThemeType;
import com.muyun.vaadin.antd.menu.Menu;
import com.muyun.vaadin.antd.menu.enums.MenuMode;
import com.muyun.vaadin.antd.menu.props.GroupMenuItem;
import com.muyun.vaadin.antd.menu.props.MenuItem;
import com.muyun.vaadin.antd.menu.props.SubMenuItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 内嵌菜单可以被缩起/展开。 setInlineCollapsed( true | false )
 *
 * @author muyun
 */
@Route("demo/menu2")
public class MenuView2Collapsed extends Div {
    Menu menu;

    public MenuView2Collapsed() {
        Button btn = new Button("缩起")
                .setReactStyle(ReactStyle.of("margin-bottom", "16px"))
                .addClickListener(e -> {
                    menu.setInlineCollapsed(true);
                });
        //
        menu = new Menu()
                .setItems(getItems())
                .setDefaultSelectedKeys("1")
                .setDefaultOpenKeys("sub1")
                .setMode(MenuMode.INLINE)
                .setTheme(ThemeType.DARK);
        //
        add(btn, menu);
        // 容器样式
        getStyle().set("width", "256px");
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
        SubMenuItem subMenu4 = new SubMenuItem("sub3", "Navigation Three", "SettingOutlined");
        {
            MenuItem item9 = new MenuItem("9", "Option 9");
            MenuItem item10 = new MenuItem("10", "Option 10");
            MenuItem item11 = new MenuItem("11", "Option 11");
            MenuItem item12 = new MenuItem("12", "Option 12");
            subMenu4.setChildren(List.of(item9, item10, item11, item12));
        }
        //
        List<MenuItem> items = List.of(subMenu1, subMenu2, subMenu4);
        return items;
    }

}
