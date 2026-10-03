package com.muyun.vaadin.antd.cascader.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CascaderShowSearch {

    public CascaderShowSearch() {
        // nop
    }

    /**
     * 接收 inputValue path 两个参数，当 path 符合筛选条件时，应返回 true，反之则返回 false
     * 默认值：-
     **/
    private Boolean filter;


    /**
     * 搜索结果展示数量
     * 默认值：50
     **/
    private Integer limit;


    /**
     * 搜索结果列表是否与输入框同宽（效果）
     * 默认值：true
     **/
    private Boolean matchInputWidth;


    /**
     * 用于渲染 filter 后的选项
     * 默认值：-
     **/
    private String render;


    /**
     * 用于排序 filter 后的选项
     * 默认值：-
     **/
    private String sort;


}