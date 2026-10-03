package com.muyun.vaadin.antd.list;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.list.enums.ListSize;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * List
 *
 * @author muyun
 **/
@JsModule("./antd/list/list.tsx")
@Tag("antd-list")
public class ListComponent extends BaseAntdComponent<ListComponent> {

    public ListComponent() {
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
    public ListComponent setBordered(Boolean bordered) {
        setState("bordered", bordered);
        return this;
    }


    /**
     * 列表数据源
     **/
    public String getDataSource() {
        return getState(STATE_DATA_SOURCE, String.class);
    }

    /**
     * 列表数据源
     *
     * @param dataSource 默认值：-
     **/
    public ListComponent setDataSource(Collection<String> dataSource) {
        setState(STATE_DATA_SOURCE, dataSource);
        return this;
    }


    /**
     * 列表栅格配置
     **/
    public String getGrid() {
        return getState("grid", String.class);
    }

    /**
     * 列表栅格配置
     *
     * @param grid 默认值：-
     **/
    public ListComponent setGrid(String grid) {
        setState("grid", grid);
        return this;
    }


    /**
     * 设置 List.Item 布局，设置成 vertical 则竖直样式显示，默认横排
     **/
    public Layout getItemLayout() {
        return getState("itemLayout", Layout.class);
    }

    /**
     * 设置 List.Item 布局，设置成 vertical 则竖直样式显示，默认横排
     *
     * @param itemLayout 默认值：-
     **/
    public ListComponent setItemLayout(Layout itemLayout) {
        setState("itemLayout", itemLayout);
        return this;
    }


    /**
     * 当卡片内容还在加载中时，可以用 loading 展示一个占位
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 当卡片内容还在加载中时，可以用 loading 展示一个占位
     *
     * @param loading 默认值：false
     **/
    public ListComponent setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }


    /**
     * 默认文案设置，目前包括空数据文案
     *
     * @param locale 默认值：{emptyText: 暂无数据}
     **/
    public ListComponent setLocale(String locale) {
        setState("locale", locale);
        return this;
    }


    /**
     * 对应的 pagination 配置，设置 false 不显示
     **/
    public Boolean getPagination() {
        return getState(STATE_PAGINATION, Boolean.class);
    }

    /**
     * 对应的 pagination 配置，设置 false 不显示
     *
     * @param pagination 默认值：false
     **/
    public ListComponent setPagination(Boolean pagination) {
        setState(STATE_PAGINATION, pagination);
        return this;
    }


    /**
     * 当使用 dataSource 时，可以用 renderItem 自定义渲染列表项
     **/
    public Double getRenderItem() {
        return getState("renderItem", Double.class);
    }


    /**
     * 当使用 dataSource 时，可以用 renderItem 自定义渲染列表项
     *
     * @param renderItem 默认值：-
     **/
    public ListComponent setRenderItem(String renderItem) {
        setState("renderItem", renderItem);
        return this;
    }


    /**
     * 当 renderItem 自定义渲染列表项有效时，自定义每一行的 key 的获取方式
     **/
    public String getRowKey() {
        return getState("rowKey", String.class);
    }

    /**
     * 当 renderItem 自定义渲染列表项有效时，自定义每一行的 key 的获取方式
     *
     * @param rowKey 默认值："key"
     **/
    public ListComponent setRowKey(String rowKey) {
        setState("rowKey", rowKey);
        return this;
    }


    /**
     * list 的尺寸
     **/
    public ListSize getSize() {
        return getState(STATE_SIZE, ListSize.class);
    }

    /**
     * list 的尺寸
     *
     * @param size 默认值：default
     **/
    public ListComponent setSize(ListSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 是否展示分割线
     **/
    public Boolean getSplit() {
        return getState("split", Boolean.class);
    }

    /**
     * 是否展示分割线
     *
     * @param split 默认值：true
     **/
    public ListComponent setSplit(Boolean split) {
        setState("split", split);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private ListComponent setHasFooter(boolean hasFooter) {
        setState("hasFooter", hasFooter);
        return this;
    }

    /**
     *
     **/
    public String getFooter() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public ListComponent setFooter(String footerText) {
        setHasFooter(true);
        Element footerWrapper = getContentElement("footerWrapper");
        footerWrapper.setText(footerText);
        return this;
    }

    /**
     *
     **/
    public ListComponent setFooter(Component footer) {
        Element footerWrapper = getContentElement("footerWrapper");
        if (footer == null) {
            setHasFooter(false);
            footerWrapper.removeAllChildren();
        } else {
            setHasFooter(true);
            footerWrapper.removeAllChildren();
            footerWrapper.appendChild(footer.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private ListComponent setHasHeader(boolean hasHeader) {
        setState("hasHeader", hasHeader);
        return this;
    }

    /**
     *
     **/
    public String getHeader() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public ListComponent setHeader(String headerText) {
        setHasHeader(true);
        Element headerWrapper = getContentElement("headerWrapper");
        headerWrapper.setText(headerText);
        return this;
    }

    /**
     *
     **/
    public ListComponent setHeader(Component header) {
        Element headerWrapper = getContentElement("headerWrapper");
        if (header == null) {
            setHasHeader(false);
            headerWrapper.removeAllChildren();
        } else {
            setHasHeader(true);
            headerWrapper.removeAllChildren();
            headerWrapper.appendChild(header.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private ListComponent setHasLoadMore(boolean hasLoadMore) {
        setState("hasLoadMore", hasLoadMore);
        return this;
    }

    /**
     *
     **/
    public String getLoadMore() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public ListComponent setLoadMore(String loadMoreText) {
        setHasLoadMore(true);
        Element loadMoreWrapper = getContentElement("loadMoreWrapper");
        loadMoreWrapper.setText(loadMoreText);
        return this;
    }

    /**
     *
     **/
    public ListComponent setLoadMore(Component loadMore) {
        Element loadMoreWrapper = getContentElement("loadMoreWrapper");
        if (loadMore == null) {
            setHasLoadMore(false);
            loadMoreWrapper.removeAllChildren();
        } else {
            setHasLoadMore(true);
            loadMoreWrapper.removeAllChildren();
            loadMoreWrapper.appendChild(loadMore.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


}