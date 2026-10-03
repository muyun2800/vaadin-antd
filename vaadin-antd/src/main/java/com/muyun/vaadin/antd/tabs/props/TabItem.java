package com.muyun.vaadin.antd.tabs.props;

import cn.hutool.core.util.RandomUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.vaadin.flow.component.Component;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * TabItemType
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TabItem {

    /**
     * 对应 activeKey
     */
    private String key;

    /**
     * 选项卡头显示文字
     */
    private String label;


    /**
     * 被隐藏时是否销毁 DOM 结构
     */
    private Boolean destroyOnHidden;

    /**
     * 禁用某项
     */
    private Boolean disabled;

    /**
     * 被隐藏时是否渲染 DOM 结构
     */
    private Boolean forceRender;

    /**
     * 选项卡头显示图标
     */
    private String icon;

    /**
     * 是否显示选项卡的关闭按钮，在 type="editable-card" 时有效
     */
    private Boolean closable;

    /**
     * 自定义关闭图标，在 type="editable-card" 时有效
     */
    private String closeIcon;


    public TabItem() {
    }

    public TabItem(String key, String label) {
        this.key = key;
        this.label = label;
    }

//    public TabItem(String key, String label, String children) {
//        this.key = key;
//        this.label = label;
//        this.children = children;
//
//
//    }


//    /**
//     * 选项卡头显示内容
//     */
//    private String children;


    private String childrenWrapperId;


    @JsonIgnore
    private Component childrenComponent;

    public TabItem setChildren(Component childrenComponent) {
        childrenWrapperId = "tabChildrenWrapper-" + RandomUtil.randomNumbers(10);
        this.childrenComponent = childrenComponent;
        return this;
    }


}