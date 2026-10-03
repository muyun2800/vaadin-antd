package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeDragOver")
@Getter
@ToString
public class TreeDragOverEvent extends ComponentEvent<Tree> {


    public TreeDragOverEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
