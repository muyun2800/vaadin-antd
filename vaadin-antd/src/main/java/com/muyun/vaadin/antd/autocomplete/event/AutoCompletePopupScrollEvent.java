package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompletePopupScroll")
@Getter
@ToString
public class AutoCompletePopupScrollEvent extends ComponentEvent<AutoComplete> {


    public AutoCompletePopupScrollEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
