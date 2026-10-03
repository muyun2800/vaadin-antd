package com.muyun.vaadin.antd.form.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.form.Form;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.impl.JreJsonObject;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

import java.util.Map;

/**
 *
 */
@DomEvent("formFinish")
@Getter
@ToString
public class FormFinishEvent extends ComponentEvent<Form> {

    private transient Map<String, Object> values;

    public FormFinishEvent(Form source, boolean fromClient,
                           @EventData("event.detail.values") JreJsonObject valuesObject) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(valuesObject);
        values = JSONUtil.toBean(json, Map.class);
    }

}
