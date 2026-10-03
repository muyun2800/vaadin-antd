package com.muyun.vaadin.antd.splitter.props;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.vaadin.flow.component.Component;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;


/**
 * @author muyun
 **/
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Accessors(chain = true)
public class SplitterPanel {

    public SplitterPanel() {
        // nop
    }

    /**
     * 初始面板大小，支持数字 px 或者文字 '百分比%' 类型
     * 默认值：-
     *
     * @since -
     **/
    private String defaultSize;


    /**
     * 最小阈值，支持数字 px 或者文字 '百分比%' 类型
     * 默认值：-
     *
     * @since -
     **/
    private String min;


    /**
     * 最大阈值，支持数字 px 或者文字 '百分比%' 类型
     * 默认值：-
     *
     * @since -
     **/
    private String max;


    /**
     * 受控面板大小，支持数字 px 或者文字 '百分比%' 类型
     * 默认值：-
     *
     * @since -
     **/
    private String size;


    /**
     * 快速折叠
     * 默认值：false
     *
     * @since -
     **/
    private Boolean collapsible;


    /**
     * 是否开启拖拽伸缩
     * 默认值：true
     *
     * @since -
     **/
    private Boolean resizable;


    /**
     *
     */
    private String contentWrapperName;


    @JsonIgnore
    public List<Component> children = new ArrayList<>();


    public void add(Component component) {
        children.add(component);
    }


}