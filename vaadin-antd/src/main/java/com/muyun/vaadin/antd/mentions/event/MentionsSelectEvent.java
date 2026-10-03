package com.muyun.vaadin.antd.mentions.event;

import com.muyun.vaadin.antd.mentions.Mentions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mentionsSelect")
@Getter
@ToString
public class MentionsSelectEvent extends ComponentEvent<Mentions> {


    private String key;
    private String value;

    public MentionsSelectEvent(Mentions source, boolean fromClient,
                               @EventData("event.detail.key") String key,
                               @EventData("event.detail.value") String value) {
        super(source, fromClient);
        this.key = key;
        this.value = value;
    }


}
