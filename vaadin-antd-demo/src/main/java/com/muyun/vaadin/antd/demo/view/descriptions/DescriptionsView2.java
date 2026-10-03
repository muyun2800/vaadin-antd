package com.muyun.vaadin.antd.demo.view.descriptions;

import com.muyun.vaadin.antd.descriptions.Descriptions;
import com.muyun.vaadin.antd.descriptions.props.DescriptionItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * 垂直带边框和背景颜色的列表。
 *
 * @author muyun
 */
@Route("demo/descriptions2")
@SuppressWarnings("java:S1199")
public class DescriptionsView2 extends Div {

    public DescriptionsView2() {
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
        List<DescriptionItem> items = List.of(
                new DescriptionItem("Product", "Cloud Database", "1"),
                new DescriptionItem("Billing Mode", "Prepaid", "2"),
                new DescriptionItem("Automatic Renewal", "YES", "3"),
                new DescriptionItem("Order time", "2018-04-24 18:00:00", "4"),
                new DescriptionItem("Usage Time", "2019-04-24 18:00:00", "5"),
                new DescriptionItem("Status", "Running", "6"),
                new DescriptionItem("Negotiated Amount", "$80.00", "7"),
                new DescriptionItem("Discount", "$20.00", "8"),
                new DescriptionItem("Official Receipts", "0.00", "9"),
                new DescriptionItem("Config Info", """
                                Data disk type: MongoDB
                                <br />
                                Database version: 3.4
                                <br />
                                Package: dds.mongo.mid
                                <br />
                                Storage space: 10 GB
                                <br />
                                Replication factor: 3
                                <br />
                                Region: East China 1
                                <br />
                        """, "10"));
        return items;
    }
}
