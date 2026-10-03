package com.muyun.vaadin.antd.dropdown.event;

import com.muyun.vaadin.antd.dropdown.Dropdown;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("dropdownButtonClick")
@Getter
@ToString
public class DropdownButtonClickEvent extends ComponentEvent<Dropdown> {

    public DropdownButtonClickEvent(Dropdown source, boolean fromClient) {
        super(source, fromClient);

    }

}
