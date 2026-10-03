package com.muyun.vaadin.antd.tag.event;

import com.muyun.vaadin.antd.common.event.MouseEventArgs;
import com.muyun.vaadin.antd.tag.Tag;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonObject;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("tagClose")
@Getter
@ToString
public class TagCloseEvent extends ComponentEvent<Tag> {

    private transient MouseEventArgs mouseEventArgs;

    public TagCloseEvent(Tag source, boolean fromClient,
                         @EventData("event.detail.mouseEventArgs") JsonObject jsonObject) {
        super(source, fromClient);
        this.mouseEventArgs = MouseEventArgs.of(jsonObject);
    }

}
