package com.muyun.vaadin.antd.tabs.event;

import com.muyun.vaadin.antd.tabs.Tabs;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tabsChange")
@Getter
@ToString
public class TabsChangeEvent extends ComponentEvent<Tabs> {

    private String activeKey;


    public TabsChangeEvent(Tabs source, boolean fromClient,
                           @EventData("event.detail.activeKey") String activeKey) {
        super(source, fromClient);
        this.activeKey = activeKey;
        //
    }


}
