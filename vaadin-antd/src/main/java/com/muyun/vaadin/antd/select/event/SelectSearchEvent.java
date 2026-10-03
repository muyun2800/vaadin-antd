package com.muyun.vaadin.antd.select.event;

import com.muyun.vaadin.antd.select.BaseSelect;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("selectSearch")
@Getter
@ToString
public class SelectSearchEvent extends ComponentEvent<BaseSelect> {

    private String searchText;


    public SelectSearchEvent(BaseSelect source, boolean fromClient,
                             @EventData("event.detail.value") String searchText) {
        super(source, fromClient);
        this.searchText = searchText;
        //
    }


}
