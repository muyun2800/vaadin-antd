package com.muyun.vaadin.antd.table.event;

import com.muyun.vaadin.antd.table.Table;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tableChange")
@Getter
@ToString
public class TableChangeEvent extends ComponentEvent<Table> {

    public TableChangeEvent(Table source, boolean fromClient) {
        super(source, fromClient);

    }

}
