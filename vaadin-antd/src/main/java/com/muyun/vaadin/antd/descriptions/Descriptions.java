package com.muyun.vaadin.antd.descriptions;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.descriptions.enums.DescriptionsSize;
import com.muyun.vaadin.antd.descriptions.props.DescriptionItem;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Descriptions
 *
 * @author muyun
 **/

@JsModule("./antd/descriptions/descriptions.tsx")
@Tag("antd-descriptions")
public class Descriptions extends BaseAntdComponent<Descriptions> {

    public Descriptions() {
        // nop
    }


    /**
     * 是否展示边框
     **/
    public Boolean getBordered() {
        return getState("bordered", Boolean.class);
    }

    /**
     * 是否展示边框
     *
     * @param bordered 默认值：false
     **/
    public Descriptions setBordered(Boolean bordered) {
        setState("bordered", bordered);
        return this;
    }


    /**
     * 配置 Descriptions.Item 的 colon 的默认值。表示是否显示 label 后面的冒号
     **/
    public Boolean getColon() {
        return getState("colon", Boolean.class);
    }

    /**
     * 配置 Descriptions.Item 的 colon 的默认值。表示是否显示 label 后面的冒号
     *
     * @param colon 默认值：true
     **/
    public Descriptions setColon(Boolean colon) {
        setState("colon", colon);
        return this;
    }


    /**
     * 一行的 DescriptionItems 数量，可以写成像素值或支持响应式的对象写法 { xs: 8, sm: 16, md: 24}
     **/
    public Double getColumn() {
        return getState("column", Double.class);
    }

    /**
     * 一行的 DescriptionItems 数量，可以写成像素值或支持响应式的对象写法 { xs: 8, sm: 16, md: 24}
     *
     * @param column 默认值：3
     **/
    public Descriptions setColumn(Number column) {
        setState("column", column);
        return this;
    }


    /**
     * 描述列表项内容
     **/
    public String getItems() {
        return getState(STATE_ITEMS, String.class);
    }

    /**
     * 描述列表项内容
     *
     * @param items 默认值：-
     **/
    public Descriptions setItems(Collection<DescriptionItem> items) {
        setState(STATE_ITEMS, items);
        return this;
    }

    /**
     * 描述列表项内容
     *
     * @param items 默认值：-
     **/
    public Descriptions setItems(DescriptionItem... items) {
        return setItems(Arrays.asList(items));
    }


    /**
     * 描述布局
     **/
    public Layout getLayout() {
        return getState(STATE_LAYOUT, Layout.class);
    }

    /**
     * 描述布局
     *
     * @param layout 默认值：horizontal
     **/
    public Descriptions setLayout(Layout layout) {
        setState(STATE_LAYOUT, layout);
        return this;
    }


    /**
     * 设置列表的大小。可以设置为 middle 、small, 或不填（只有设置 bordered={true} 生效）
     **/
    public DescriptionsSize getSize() {
        return getState(STATE_SIZE, DescriptionsSize.class);
    }

    /**
     * 设置列表的大小。可以设置为 middle 、small, 或不填（只有设置 bordered={true} 生效）
     *
     * @param size 默认值：-
     **/
    public Descriptions setSize(DescriptionsSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Descriptions setHasExtra(boolean hasExtra) {
        setState("hasExtra", hasExtra);
        return this;
    }

    /**
     *
     **/
    public String getExtra() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Descriptions setExtra(String extraText) {
        setHasExtra(true);
        Element extraWrapper = getContentElement("extraWrapper");
        extraWrapper.setText(extraText);
        return this;
    }

    /**
     *
     **/
    public Descriptions setExtra(Component extra) {
        Element extraWrapper = getContentElement("extraWrapper");
        if (extra == null) {
            setHasExtra(false);
            extraWrapper.removeAllChildren();
        } else {
            setHasExtra(true);
            extraWrapper.removeAllChildren();
            extraWrapper.appendChild(extra.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Descriptions setHasTitle(boolean hasTitle) {
        setState("hasTitle", hasTitle);
        return this;
    }

    /**
     *
     **/
    public String getTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Descriptions setTitle(String titleText) {
        setHasTitle(true);
        Element titleWrapper = getContentElement("titleWrapper");
        titleWrapper.setText(titleText);
        return this;
    }

    /**
     *
     **/
    public Descriptions setTitle(Component title) {
        Element titleWrapper = getContentElement("titleWrapper");
        if (title == null) {
            setHasTitle(false);
            titleWrapper.removeAllChildren();
        } else {
            setHasTitle(true);
            titleWrapper.removeAllChildren();
            titleWrapper.appendChild(title.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}