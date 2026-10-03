package com.muyun.vaadin.antd.demo.view.calendar;

import com.muyun.vaadin.antd.calendar.Calendar;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/calendar1")
@SuppressWarnings("java:S1199")
@Slf4j
public class CalendarView1 extends Div {

    public CalendarView1() {
        Calendar calendar = new Calendar()
                .addPanelChangeListener(event -> {
                    log.info("PanelChangeEvent:" + event);
                })
                .addSelectListener(event -> {
                    log.info("SelectEvent:" + event);
                });
        //
        add(calendar);
    }
}
