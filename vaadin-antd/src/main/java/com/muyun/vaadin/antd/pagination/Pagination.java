package com.muyun.vaadin.antd.pagination;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.pagination.enums.PaginationAlign;
import com.muyun.vaadin.antd.pagination.enums.PaginationSize;
import com.muyun.vaadin.antd.pagination.event.PaginationChangeEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Pagination
 *
 * @author muyun
 **/
@JsModule("./antd/pagination/pagination.tsx")
@Tag("antd-pagination")
public class Pagination extends BaseAntdComponent<Pagination> {

    public Pagination() {
        // nop
    }


    /**
     * 对齐方式
     **/
    public PaginationAlign getAlign() {
        return getState(STATE_ALIGN, PaginationAlign.class);
    }

    /**
     * 对齐方式
     *
     * @param align 默认值：-
     **/
    public Pagination setAlign(PaginationAlign align) {
        setState(STATE_ALIGN, align);
        return this;
    }


    /**
     * 当前页数
     **/
    public Double getCurrent() {
        return getState(STATE_CURRENT, Double.class);
    }

    /**
     * 当前页数
     *
     * @param current 默认值：-
     **/
    public Pagination setCurrent(Number current) {
        setState(STATE_CURRENT, current);
        return this;
    }


    /**
     * 默认的当前页数
     **/
    public Double getDefaultCurrent() {
        return getState("defaultCurrent", Double.class);
    }

    /**
     * 默认的当前页数
     *
     * @param defaultCurrent 默认值：1
     **/
    public Pagination setDefaultCurrent(Number defaultCurrent) {
        setState("defaultCurrent", defaultCurrent);
        return this;
    }


    /**
     * 默认的每页条数
     **/
    public Double getDefaultPageSize() {
        return getState("defaultPageSize", Double.class);
    }

    /**
     * 默认的每页条数
     *
     * @param defaultPageSize 默认值：10
     **/
    public Pagination setDefaultPageSize(Number defaultPageSize) {
        setState("defaultPageSize", defaultPageSize);
        return this;
    }


    /**
     * 禁用分页
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用分页
     *
     * @param disabled 默认值：-
     **/
    public Pagination setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 只有一页时是否隐藏分页器
     **/
    public Boolean getHideOnSinglePage() {
        return getState("hideOnSinglePage", Boolean.class);
    }

    /**
     * 只有一页时是否隐藏分页器
     *
     * @param hideOnSinglePage 默认值：false
     **/
    public Pagination setHideOnSinglePage(Boolean hideOnSinglePage) {
        setState("hideOnSinglePage", hideOnSinglePage);
        return this;
    }


    /**
     * 用于自定义页码的结构，可用于优化 SEO
     **/
    public String getItemRender() {
        return getState("itemRender", String.class);
    }

    /**
     * 用于自定义页码的结构，可用于优化 SEO
     *
     * @param itemRender 默认值：-
     **/
    public Pagination setItemRender(String itemRender) {
        setState("itemRender", itemRender);
        return this;
    }


    /**
     * 每页条数
     **/
    public Double getPageSize() {
        return getState("pageSize", Double.class);
    }

    /**
     * 每页条数
     *
     * @param pageSize 默认值：-
     **/
    public Pagination setPageSize(Number pageSize) {
        setState("pageSize", pageSize);
        return this;
    }


    /**
     * 指定每页可以显示多少条
     **/
    public Double getPageSizeOptions() {
        return getState("pageSizeOptions", Double.class);
    }

    /**
     * 指定每页可以显示多少条
     *
     * @param pageSizeOptions 默认值：[10, 20, 50, 100]
     **/
    public Pagination setPageSizeOptions(Number pageSizeOptions) {
        setState("pageSizeOptions", pageSizeOptions);
        return this;
    }


    /**
     * 当 size 未指定时，根据屏幕宽度自动调整尺寸
     **/
    public Boolean getResponsive() {
        return getState("responsive", Boolean.class);
    }

    /**
     * 当 size 未指定时，根据屏幕宽度自动调整尺寸
     *
     * @param responsive 默认值：-
     **/
    public Pagination setResponsive(Boolean responsive) {
        setState("responsive", responsive);
        return this;
    }


    /**
     * 是否显示较少页面内容
     **/
    public Boolean getShowLessItems() {
        return getState("showLessItems", Boolean.class);
    }

    /**
     * 是否显示较少页面内容
     *
     * @param showLessItems 默认值：false
     **/
    public Pagination setShowLessItems(Boolean showLessItems) {
        setState("showLessItems", showLessItems);
        return this;
    }


    /**
     * 是否可以快速跳转至某页
     **/
    public Boolean getShowQuickJumper() {
        return getState("showQuickJumper", Boolean.class);
    }

    /**
     * 是否可以快速跳转至某页
     *
     * @param showQuickJumper 默认值：false
     **/
    public Pagination setShowQuickJumper(Boolean showQuickJumper) {
        setState("showQuickJumper", showQuickJumper);
        return this;
    }


    /**
     * 是否展示 pageSize 切换器，当 total 大于 50 时默认为 true
     **/
    public Boolean getShowSizeChanger() {
        return getState("showSizeChanger", Boolean.class);
    }

    /**
     * 是否展示 pageSize 切换器，当 total 大于 50 时默认为 true
     *
     * @param showSizeChanger 默认值：-
     **/
    public Pagination setShowSizeChanger(Boolean showSizeChanger) {
        setState("showSizeChanger", showSizeChanger);
        return this;
    }


    /**
     * 是否显示原生 tooltip 页码提示
     **/
    public Boolean getShowTitle() {
        return getState("showTitle", Boolean.class);
    }

    /**
     * 是否显示原生 tooltip 页码提示
     *
     * @param showTitle 默认值：true
     **/
    public Pagination setShowTitle(Boolean showTitle) {
        setState("showTitle", showTitle);
        return this;
    }


    /**
     * 用于显示数据总量和当前数据顺序
     **/
    public String getShowTotal() {
        return getState("showTotal", String.class);
    }

    /**
     * 用于显示数据总量和当前数据顺序
     *
     * @param showTotal 默认值：-
     **/
    public Pagination setShowTotal(String showTotal) {
        setState("showTotal", showTotal);
        return this;
    }


    /**
     * 当添加该属性时，显示为简单分页
     **/
    public Boolean getSimple() {
        return getState("simple", Boolean.class);
    }

    /**
     * 当添加该属性时，显示为简单分页
     *
     * @param simple 默认值：-
     **/
    public Pagination setSimple(Boolean simple) {
        setState("simple", simple);
        return this;
    }


    /**
     * 当为 small 时，是小尺寸分页
     **/
    public PaginationSize getSize() {
        return getState(STATE_SIZE, PaginationSize.class);
    }

    /**
     * 当为 small 时，是小尺寸分页
     *
     * @param size 默认值：default
     **/
    public Pagination setSize(PaginationSize size) {
        setState(STATE_SIZE, size);
        return this;
    }


    /**
     * 数据总数
     **/
    public Double getTotal() {
        return getState("total", Double.class);
    }

    /**
     * 数据总数
     *
     * @param total 默认值：0
     **/
    public Pagination setTotal(Number total) {
        setState("total", total);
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
    public Pagination addChangeListener(ComponentEventListener<PaginationChangeEvent> listener) {
        super.addListener(PaginationChangeEvent.class, listener);
        return this;
    }


}