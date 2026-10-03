package com.muyun.vaadin.antd.checkbox.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckboxOption<T> {

    /**
     *
     */
    String label;

    /**
     *
     */
    T value;


    /**
     * @param value
     * @param label
     * @param <T>
     * @return
     */

    public static <T> CheckboxOption<T> of(T value, String label) {
        return new CheckboxOption<T>().setLabel(label).setValue(value);
    }


}