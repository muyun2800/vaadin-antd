package com.muyun.vaadin.antd.mentions.event;

import com.muyun.vaadin.antd.mentions.Mentions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("mentionsSearch")
@Getter
@ToString
public class MentionsSearchEvent extends ComponentEvent<Mentions> {


    public MentionsSearchEvent(Mentions source, boolean fromClient) {
        super(source, fromClient);
    }


}
