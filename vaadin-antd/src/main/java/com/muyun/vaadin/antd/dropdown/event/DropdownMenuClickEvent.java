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
@DomEvent("dropdownMenuClick")
@Getter
@ToString
public class DropdownMenuClickEvent extends ComponentEvent<Dropdown> {

    private String key;

    public DropdownMenuClickEvent(Dropdown source, boolean fromClient,
                                  @EventData("event.detail.key") String key) {
        super(source, fromClient);
        //
        this.key = key;
    }

}
