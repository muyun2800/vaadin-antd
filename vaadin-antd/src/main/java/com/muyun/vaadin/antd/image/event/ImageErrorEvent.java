package com.muyun.vaadin.antd.image.event;

import com.muyun.vaadin.antd.image.Image;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("imageError")
@Getter
@ToString
public class ImageErrorEvent extends ComponentEvent<Image> {


    public ImageErrorEvent(Image source, boolean fromClient) {
        super(source, fromClient);
    }


}
