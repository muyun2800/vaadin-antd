package com.muyun.vaadin.antd.demo.view.transfer;

import com.muyun.vaadin.antd.transfer.Transfer;
import com.muyun.vaadin.antd.transfer.props.TransferItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * @author muyun
 */
@Route("demo/transfer1")
@Slf4j
@SuppressWarnings("java:S1199")
public class TransferView1 extends Div {

    public TransferView1() {
        Transfer transfer = new Transfer()
                .setDataSource(getDataSource())
                .setTitles("Source", "Target")
                .setTargetKeys(getTargetKeys())
                .setRender(" (item) => item.title ")
                .addChangeListener(event -> log.info("changeEvent: " + event))
                .addSelectChangeListener(event -> log.info("selectChangeEvent: " + event))
                .addScrollListener(event -> log.info("scrollEvent: " + event));
        //
        add(transfer);

    }

    private static List<String> getTargetKeys() {
        List<String> targetKeys = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            String key = Integer.toString(i);
            if (i > 10) {
                targetKeys.add(key);
            }
        }
        return targetKeys;
    }

    private static List<TransferItem> getDataSource() {
        List<TransferItem> dataSource = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            String key = Integer.toString(i);
            String title = "content" + i;
            String description = "description of content" + i;
            TransferItem item = new TransferItem(key, title, description);
            dataSource.add(item);
        }
        return dataSource;
    }
}
