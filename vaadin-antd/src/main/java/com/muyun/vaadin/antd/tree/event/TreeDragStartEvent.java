package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeDragStart")
@Getter
@ToString
public class TreeDragStartEvent extends ComponentEvent<Tree> {


    public TreeDragStartEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
