package com.muyun.vaadin.antd.anchor;

import com.muyun.vaadin.antd.anchor.event.AnchorChangeEvent;
import com.muyun.vaadin.antd.anchor.event.AnchorClickEvent;
import com.muyun.vaadin.antd.anchor.props.AnchorItem;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.enums.Direction;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.STATE_DIRECTION;
import static com.muyun.vaadin.antd.common.Constants.STATE_ITEMS;

/**
 * Anchor
 *
 * @author muyun
 **/
@JsModule("./antd/anchor/anchor.tsx")
@Tag("antd-anchor")
public class Anchor extends BaseAntdComponent<Anchor> implements HasChildren<Anchor> {

    public Anchor() {
        // nop
    }


    /**
     * 固定模式
     **/
    public Boolean getAffix() {
        return getState("affix", Boolean.class);
    }

    /**
     * 固定模式
     *
     * @param affix 默认值：true
     **/
    public Anchor setAffix(Boolean affix) {
        setState("affix", affix);
        return this;
    }


    /**
     * 锚点区域边界
     **/
    public Double getBounds() {
        return getState("bounds", Double.class);
    }

    /**
     * 锚点区域边界
     *
     * @param bounds 默认值：5
     **/
    public Anchor setBounds(Number bounds) {
        setState("bounds", bounds);
        return this;
    }


    /**
     * 指定滚动的容器
     **/
    public String getGetContainer() {
        return getState("getContainer", String.class);
    }

    /**
     * 指定滚动的容器
     *
     * @param getContainer 默认值：() => window
     **/
    public Anchor setGetContainer(String getContainer) {
        setState("getContainer", getContainer);
        return this;
    }


    /**
     * 自定义高亮的锚点
     **/
    public String getGetCurrentAnchor() {
        return getState("getCurrentAnchor", String.class);
    }

    /**
     * 自定义高亮的锚点
     *
     * @param getCurrentAnchor 默认值：-
     **/
    public Anchor setGetCurrentAnchor(String getCurrentAnchor) {
        setState("getCurrentAnchor", getCurrentAnchor);
        return this;
    }


    /**
     * 距离窗口顶部达到指定偏移量后触发
     **/
    public Double getOffsetTop() {
        return getState("offsetTop", Double.class);
    }

    /**
     * 距离窗口顶部达到指定偏移量后触发
     *
     * @param offsetTop 默认值：
     **/
    public Anchor setOffsetTop(Number offsetTop) {
        setState("offsetTop", offsetTop);
        return this;
    }


    /**
     * affix={false} 时是否显示小方块
     **/
    public Boolean getShowInkInFixed() {
        return getState("showInkInFixed", Boolean.class);
    }

    /**
     * affix={false} 时是否显示小方块
     *
     * @param showInkInFixed 默认值：false
     **/
    public Anchor setShowInkInFixed(Boolean showInkInFixed) {
        setState("showInkInFixed", showInkInFixed);
        return this;
    }


    /**
     * 锚点滚动偏移量，默认与 offsetTop 相同，例子
     **/
    public Double getTargetOffset() {
        return getState("targetOffset", Double.class);
    }

    /**
     * 锚点滚动偏移量，默认与 offsetTop 相同，例子
     *
     * @param targetOffset 默认值：-
     **/
    public Anchor setTargetOffset(Number targetOffset) {
        setState("targetOffset", targetOffset);
        return this;
    }


    /**
     * 数据化配置选项内容，支持通过 children 嵌套
     **/
    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 数据化配置选项内容，支持通过 children 嵌套
     *
     * @param items 默认值：-
     **/
    public Anchor setItems(Collection<AnchorItem> items) {
        setState(STATE_ITEMS, items);
        return this;
    }

    /**
     * 数据化配置选项内容，支持通过 children 嵌套
     *
     * @param items 默认值：-
     **/
    public Anchor setItems(AnchorItem... items) {
        return setItems(Arrays.asList(items));
    }


    /**
     * 设置导航方向
     **/
    public Direction getDirection() {
        return getState(STATE_DIRECTION, Direction.class);
    }

    /**
     * 设置导航方向
     *
     * @param direction 默认值：vertical
     **/
    public Anchor setDirection(Direction direction) {
        setState(STATE_DIRECTION, direction);
        return this;
    }


    /**
     * 替换浏览器历史记录中项目的 href 而不是推送它
     **/
    public Boolean getReplace() {
        return getState("replace", Boolean.class);
    }

    /**
     * 替换浏览器历史记录中项目的 href 而不是推送它
     *
     * @param replace 默认值：false
     **/
    public Anchor setReplace(Boolean replace) {
        setState("replace", replace);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Anchor addChangeListener(ComponentEventListener<AnchorChangeEvent> listener) {
        super.addListener(AnchorChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Anchor addClickListener(ComponentEventListener<AnchorClickEvent> listener) {
        super.addListener(AnchorClickEvent.class, listener);
        return this;
    }


}