package com.muyun.vaadin.antd.common;

import com.muyun.vaadin.antd.common.event.MouseClickEvent;
import com.vaadin.flow.component.ComponentEventListener;

/**
 * @author muyun
 **/
public interface Clickable<T extends BaseAntdComponent<T>> {


    /**
     * Adds a click listener to this component.
     *
     * @param listener the listener to add
     */
    default T addClickListener(ComponentEventListener<MouseClickEvent> listener) {
        T self = (T) this;
        self.addListener(MouseClickEvent.class, listener);
        return self;
    }


}