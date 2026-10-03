package com.muyun.vaadin.antd.dropdown.event;

import com.muyun.vaadin.antd.dropdown.Dropdown;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("dropdownOpenChange")
@Getter
@ToString
public class DropdownOpenChangeEvent extends ComponentEvent<Dropdown> {


    Boolean open;

    public DropdownOpenChangeEvent(Dropdown source, boolean fromClient,
                                   @EventData("event.detail.open") Boolean open
    ) {
        super(source, fromClient);
        this.open = open;
    }

}
