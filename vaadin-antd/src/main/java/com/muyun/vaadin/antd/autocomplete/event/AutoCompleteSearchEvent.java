package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteSearch")
@Getter
@ToString
public class AutoCompleteSearchEvent extends ComponentEvent<AutoComplete> {

    private String value;

    public AutoCompleteSearchEvent(AutoComplete source, boolean fromClient,
                                   @EventData("event.detail.value") String value) {
        super(source, fromClient);
        this.value = value;
    }

}
