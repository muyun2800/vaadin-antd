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
public class KeyboardEventArgs {

    Boolean altKey;
    /**
     * @deprecated
     */
    Integer charCode;

    Boolean ctrlKey;

    String code;

    /**
     * See the [DOM Level 3 Events spec](https://www.w3.org/TR/uievents-key/#named-key-attribute-values). for possible values
     */
    String key;

    String keyCode;

    String locale;

    Integer location;

    Boolean metaKey;

    Boolean repeat;

    Boolean shiftKey;

    /**
     * @deprecated
     */
    Integer which;

    public KeyboardEventArgs() {
        // nop
    }

    /**
     * @param jsonObject
     * @return
     */
    public static KeyboardEventArgs of(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        String json = JsonUtil.stringify(jsonObject);
        return JSONUtil.toBean(json, KeyboardEventArgs.class);
    }

}