package com.muyun.vaadin.antd.demo.view.descriptions;

import com.muyun.vaadin.antd.descriptions.Descriptions;
import com.muyun.vaadin.antd.descriptions.props.DescriptionItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/descriptions1")
@SuppressWarnings("java:S1199")
public class DescriptionsView1 extends Div {

    public DescriptionsView1() {
        Descriptions descriptions = new Descriptions()
                .setTitle("User Info")
                .setItems(getDescriptionItems());
        //
        add(descriptions);
    }


    /**
     * @return
     */
    List<DescriptionItem> getDescriptionItems() {
        List<DescriptionItem> items = List.of(
                new DescriptionItem("UserName", "Zhou Maomao"),
                new DescriptionItem("Telephone", "1810000000"),
                new DescriptionItem("Live", "Hangzhou, Zhejiang"),
                new DescriptionItem("Remark", "empty"),
                new DescriptionItem("Address", "No. 18, Wantang Road, Xihu District, Hangzhou, Zhejiang, China")
        );
        return items;
    }
}
