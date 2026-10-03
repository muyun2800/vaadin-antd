package com.muyun.vaadin.antd.upload.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("uploadRemove")
@Getter
@ToString
public class UploadRemoveEvent extends ComponentEvent<Component> {


    public UploadRemoveEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }


}
