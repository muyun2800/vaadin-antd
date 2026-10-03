package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteInputKeyDown")
@Getter
@ToString
public class AutoCompleteInputKeyDownEvent extends ComponentEvent<AutoComplete> {


    public AutoCompleteInputKeyDownEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
