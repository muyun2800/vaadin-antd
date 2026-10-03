package com.muyun.vaadin.antd.cascader.event;

import com.muyun.vaadin.antd.cascader.BaseCascader;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("cascaderSearch")
@Getter
@ToString
public class CascaderSearchEvent extends ComponentEvent<BaseCascader> {


    private String value;

    public CascaderSearchEvent(BaseCascader source, boolean fromClient,
                               @EventData("event.detail.value") String value) {
        super(source, fromClient);
        //
        this.value = value;
    }

}
