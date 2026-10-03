package com.muyun.vaadin.antd.anchor.event;

import com.muyun.vaadin.antd.anchor.Anchor;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("anchorChange")
@Getter
@ToString
public class AnchorChangeEvent extends ComponentEvent<Anchor> {

    private String currentActiveLink;

    public AnchorChangeEvent(Anchor source, boolean fromClient,
                             @EventData("event.detail.currentActiveLink") String currentActiveLink) {
        super(source, fromClient);
        //
        this.currentActiveLink = currentActiveLink;
    }

}
