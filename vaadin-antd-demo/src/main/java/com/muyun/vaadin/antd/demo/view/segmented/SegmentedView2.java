package com.muyun.vaadin.antd.demo.view.segmented;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.segmented.Segmented;
import com.muyun.vaadin.antd.segmented.event.SegmentedChangeEvent;
import com.muyun.vaadin.antd.segmented.props.SegmentedOption;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/segmented2")
@SuppressWarnings("java:S1199")
@Slf4j
public class SegmentedView2 extends Div {
    Segmented<String> segmented1;


    public SegmentedView2() {

        List<SegmentedOption<String>> options1 = List.of(
                SegmentedOption.of("open", "未解决"),
                SegmentedOption.of("processing", "处理中"),
                SegmentedOption.of("closed", "已解决"));

        segmented1 = new Segmented<>(String.class)
                .setOptions(options1)
                .addChangeListener(this::handleChangeEvent);


        Button button = new Button("获取值")
                .addClickListener(e -> {
                    log.info("value:" + segmented1.getValue());
                });

        //
        add(segmented1, new Divider(), button);
    }

    private void handleChangeEvent(SegmentedChangeEvent event) {
        log.info("event:" + event);
    }
}
