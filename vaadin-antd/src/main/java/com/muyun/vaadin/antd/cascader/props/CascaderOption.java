package com.muyun.vaadin.antd.cascader.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CascaderOption<T> {


    private String label;


    private T value;


    /**
     *
     */
    private List<CascaderOption<T>> children;


    /**
     * 创建一个label和value的CascaderOption
     *
     * @param value
     * @param label
     * @param <T>
     * @return
     */
    public static <T> CascaderOption<T> of(T value, String label) {
        return new CascaderOption<T>().setLabel(label).setValue(value);
    }


}



