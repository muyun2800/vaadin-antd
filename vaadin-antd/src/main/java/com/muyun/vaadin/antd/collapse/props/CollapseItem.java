package com.muyun.vaadin.antd.collapse.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.collapse.enums.CollapsibleType;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CollapseItem {


    /**
     * 语义化结构 className
     * 默认值：-
     *
     * @since 5.21.0
     **/
    private String classNames;


    /**
     * 是否可折叠或指定可折叠触发区域
     * 默认值：-
     **/
    private CollapsibleType collapsible;


    /**
     * body 区域内容
     * 默认值：-
     **/
    private String children;


    /**
     * 自定义渲染每个面板右上角的内容
     * 默认值：-
     **/
    private String extra;


    /**
     * 被隐藏时是否渲染 body 区域 DOM 结构
     * 默认值：false
     **/
    private Boolean forceRender;


    /**
     * 对应 activeKey
     * 默认值：-
     **/
    private String key;


    /**
     * 面板标题
     * 默认值：-
     *
     * @since -
     **/
    private String label;


    /**
     * 是否展示当前面板上的箭头（为 false 时，collapsible 不能设为 icon）
     * 默认值：true
     **/
    private Boolean showArrow;


    /**
     * 语义化结构 style
     * 默认值：-
     *
     * @since 5.21.0
     **/
    private String styles;


    public CollapseItem(String key, String label, String children) {
        this.key = key;
        this.label = label;
        this.children = children;
    }


    public CollapseItem() {
    }


}