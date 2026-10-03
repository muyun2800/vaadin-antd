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
@DomEvent("mentionsChange")
@Getter
@ToString
public class MentionsChangeEvent extends ComponentEvent<Mentions> {


    private String text;

    public MentionsChangeEvent(Mentions source, boolean fromClient,
                               @EventData("event.detail.text") String text) {
        super(source, fromClient);
        this.text = text;
    }
}
