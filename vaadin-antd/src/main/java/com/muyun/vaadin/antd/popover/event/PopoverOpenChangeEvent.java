package com.muyun.vaadin.antd.popover.event;

import com.muyun.vaadin.antd.popover.Popover;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("popoverOpenChange")
@Getter
@ToString
public class PopoverOpenChangeEvent extends ComponentEvent<Popover> {


    Boolean open;

    public PopoverOpenChangeEvent(Popover source, boolean fromClient,
                                  @EventData("event.detail.open") Boolean open
    ) {
        super(source, fromClient);
        this.open = open;
    }


}
