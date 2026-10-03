package com.muyun.vaadin.antd.rate.event;

import com.muyun.vaadin.antd.rate.Rate;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("rateChange")
@Getter
@ToString
public class RateChangeEvent extends ComponentEvent<Rate> {

    private Double value;

    public RateChangeEvent(Rate source, boolean fromClient, @EventData("event.detail.value") Double value) {
        super(source, fromClient);
        this.value = value;

    }

    public Double getValue() {
        return value;
    }

}
