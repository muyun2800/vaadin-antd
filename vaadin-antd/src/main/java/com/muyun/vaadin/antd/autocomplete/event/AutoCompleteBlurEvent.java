package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteBlur")
@Getter
@ToString
public class AutoCompleteBlurEvent extends ComponentEvent<AutoComplete> {


    public AutoCompleteBlurEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
