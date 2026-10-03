package com.muyun.vaadin.antd.menu.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.menu.Menu;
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
@DomEvent("menuClick")
@Getter
@ToString
public class MenuClickEvent extends ComponentEvent<Menu> {

    private String key;

    /**
     * 示例：当前点击的菜单项的所有key路径，例如：[‘sub1-1-5’, 'sub1-1', 'sub1'], 需要注意它的次序，第1个元素是当前点击的菜单项的key，最后一个元素是根节点的key。
     */
    private List<String> keyPath;

    public MenuClickEvent(Menu source, boolean fromClient,
                          @EventData("event.detail.key") String key, @EventData("event.detail.keyPath") JsonArray jsonArray) {
        super(source, fromClient);
        //
        this.key = key;
        String json = JsonUtil.stringify(jsonArray);
        this.keyPath = JSONUtil.toList(json, String.class);

    }

}
