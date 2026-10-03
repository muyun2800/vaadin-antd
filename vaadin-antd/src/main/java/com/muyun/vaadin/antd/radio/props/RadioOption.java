package com.muyun.vaadin.antd.radio.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RadioOption<T> {

    /**
     * 用于作为 Radio 选项展示的文本
     */
    String label;

    /**
     * 关联 Radio 选项的值
     */
    T value;

    String title;


    public static <T> RadioOption<T> of(T value, String label) {
        return new RadioOption<T>().setLabel(label).setValue(value);
    }


}