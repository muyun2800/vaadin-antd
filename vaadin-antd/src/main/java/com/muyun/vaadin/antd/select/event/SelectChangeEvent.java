package com.muyun.vaadin.antd.select.event;

import com.muyun.vaadin.antd.select.BaseSelect;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.JsonValue;
import lombok.Getter;
import lombok.ToString;

/**
 *
 */
@DomEvent("selectChange")
@Getter
@ToString
public class SelectChangeEvent extends ComponentEvent<BaseSelect> {

    //private List<String> selectList;

    private JsonValue value;

    public SelectChangeEvent(BaseSelect source, boolean fromClient,
                             @EventData("event.detail.value") JsonValue value) {
        super(source, fromClient);
        //
        // String json = JsonUtil.stringify(value);
        //  selectList = JSONUtil.toList(json, String.class);
        this.value = value;
    }


}
