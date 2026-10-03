package com.muyun.vaadin.antd.select.props;

import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SelectOption<T> {

    /**
     *
     */
    String label;

    /**
     *
     */
    T value;

    Boolean disabled;


    public SelectOption() {
    }


    /**
     * 创建一个SelectOption
     *
     * @param value 值
     * @param label 标签
     * @param <T>
     * @return
     */
    public static <T> SelectOption<T> of(T value, String label) {
        return new SelectOption<T>().setValue(value).setLabel(label);
    }


    /**
     * 创建一个SelectOption, value和label一致
     *
     * @param value 值
     * @return
     */
    public static SelectOption<String> of(String value) {
        return new SelectOption<String>().setValue(value).setLabel(value);
    }


    /**
     * 创建一个SelectOption集合
     *
     * @param valueList 值集合
     * @return
     */
    public static List<SelectOption<String>> toList(List<String> valueList) {
        if (CollUtil.isEmpty(valueList)) {
            return new ArrayList<>();
        }
        return valueList.stream()
                        .map(SelectOption::of)
                        .collect(Collectors.toList());
    }


    /**
     * 创建一个SelectOption集合
     *
     * @param valueArray 值数组
     * @return
     */
    public static List<SelectOption<String>> toList(String... valueArray) {
        return toList(List.of(valueArray));
    }


}