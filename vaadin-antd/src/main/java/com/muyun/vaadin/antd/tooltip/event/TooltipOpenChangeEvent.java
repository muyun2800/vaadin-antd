package com.muyun.vaadin.antd.tooltip.event;

import com.muyun.vaadin.antd.tooltip.Tooltip;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tooltipOpenChange")
@Getter
@ToString
public class TooltipOpenChangeEvent extends ComponentEvent<Tooltip> {

    Boolean open;

    public TooltipOpenChangeEvent(Tooltip source, boolean fromClient,
                                  @EventData("event.detail.open") Boolean open
    ) {
        super(source, fromClient);
        this.open = open;
    }


}
