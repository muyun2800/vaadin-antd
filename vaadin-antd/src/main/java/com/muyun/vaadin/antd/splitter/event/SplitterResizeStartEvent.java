package com.muyun.vaadin.antd.splitter.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.splitter.Splitter;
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
@DomEvent("splitterResizeStart")
@Getter
@ToString
public class SplitterResizeStartEvent extends ComponentEvent<Splitter> {

    private List<Integer> sizes;

    public SplitterResizeStartEvent(Splitter source, boolean fromClient,
                                    @EventData("event.detail.sizes") JsonArray value) {
        super(source, fromClient);
        //
        String json = JsonUtil.stringify(value);
        sizes = JSONUtil.toList(json, Integer.class);
    }

}
