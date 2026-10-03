package com.muyun.vaadin.antd.mentions.event;

import com.muyun.vaadin.antd.mentions.Mentions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mentionsResize")
@Getter
@ToString
public class MentionsResizeEvent extends ComponentEvent<Mentions> {


    public MentionsResizeEvent(Mentions source, boolean fromClient) {
        super(source, fromClient);
    }


}
