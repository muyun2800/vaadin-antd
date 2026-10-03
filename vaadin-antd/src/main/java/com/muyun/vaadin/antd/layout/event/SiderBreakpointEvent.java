package com.muyun.vaadin.antd.layout.event;

import com.muyun.vaadin.antd.layout.LayoutSider;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("siderBreakpoint")
@Getter
@ToString
public class SiderBreakpointEvent extends ComponentEvent<LayoutSider> {


    /**
     *
     */
    private Boolean broken;

    public SiderBreakpointEvent(LayoutSider source, boolean fromClient,
                                @EventData("event.detail.broken") Boolean broken) {
        super(source, fromClient);
        //
        this.broken = broken;
    }


}
