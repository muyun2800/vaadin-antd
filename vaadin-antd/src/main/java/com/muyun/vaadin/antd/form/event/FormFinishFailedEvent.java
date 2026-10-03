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
 * todo 将错误转移为pojo，而不是用map
 */
@DomEvent("formFinishFailed")
@Getter
@ToString
public class FormFinishFailedEvent extends ComponentEvent<Form> {

    private transient Map<String, Object> errors;

    public FormFinishFailedEvent(Form source, boolean fromClient,
                                 @EventData("event.detail.errorInfo") JreJsonObject valuesObject) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(valuesObject);
        errors = JSONUtil.toBean(json, Map.class);
    }

}
