package com.muyun.vaadin.antd.demo.view.rate;

import com.muyun.vaadin.antd.rate.Rate;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 最简单的用法。
 *
 * @author muyun
 */
@Route("demo/rate1")
@Slf4j
public class RateView1 extends Div {

    public RateView1() {
        Rate rate1 = new Rate()
                .setDefaultValue(2)
                .addChangeListener(event -> log.info("Rate change: {}", event.getValue()));
        //
        add(rate1);
    }
}
