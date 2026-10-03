package com.muyun.vaadin.antd.card;

import com.muyun.vaadin.antd.card.enums.CardSize;
import com.muyun.vaadin.antd.card.enums.CardVariant;
import com.muyun.vaadin.antd.card.event.CardTabChangeEvent;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Card
 *
 * @author muyun
 **/
@JsModule("./antd/card/card.tsx")
@Tag("antd-card")
public class Card extends BaseAntdComponent<Card> implements HasChildren<Card> {

    public Card() {
    }

    public Card(String title) {
        this.setTitle(title);
    }

    public String getActions() {
        return getState("actions", String.class);
    }

    /**
     * 卡片操作组，位置在卡片底部
     *
     * @param actions 默认值：-
     **/
    public Card setActions(String actions) {
        setState("actions", actions);
        return this;
    }

    public String getActiveTabKey() {
        return getState("activeTabKey", String.class);
    }

    /**
     * 当前激活页签的 key
     *
     * @param activeTabKey 默认值：-
     **/
    public Card setActiveTabKey(String activeTabKey) {
        setState("activeTabKey", activeTabKey);
        return this;
    }

    public CardVariant getVariant() {
        return getState(STATE_VARIANT, CardVariant.class);
    }

    /**
     * 形态变体
     *
     * @param variant 默认值：outlined
     **/
    public Card setVariant(CardVariant variant) {
        setState(STATE_VARIANT, variant);
        return this;
    }

    /**
     * 卡片封面
     *
     * @return
     */
    public Component getCover() {
        Element coverWrapper = getContentElement("coverWrapper");
        if (coverWrapper == null || coverWrapper.getChildCount() == 0) {
            return null;
        }
        Element childElement = coverWrapper.getChild(0);
        return childElement.getComponent().orElse(null);
    }

    /**
     * 卡片封面
     *
     * @param cover 默认值：-
     **/
    public Card setCover(Component cover) {
        Element coverWrapper = getContentElement("coverWrapper");
        coverWrapper.appendChild(cover.getElement());
        return this;
    }

    public String getDefaultActiveTabKey() {
        return getState("defaultActiveTabKey", String.class);
    }

    /**
     * 初始化选中页签的 key，如果没有设置 activeTabKey
     *
     * @param defaultActiveTabKey 默认值：第一个页签的 key
     **/
    public Card setDefaultActiveTabKey(String defaultActiveTabKey) {
        setState("defaultActiveTabKey", defaultActiveTabKey);
        return this;
    }


    public Boolean getHoverable() {
        return getState("hoverable", Boolean.class);
    }

    /**
     * 鼠标移过时可浮起
     *
     * @param hoverable 默认值：false
     **/
    public Card setHoverable(Boolean hoverable) {
        setState("hoverable", hoverable);
        return this;
    }

    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 当卡片内容还在加载中时，可以用 loading 展示一个占位
     *
     * @param loading 默认值：false
     **/
    public Card setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }

    public CardSize getSize() {
        return getState(STATE_SIZE, CardSize.class);
    }

    /**
     * card 的尺寸
     *
     * @param size 默认值：default
     **/
    public Card setSize(CardSize size) {
        setState(STATE_SIZE, size);
        return this;
    }

    public String getTabBarExtraContent() {
        return getState("tabBarExtraContent", String.class);
    }

    /**
     * tab bar 上额外的元素
     *
     * @param tabBarExtraContent 默认值：-
     **/
    public Card setTabBarExtraContent(String tabBarExtraContent) {
        setState("tabBarExtraContent", tabBarExtraContent);
        return this;
    }

    public String getTabList() {
        return getState("tabList", String.class);
    }

    /**
     * 页签标题列表
     *
     * @param tabList 默认值：-
     **/
    public Card setTabList(String tabList) {
        setState("tabList", tabList);
        return this;
    }

    public String getTabProps() {
        return getState("tabProps", String.class);
    }

    /**
     * Tabs
     *
     * @param tabProps 默认值：-
     **/
    public Card setTabProps(String tabProps) {
        setState("tabProps", tabProps);
        return this;
    }


    public String getType() {
        return getState(STATE_TYPE, String.class);
    }

    /**
     * 卡片类型，可设置为 inner 或 不设置
     *
     * @param type 默认值：-
     **/
    public Card setType(String type) {
        setState(STATE_TYPE, type);
        return this;
    }


    // ****************************************** ReactNode: title ************************************************

    private static final String TITLE_WRAPPER = "titleWrapper";


    private void setHasTitle(boolean hasTitle) {
        setState("hasTitle", hasTitle);
    }


    public String getTitle() {
        throw new UnsupportedOperationException();
    }


    /**
     * @param titleText
     * @return
     */
    public Card setTitle(String titleText) {
        setHasTitle(true);
        Element titleWrapper = getContentElement(TITLE_WRAPPER);
        titleWrapper.setText(titleText);
        return this;
    }


    /**
     * @param title
     */
    public Card setTitle(Component title) {
        setHasTitle(true);
        Element titleWrapper = getContentElement(TITLE_WRAPPER);
        titleWrapper.removeAllChildren();
        titleWrapper.appendChild(title.getElement());
        return this;
    }


    /**
     * 设置为false时，将移除title
     *
     * @param titleFlag
     * @return
     */
    public Card setTitle(boolean titleFlag) {
        if (!titleFlag) {
            setHasTitle(false);
            Element titleWrapper = getContentElement(TITLE_WRAPPER);
            titleWrapper.removeAllChildren();
        }
        return this;
    }


    // ****************************************** ReactNode: extra ************************************************

    private static final String EXTRA_WRAPPER = "extraWrapper";


    private void setHasExtra(boolean hasExtra) {
        setState("hasExtra", hasExtra);
    }


    public String getExtra() {
        throw new UnsupportedOperationException();
    }


    /**
     * @param extraText
     * @return
     */
    public Card setExtra(String extraText) {
        setHasExtra(true);
        Element extraWrapper = getContentElement(EXTRA_WRAPPER);
        extraWrapper.setText(extraText);
        return this;
    }


    /**
     * @param extra
     */
    public Card setExtra(Component extra) {
        setHasExtra(true);
        Element extraWrapper = getContentElement(EXTRA_WRAPPER);
        extraWrapper.removeAllChildren();
        extraWrapper.appendChild(extra.getElement());
        return this;
    }


    /**
     * 设置为false时，将移除extra
     *
     * @param extraFlag
     * @return
     */
    public Card setExtra(boolean extraFlag) {
        if (!extraFlag) {
            setHasExtra(false);
            Element extraWrapper = getContentElement(EXTRA_WRAPPER);
            extraWrapper.removeAllChildren();
        }
        return this;
    }


    /**
     * 添加子元素
     *
     * @param children
     */
    @Override
    public Card add(Collection<Component> children) {
        Objects.requireNonNull(children, "Children must not be null");
        Element contentWrapper = getContentElement(CONTENT_WRAPPER);
        // 若包含 Grid项，则将容器的样式设置为 flex
        boolean hasGridChildren = children.stream().anyMatch(CardGrid.class::isInstance);
        if (hasGridChildren) {
            contentWrapper.getStyle().set("display", "flex").set("flex-wrap", "wrap");
        }
        for (Component child : children) {
            contentWrapper.appendChild(child.getElement());
        }
        return this;
    }

    /**
     * 添加子元素
     *
     * @param children
     */
    @Override
    public Card add(Component... children) {
        Objects.requireNonNull(children, "Children must not be null");
        return add(Arrays.asList(children));
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Card addTabChangeListener(ComponentEventListener<CardTabChangeEvent> listener) {
        super.addListener(CardTabChangeEvent.class, listener);
        return this;
    }


}