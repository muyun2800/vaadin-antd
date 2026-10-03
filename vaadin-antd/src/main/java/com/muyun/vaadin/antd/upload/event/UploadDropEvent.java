package com.muyun.vaadin.antd.upload.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("uploadDrop")
@Getter
@ToString
public class UploadDropEvent extends ComponentEvent<Component> {


    public UploadDropEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }


}
