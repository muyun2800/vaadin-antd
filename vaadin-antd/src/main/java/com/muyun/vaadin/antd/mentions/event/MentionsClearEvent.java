package com.muyun.vaadin.antd.mentions.event;

import com.muyun.vaadin.antd.mentions.Mentions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mentionsClear")
@Getter
@ToString
public class MentionsClearEvent extends ComponentEvent<Mentions> {


    public MentionsClearEvent(Mentions source, boolean fromClient) {
        super(source, fromClient);
    }


}
