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
@DomEvent("siderCollapse")
@Getter
@ToString
public class SiderCollapseEvent extends ComponentEvent<LayoutSider> {


    /**
     *
     */
    private Boolean collapsed;

    private String type;

    public SiderCollapseEvent(LayoutSider source, boolean fromClient,
                              @EventData("event.detail.collapsed") Boolean collapsed,
                              @EventData("event.detail.type") String type
    ) {
        super(source, fromClient);
        //
        this.collapsed = collapsed;
        this.type = type;
    }


}
