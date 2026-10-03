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
@DomEvent("anchorClick")
@Getter
@ToString
public class AnchorClickEvent extends ComponentEvent<Anchor> {


    private String title;

    private String href;

    public AnchorClickEvent(Anchor source, boolean fromClient,
                            @EventData("event.detail.title") String title, @EventData("event.detail.href") String href) {
        super(source, fromClient);
        //
        this.title = title;
        this.href = href;
    }

}
