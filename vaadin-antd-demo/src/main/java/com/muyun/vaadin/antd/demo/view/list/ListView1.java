package com.muyun.vaadin.antd.demo.view.list;

import com.muyun.vaadin.antd.list.ListComponent;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/list1")
@SuppressWarnings("java:S1199")
public class ListView1 extends Div {

    public ListView1() {
        ListComponent listComponent = new ListComponent()
                .setBordered(true)
                .setDataSource(getDataSource())
                .setHeader(new Div("Header"))
                .setFooter(new Div("Footer"))
                .setRenderItem("""
                        (item) => (
                                <List.Item>
                                  <Typography.Text mark>[ITEM]</Typography.Text> {item}
                                </List.Item>
                              )
                        """);
        //
        add(listComponent);
    }

    private static List<String> getDataSource() {
        return List.of("Racing car sprays burning fuel into crowd.",
                "Japanese princess to wed commoner.",
                "Australian walks 100km after outback crash.",
                "Man charged over missing wedding girl.",
                "'Los Angeles battles huge wildfires.");
    }
}
