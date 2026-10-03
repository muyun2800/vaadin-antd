package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteOpenChange")
@Getter
@ToString
public class AutoCompleteOpenChangeEvent extends ComponentEvent<AutoComplete> {


    public AutoCompleteOpenChangeEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
