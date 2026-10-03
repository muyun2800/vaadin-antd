package com.muyun.vaadin.antd.treeselect.event;

import com.muyun.vaadin.antd.treeselect.BaseTreeSelect;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("treeSelectPopupScroll")
@Getter
@ToString
public class TreeSelectPopupScrollEvent extends ComponentEvent<BaseTreeSelect> {


    public TreeSelectPopupScrollEvent(BaseTreeSelect source, boolean fromClient) {
        super(source, fromClient);
    }


}
