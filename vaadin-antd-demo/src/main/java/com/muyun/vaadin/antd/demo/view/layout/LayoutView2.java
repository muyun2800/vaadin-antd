package com.muyun.vaadin.antd.demo.view.layout;

import com.muyun.vaadin.antd.breadcrumb.Breadcrumb;
import com.muyun.vaadin.antd.breadcrumb.props.BreadcrumbItem;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.image.Image;
import com.muyun.vaadin.antd.layout.Layout;
import com.muyun.vaadin.antd.layout.LayoutContent;
import com.muyun.vaadin.antd.layout.LayoutHeader;
import com.muyun.vaadin.antd.layout.LayoutSider;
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
 * 顶部-侧边布局-通栏 同样拥有顶部导航及侧边栏，区别是两边未留边距，多用于应用型的网站。
 *
 * @author muyun
 */
@Route("demo/layout2")
@Slf4j
public class LayoutView2 extends Div {

    public LayoutView2() {
        Layout layout = new Layout()
                .setReactStyle(ReactStyle.of("height", "100%"));
        {
            LayoutHeader header = getLayoutHeader();
            //
            Layout layout1 = new Layout();
            {
                LayoutSider sider = getSider();
                //
                Layout layout11 = getContent();
                layout1.add(sider, layout11);
            }
            //
            layout.add(header, layout1);
        }
        add(layout);
        // 容器样式
        setHeightFull();
    }

    private Layout getContent() {
        Layout layout11 = new Layout();
        {
            // 面包
            Breadcrumb breadcrumb = createBreadcrumb();
            //
            LayoutContent content = new LayoutContent()
                    .setReactStyle(ReactStyle.of("background-color", "transparent")
                                             .set("padding", "24px")
                                             .set("margin", "0")
                                             .set("minHeight", "280px")
                                             .set("background", "colorBgContainer")
                                             .set("borderRadius", "borderRadiusLG"));
            content.add(ceateDiv("Content"));
            //
            layout11.add(breadcrumb, content);
        }
        return layout11;
    }

    private LayoutSider getSider() {
        LayoutSider sider = new LayoutSider()
                .setWidth("200px")
                .setReactStyle(ReactStyle.of("background-color", "#fff")
                                         .set("height", "100%")
                                         .set("border-right", "1px"));
        sider.add(createMenu());
        return sider;
    }

    private static LayoutHeader getLayoutHeader() {
        LayoutHeader header = new LayoutHeader()
                .setReactStyle(ReactStyle.of("display", "flex")
                                         .set("alignItems", "center")
                                         .setBackgroundColor("#e9f2ff"));
        Div row = new Div();
        {
            Image logoImgage = new Image("/icon/logo.svg", "")
                    .setReactStyle(ReactStyle.of("width", "32px"));

            Div titleDiv = new Div("XXX系统");
            row.add(logoImgage, titleDiv);
        }
        header.add(row);
        return header;
    }


    private Div ceateDiv(String text) {
        Div div = new Div();
        div.setText(text);
        div.getStyle().set("color", "white");
        return div;
    }

    /**
     * @return
     */
    private Menu createMenu() {
        Menu menu = new Menu()
                .setItems(getItems())
                .setReactStyle(ReactStyle.of("width", "200px"))
                .setDefaultSelectedKeys("1")
                .setDefaultOpenKeys("sub1")
                .setMode(MenuMode.INLINE)
                .addClickListener(e -> log.info("clickEvent:" + e));
        return menu;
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


    /**
     * @return
     */
    private Breadcrumb createBreadcrumb() {
        Breadcrumb breadcrumb = new Breadcrumb()
                .setItems(getBreadcrumbItems())
                .setReactStyle(ReactStyle.of("margin", "16px 0"));
        return breadcrumb;
    }

    List<BreadcrumbItem> getBreadcrumbItems() {
        BreadcrumbItem item1 = new BreadcrumbItem();
        item1.setTitle("Home");
        //
        BreadcrumbItem item2 = new BreadcrumbItem();
        item2.setTitle("Application Center");
        //
        BreadcrumbItem item3 = new BreadcrumbItem();
        item3.setTitle("Application List");
        //
        BreadcrumbItem item4 = new BreadcrumbItem();
        item4.setTitle("An Application");
        //
        List<BreadcrumbItem> items = List.of(item1, item2, item3, item4);
        return items;
    }


}
