package com.muyun.vaadin.antd.upload.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("uploadPreview")
@Getter
@ToString
public class UploadPreviewEvent extends ComponentEvent<Component> {


    public UploadPreviewEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }


}
