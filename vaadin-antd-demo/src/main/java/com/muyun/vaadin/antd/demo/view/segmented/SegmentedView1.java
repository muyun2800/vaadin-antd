package com.muyun.vaadin.antd.demo.view.segmented;

import com.muyun.vaadin.antd.segmented.Segmented;
import com.muyun.vaadin.antd.segmented.event.SegmentedChangeEvent;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/segmented1")
@SuppressWarnings("java:S1199")
@Slf4j
public class SegmentedView1 extends Div {
    Segmented<String> segmented1;

    public SegmentedView1() {
        segmented1 = new Segmented<>(String.class)
                .setOptionValues("Daily", "Weekly", "Monthly", "Quarterly", "Yearly")
                .addChangeListener(this::handleChangeEvent);
        segmented1.setValue("Monthly");
        //
        Segmented<String> segmented2 = new Segmented<>(String.class)
                .setOptionValues("Daily", "Weekly", "Monthly", "Quarterly", "Yearly")
                .setBlock(true);
        //
        add(segmented1, segmented2);
    }

    private void handleChangeEvent(SegmentedChangeEvent event) {
        log.info("event:" + event);
        log.info("value:" + segmented1.getValue());
    }
}
