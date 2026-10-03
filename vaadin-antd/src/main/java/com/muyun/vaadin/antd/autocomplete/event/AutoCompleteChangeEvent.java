package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteChange")
@Getter
@ToString
public class AutoCompleteChangeEvent extends ComponentEvent<AutoComplete> {


    public AutoCompleteChangeEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
