package com.muyun.vaadin.antd.table;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.table.enums.TableLayout;
import com.muyun.vaadin.antd.table.enums.TableSize;
import com.muyun.vaadin.antd.table.event.TableChangeEvent;
import com.muyun.vaadin.antd.table.props.TableColumn;
import com.muyun.vaadin.antd.table.props.TablePagination;
import com.muyun.vaadin.antd.table.props.TableRowSelection;
import com.muyun.vaadin.antd.table.props.TableScroll;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Table
 *
 * @author muyun
 **/
@JsModule("./antd/table/table.tsx")
@Tag("antd-table")
public class Table extends BaseAntdComponent<Table> {


    private static final String STATE_COLUMNS = "columns";

    public Table() {
        addStateChangeListener(STATE_PAGINATION, Object.class, p -> {
        });
    }

    /**
     * 是否展示外边框和列边框
     **/
    public Boolean getBordered() {
        return getState("bordered", Boolean.class);
    }

    /**
     * 是否展示外边框和列边框
     *
     * @param bordered 默认值：false
     **/
    public Table setBordered(Boolean bordered) {
        setState("bordered", bordered);
        return this;
    }

    /**
     * 表格列的配置描述，具体项见下表
     **/
    public String getColumns() {
        return getState(STATE_COLUMNS, String.class);
    }

    /**
     * 表格列的配置描述，具体项见下表
     *
     * @param columns 默认值：-
     **/
    public Table setColumns(Collection<TableColumn> columns) {
        setState(STATE_COLUMNS, columns);
        return this;
    }

    public Table setColumns(TableColumn... columns) {
        setState(STATE_COLUMNS, columns);
        return this;
    }


    /**
     * 覆盖默认的 table 元素
     **/
    public String getComponents() {
        return getState("components", String.class);
    }

    /**
     * 覆盖默认的 table 元素
     *
     * @param components 默认值：-
     **/
    public Table setComponents(String components) {
        setState("components", components);
        return this;
    }

    /**
     * 数据数组
     **/
    public String getDataSource() {
        return getState(STATE_DATA_SOURCE, String.class);
    }

    /**
     * 数据数组
     *
     * @param dataSource 默认值：-
     **/
    public Table setDataSource(Object dataSource) {
        setState(STATE_DATA_SOURCE, dataSource);
        return this;
    }

    /**
     * 配置展开属性
     **/
    public String getExpandable() {
        return getState("expandable", String.class);
    }

    /**
     * 配置展开属性
     *
     * @param expandable 默认值：-
     **/
    public Table setExpandable(String expandable) {
        setState("expandable", expandable);
        return this;
    }

    /**
     * 表格尾部
     **/
    public String getFooter() {
        return getState("footer", String.class);
    }

    /**
     * 表格尾部
     *
     * @param footer 默认值：-
     **/
    public Table setFooter(String footer) {
        setState("footer", footer);
        return this;
    }

    /**
     * 设置表格内各类浮层的渲染节点，如筛选菜单
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 设置表格内各类浮层的渲染节点，如筛选菜单
     *
     * @param getPopupContainer 默认值：() => TableHtmlElement
     **/
    public Table setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return this;
    }

    /**
     * 页面是否加载中
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 页面是否加载中
     *
     * @param loading 默认值：false
     **/
    public Table setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return this;
    }


    /**
     * 默认文案设置，目前包括排序、过滤、空数据文案
     *
     * @param locale 默认值：默认值
     **/
    public Table setLocale(String locale) {
        setState("locale", locale);
        return this;
    }

    /**
     * 分页器，参考配置项或 pagination 文档，设为 false 时不展示和进行分页
     **/
    public TablePagination getPagination() {
        return getState(STATE_PAGINATION, TablePagination.class);
    }

    /**
     * 分页器，参考配置项或 pagination 文档，设为 false 时不展示和进行分页
     *
     * @param pagination 默认值：-
     **/
    public Table setPagination(TablePagination pagination) {
        setState(STATE_PAGINATION, pagination);
        return this;
    }

    /**
     * 设为 false 时不展示和进行分页
     **/
    public Table setPagination(Boolean hasPagination) {
        setState(STATE_PAGINATION, hasPagination);
        return this;
    }

    /**
     * 表格行的类名
     **/
    public String getRowClassName() {
        return getState("rowClassName", String.class);
    }

    /**
     * 表格行的类名
     *
     * @param rowClassName 默认值：-
     **/
    public Table setRowClassName(String rowClassName) {
        setState("rowClassName", rowClassName);
        return this;
    }

    /**
     * 表格行 key 的取值，可以是字符串或一个函数
     **/
    public String getRowKey() {
        return getState("rowKey", String.class);
    }

    /**
     * 表格行 key 的取值，可以是字符串或一个函数
     *
     * @param rowKey 默认值：key
     **/
    public Table setRowKey(String rowKey) {
        setState("rowKey", rowKey);
        return this;
    }

    /**
     * 表格行是否可选择，配置项
     **/
    public TableRowSelection getRowSelection() {
        return getState("rowSelection", TableRowSelection.class);
    }

    /**
     * 表格行是否可选择，配置项
     *
     * @param rowSelection 默认值：-
     **/
    public Table setRowSelection(TableRowSelection rowSelection) {
        setState("rowSelection", rowSelection);
        return this;
    }

    /**
     * 表格行是否开启 hover 交互
     **/
    public Boolean getRowHoverable() {
        return getState("rowHoverable", Boolean.class);
    }

    /**
     * 表格行是否开启 hover 交互
     *
     * @param rowHoverable 默认值：true
     **/
    public Table setRowHoverable(Boolean rowHoverable) {
        setState("rowHoverable", rowHoverable);
        return this;
    }

    /**
     * 表格是否可滚动，也可以指定滚动区域的宽、高，配置项
     **/
    public TableScroll getScroll() {
        return getState("scroll", TableScroll.class);
    }

    /**
     * 表格是否可滚动，也可以指定滚动区域的宽、高，配置项
     *
     * @param scroll 默认值：-
     **/
    public Table setScroll(TableScroll scroll) {
        setState("scroll", scroll);
        return this;
    }

    /**
     * 是否显示表头
     **/
    public Boolean getShowHeader() {
        return getState("showHeader", Boolean.class);
    }

    /**
     * 是否显示表头
     *
     * @param showHeader 默认值：true
     **/
    public Table setShowHeader(Boolean showHeader) {
        setState("showHeader", showHeader);
        return this;
    }

    /**
     * 表头是否显示下一次排序的 tooltip 提示。当参数类型为对象时，将被设置为 Tooltip 的属性
     **/
    public Boolean getShowSorterTooltip() {
        return getState("showSorterTooltip", Boolean.class);
    }

    /**
     * 表头是否显示下一次排序的 tooltip 提示。当参数类型为对象时，将被设置为 Tooltip 的属性
     *
     * @param showSorterTooltip 默认值：{ target: 'full-header' }
     **/
    public Table setShowSorterTooltip(Boolean showSorterTooltip) {
        setState("showSorterTooltip", showSorterTooltip);
        return this;
    }

    /**
     * 表格大小
     **/
    public TableSize getSize() {
        return getState(STATE_SIZE, TableSize.class);
    }

    /**
     * 表格大小
     *
     * @param size 默认值：large
     **/
    public Table setSize(TableSize size) {
        setState(STATE_SIZE, size);
        return this;
    }

    /**
     * 支持的排序方式，取值为 ascend descend
     **/
    public String getSortDirections() {
        return getState("sortDirections", String.class);
    }

    /**
     * 支持的排序方式，取值为 ascend descend
     *
     * @param sortDirections 默认值：[ascend, descend]
     **/
    public Table setSortDirections(String sortDirections) {
        setState("sortDirections", sortDirections);
        return this;
    }

    /**
     * 设置粘性头部和滚动条
     **/
    public Boolean getSticky() {
        return getState("sticky", Boolean.class);
    }

    /**
     * 设置粘性头部和滚动条
     *
     * @param sticky 默认值：-
     **/
    public Table setSticky(Boolean sticky) {
        setState("sticky", sticky);
        return this;
    }

    /**
     * 总结栏
     **/
    public String getSummary() {
        return getState("summary", String.class);
    }

    /**
     * 总结栏
     *
     * @param summary 默认值：-
     **/
    public Table setSummary(String summary) {
        setState("summary", summary);
        return this;
    }

    /**
     * 表格元素的 table-layout 属性，设为 fixed 表示内容不会影响列的布局
     **/
    public TableLayout getTableLayout() {
        return getState("tableLayout", TableLayout.class);
    }

    /**
     * 表格元素的 table-layout 属性，设为 fixed 表示内容不会影响列的布局
     *
     * @param tableLayout 默认值：固定表头/列或使用了 column.ellipsis 时，默认值为 fixed
     **/
    public Table setTableLayout(TableLayout tableLayout) {
        setState("tableLayout", tableLayout);
        return this;
    }

    /**
     * 表格标题
     **/
    public String getTitle() {
        return getState(STATE_TITLE, String.class);
    }

    /**
     * 表格标题
     *
     * @param title 默认值：-
     **/
    public Table setTitle(String title) {
        setState(STATE_TITLE, title);
        return this;
    }

    /**
     * 支持虚拟列表
     **/
    public Boolean getVirtual() {
        return getState("virtual", Boolean.class);
    }

    /**
     * 支持虚拟列表
     *
     * @param virtual 默认值：-
     **/
    public Table setVirtual(Boolean virtual) {
        setState("virtual", virtual);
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
    public Table addChangeListener(ComponentEventListener<TableChangeEvent> listener) {
        super.addListener(TableChangeEvent.class, listener);
        return this;
    }


}