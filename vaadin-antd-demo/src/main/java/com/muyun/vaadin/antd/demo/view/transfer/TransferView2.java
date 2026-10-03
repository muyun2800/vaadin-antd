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
@Route("demo/transfer2")
@SuppressWarnings("java:S1199")
@Slf4j
public class TransferView2 extends Div {

    public TransferView2() {
        Transfer transfer = new Transfer();
        transfer.setDataSource(getDataSource())
                .setTitles("Source", "Target")
                .setTargetKeys(getTargetKeys())
                .setRender(" (item) => item.title ")
                .setShowSearch(true)
                .addSearchListener(event -> {
                    log.info("SearchEvent = " + event);
                });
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
