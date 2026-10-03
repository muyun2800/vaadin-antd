package com.muyun.vaadin.antd.tabs.event;

import com.muyun.vaadin.antd.tabs.Tabs;
import com.muyun.vaadin.antd.tabs.enums.TabAction;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tabsEdit")
@Getter
@ToString
public class TabsEditEvent extends ComponentEvent<Tabs> {

    /**
     * 只有当action为remove时， targetKey才有值
     */
    private String targetKey;


    /**
     *
     */
    private TabAction action;


    public TabsEditEvent(Tabs source, boolean fromClient,
                         @EventData("event.detail.targetKey") String targetKey,
                         @EventData("event.detail.action") String actionStr) {
        super(source, fromClient);
        this.targetKey = targetKey;
        this.action = TabAction.fromValue(actionStr);
    }

}
