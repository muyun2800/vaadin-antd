package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteFocus")
@Getter
@ToString
public class AutoCompleteFocusEvent extends ComponentEvent<AutoComplete> {


    public AutoCompleteFocusEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
