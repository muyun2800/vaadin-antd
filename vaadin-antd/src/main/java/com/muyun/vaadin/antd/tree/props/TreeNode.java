package com.muyun.vaadin.antd.tree.props;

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
public class TreeNode<T> {

    /**
     * 被树的 (default)ExpandedKeys / (default)CheckedKeys / (default)SelectedKeys 属性所用。注意：整个树范围内的所有节点的 key 值不能重复！
     * 默认值：(内部计算出的节点位置)
     **/
    private T key;


    /**
     * 标题
     * 默认值：---
     **/
    private String title;

    private List<TreeNode> children;

    /**
     * 设置为叶子节点 (设置了 loadData 时有效)。为 false 时会强制将其作为父节点
     * 默认值：-
     **/
    private Boolean isLeaf;


    /**
     * 设置节点是否可被选中
     * 默认值：true
     **/
    private Boolean selectable;


    /**
     * 当树为 checkable 时，设置独立节点是否展示 Checkbox
     * 默认值：-
     **/
    private Boolean checkable;


    /**
     * 禁掉 checkbox
     * 默认值：false
     **/
    private Boolean disableCheckbox;


    /**
     * 禁掉响应
     * 默认值：false
     **/
    private Boolean disabled;


    /**
     * 自定义图标。可接收组件，props 为当前节点 props
     * 默认值：-
     **/
    private String icon;


    public TreeNode() {
    }

    public TreeNode(T key, String title) {
        this.key = key;
        this.title = title;
    }


}