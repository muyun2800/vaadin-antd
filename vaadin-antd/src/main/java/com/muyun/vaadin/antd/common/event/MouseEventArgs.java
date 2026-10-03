package com.muyun.vaadin.antd.common.event;

import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import elemental.json.JsonObject;
import elemental.json.impl.JsonUtil;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * MouseEventData
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MouseEventArgs {

    int screenX;
    int screenY;

    int clientX;
    int clientY;

    int clickCount;
    int button;

    boolean ctrlKey;
    boolean shiftKey;
    boolean altKey;
    boolean metaKey;

    Integer buttons;

    Double movementX;
    Double movementY;

    Double pageX;
    Double pageY;

    public MouseEventArgs() {
        // nop
    }

    /**
     * @param jsonObject
     * @return
     */
    public static MouseEventArgs of(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        String json = JsonUtil.stringify(jsonObject);
        return JSONUtil.toBean(json, MouseEventArgs.class);
    }

}