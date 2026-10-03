package com.muyun.vaadin.antd.rate.event;

import com.muyun.vaadin.antd.rate.Rate;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 * 获取焦点事件
 */
@DomEvent("rateFocus")
@Getter
@ToString
public class RateFocusEvent extends ComponentEvent<Rate> {

    public RateFocusEvent(Rate source, boolean fromClient) {
        super(source, fromClient);
    }

}
