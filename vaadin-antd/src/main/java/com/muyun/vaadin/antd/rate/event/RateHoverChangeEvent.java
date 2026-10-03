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
@DomEvent("rateHoverChange")
@Getter
@ToString
public class RateHoverChangeEvent extends ComponentEvent<Rate> {

    private Double value;

    public RateHoverChangeEvent(Rate source, boolean fromClient, @EventData("event.detail.value") Double value) {
        super(source, fromClient);
        this.value = value;

    }

    public Double getValue() {
        return value;
    }

}
