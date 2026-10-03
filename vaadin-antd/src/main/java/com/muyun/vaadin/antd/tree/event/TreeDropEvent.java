package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeDrop")
@Getter
@ToString
public class TreeDropEvent extends ComponentEvent<Tree> {


    public TreeDropEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
