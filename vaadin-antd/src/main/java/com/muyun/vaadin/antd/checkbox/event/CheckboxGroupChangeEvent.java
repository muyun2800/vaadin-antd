package com.muyun.vaadin.antd.checkbox.event;

import cn.hutool.json.JSONUtil;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonArray;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 *
 */
@DomEvent("checkboxGroupChange")
@Getter
@ToString
public class CheckboxGroupChangeEvent extends ComponentEvent<Component> {

    private List<String> checkedList;

    public CheckboxGroupChangeEvent(Component source, boolean fromClient,
                                    @EventData("event.detail.checkedList") JsonArray value) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(value);
        checkedList = JSONUtil.toList(json, String.class);

    }


}
