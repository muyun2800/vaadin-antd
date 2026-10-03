package com.muyun.vaadin.antd.demo.view.breadcrumb;

import com.muyun.vaadin.antd.breadcrumb.Breadcrumb;
import com.muyun.vaadin.antd.breadcrumb.props.BreadcrumbItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/breadcrumb1")
public class BreadcrumbView1 extends Div {
    public BreadcrumbView1() {
        Breadcrumb breadcrumb = new Breadcrumb()
                .setItems(getBreadcrumbItems());
        //
        add(breadcrumb);
    }

    /**
     * @return
     */
    List<BreadcrumbItem> getBreadcrumbItems() {
        BreadcrumbItem item1 = new BreadcrumbItem()
                .setTitle("Home");
        //
        BreadcrumbItem item2 = new BreadcrumbItem()
                .setTitle("Application Center");
        //
        BreadcrumbItem item3 = new BreadcrumbItem()
                .setTitle("Application List");
        //
        BreadcrumbItem item4 = new BreadcrumbItem()
                .setTitle("An Application");
        //
        return List.of(item1, item2, item3, item4);
    }
}
