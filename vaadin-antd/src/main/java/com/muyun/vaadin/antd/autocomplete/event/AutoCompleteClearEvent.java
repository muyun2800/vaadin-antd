package com.muyun.vaadin.antd.autocomplete.event;

import com.muyun.vaadin.antd.autocomplete.AutoComplete;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("autoCompleteClear")
@Getter
@ToString
public class AutoCompleteClearEvent extends ComponentEvent<AutoComplete> {


    public AutoCompleteClearEvent(AutoComplete source, boolean fromClient) {
        super(source, fromClient);
    }


}
