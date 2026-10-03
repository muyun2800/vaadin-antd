package com.muyun.vaadin.antd.demo.view.descriptions;

import com.muyun.vaadin.antd.descriptions.Descriptions;
import com.muyun.vaadin.antd.descriptions.props.DescriptionItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 整行的展示。
 *
 * @author muyun
 */
@Route("demo/descriptions3")
@SuppressWarnings("java:S1199")
public class DescriptionsView3 extends Div {

    public DescriptionsView3() {
        Descriptions descriptions = new Descriptions()
                .setTitle("User Info")
                .setBordered(true)
                .setItems(getDescriptionItems());
        //
        add(descriptions);
    }


    /**
     * @return
     */
    List<DescriptionItem> getDescriptionItems() {
        DescriptionItem item1 = new DescriptionItem("UserName", "Zhou Maomao");
        DescriptionItem item2 = new DescriptionItem("Live", "Hangzhou, Zhejiang")
                .setSpan("filled");
        DescriptionItem item3 = new DescriptionItem("Remark", "empty")
                .setSpan("filled");
        DescriptionItem item4 = new DescriptionItem("Address", "No. 18, Wantang Road, Xihu District, Hangzhou, Zhejiang, China")
                .setSpan("1");
        List<DescriptionItem> items = List.of(item1, item2, item3, item4);
        return items;
    }
}
