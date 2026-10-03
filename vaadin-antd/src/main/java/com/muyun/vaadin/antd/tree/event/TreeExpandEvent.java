package com.muyun.vaadin.antd.tree.event;

import com.muyun.vaadin.antd.tree.Tree;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeExpand")
@Getter
@ToString
public class TreeExpandEvent extends ComponentEvent<Tree> {


    public TreeExpandEvent(Tree source, boolean fromClient) {
        super(source, fromClient);
    }


}
