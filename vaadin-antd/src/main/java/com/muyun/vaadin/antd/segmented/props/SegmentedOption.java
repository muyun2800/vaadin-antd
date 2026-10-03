package com.muyun.vaadin.antd.segmented.props;

import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SegmentedOption<T> {

    /**
     *
     */
    String label;

    /**
     *
     */
    T value;


    Boolean disabled;

    /**
     * antd图标名
     */
    String icon;

    /**
     * html `title` property for label
     */
    String title;


    public SegmentedOption() {

    }


    /**
     * @param value
     * @param label
     * @param <T>
     * @return
     */
    public static <T> SegmentedOption<T> of(T value, String label) {
        return new SegmentedOption<T>().setLabel(label).setValue(value);
    }


    /**
     * SegmentedOption, value和label一致
     *
     * @param value
     * @return
     */
    public static SegmentedOption<String> of(String value) {
        return new SegmentedOption<String>().setLabel(value).setValue(value);
    }


    /**
     * 创建一个SegmentedOption集合
     *
     * @param valueList 标签集合
     * @return
     */
    public static List<SegmentedOption<String>> toList(List<String> valueList) {
        if (CollUtil.isEmpty(valueList)) {
            return new ArrayList<>();
        }
        return valueList.stream().map(value ->
                new SegmentedOption<String>().setLabel(value).setValue(value)).toList();
    }


    /**
     * 创建一个SegmentedOption集合
     *
     * @param valueArray 值数组
     * @return
     */
    public static List<SegmentedOption<String>> toList(String... valueArray) {
        return toList(Arrays.asList(valueArray));
    }


}