package com.muyun.vaadin.antd.rate.event;

import com.muyun.vaadin.antd.rate.Rate;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 * 失去焦点事件
 */
@DomEvent("rateBlur")
@Getter
@ToString
public class RateBlurEvent extends ComponentEvent<Rate> {

    public RateBlurEvent(Rate source, boolean fromClient) {
        super(source, fromClient);
    }

}
