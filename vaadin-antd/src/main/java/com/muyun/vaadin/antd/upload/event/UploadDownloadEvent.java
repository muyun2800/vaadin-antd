package com.muyun.vaadin.antd.upload.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("uploadDownload")
@Getter
@ToString
public class UploadDownloadEvent extends ComponentEvent<Component> {


    public UploadDownloadEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }


}
