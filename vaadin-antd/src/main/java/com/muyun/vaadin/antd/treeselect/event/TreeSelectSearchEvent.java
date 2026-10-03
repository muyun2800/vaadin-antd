package com.muyun.vaadin.antd.treeselect.event;

import com.muyun.vaadin.antd.treeselect.BaseTreeSelect;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeSelectSearch")
@Getter
@ToString
public class TreeSelectSearchEvent extends ComponentEvent<BaseTreeSelect> {


    public TreeSelectSearchEvent(BaseTreeSelect source, boolean fromClient) {
        super(source, fromClient);
    }


}
