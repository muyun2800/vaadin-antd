package com.muyun.vaadin.antd.drawer.event;

import com.muyun.vaadin.antd.drawer.Drawer;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("drawerClose")
@Getter
@ToString
public class DrawerCloseEvent extends ComponentEvent<Drawer> {


    public DrawerCloseEvent(Drawer source, boolean fromClient) {
        super(source, fromClient);
    }


}
