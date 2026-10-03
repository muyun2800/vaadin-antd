package com.muyun.vaadin.antd.mentions.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MentionsOption<T> {

    /**
     * 选项的标题
     * 默认值：-
     **/
    private String label;


    /**
     * 选择时填充的值
     * 默认值：-
     **/
    private T value;


    /**
     * 选项的 key 值
     * 默认值：-
     **/
    private String key;


    /**
     * 是否可选
     * 默认值：-
     **/
    private Boolean disabled;


    /**
     * css 类名
     * 默认值：-
     **/
    private String className;


    /**
     * 选项样式
     * 默认值：-
     **/
    private String style;


    /**
     * @param value
     * @param label
     * @param <T>
     * @return
     */
    public static <T> MentionsOption<T> of(T value, String label) {
        return new MentionsOption<T>().setLabel(label).setValue(value);
    }

}