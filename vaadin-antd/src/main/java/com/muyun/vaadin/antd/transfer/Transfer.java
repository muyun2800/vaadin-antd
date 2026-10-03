package com.muyun.vaadin.antd.transfer;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.transfer.event.TransferChangeEvent;
import com.muyun.vaadin.antd.transfer.event.TransferScrollEvent;
import com.muyun.vaadin.antd.transfer.event.TransferSearchEvent;
import com.muyun.vaadin.antd.transfer.event.TransferSelectChangeEvent;
import com.muyun.vaadin.antd.transfer.props.TransferItem;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Arrays;
import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Transfer
 *
 * @author muyun
 **/
@JsModule("./antd/transfer/transfer.tsx")
@Tag("antd-transfer")
public class Transfer extends BaseAntdComponent<Transfer> {

    public Transfer() {
        // nop
    }


    /**
     * 数据源，其中的数据将会被渲染到左边一栏中，targetKeys 中指定的除外
     **/
    public String getDataSource() {
        return getState(STATE_DATA_SOURCE, String.class);
    }

    /**
     * 数据源，其中的数据将会被渲染到左边一栏中，targetKeys 中指定的除外
     *
     * @param dataSource 默认值：[]
     **/
    public Transfer setDataSource(Collection<TransferItem> dataSource) {
        setState(STATE_DATA_SOURCE, dataSource);
        return this;
    }


    /**
     * 是否禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 是否禁用
     *
     * @param disabled 默认值：false
     **/
    public Transfer setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 自定义下拉菜单图标
     **/
    public String getSelectionsIcon() {
        return getState("selectionsIcon", String.class);
    }

    /**
     * 自定义下拉菜单图标
     *
     * @param selectionsIcon 默认值：
     **/
    public Transfer setSelectionsIcon(String selectionsIcon) {
        setState("selectionsIcon", selectionsIcon);
        return this;
    }


    /**
     * 根据搜索内容进行筛选，接收 inputValue option direction 三个参数，(direction 自5.9.0+支持)，当 option 符合筛选条件时，应返回 true，反之则返回 false
     **/
    public Boolean getFilterOption() {
        return getState("filterOption", Boolean.class);
    }

    /**
     * 根据搜索内容进行筛选，接收 inputValue option direction 三个参数，(direction 自5.9.0+支持)，当 option 符合筛选条件时，应返回 true，反之则返回 false
     *
     * @param filterOption 默认值：-
     **/
    public Transfer setFilterOption(Boolean filterOption) {
        setState("filterOption", filterOption);
        return this;
    }


    /**
     * 底部渲染函数
     **/
    public String getFooter() {
        return getState("footer", String.class);
    }

    /**
     * 底部渲染函数
     *
     * @param footer 默认值：-
     **/
    public Transfer setFooter(String footer) {
        setState("footer", footer);
        return this;
    }


    /**
     * 两个穿梭框的自定义样式
     **/
    public String getListStyle() {
        return getState("listStyle", String.class);
    }

    /**
     * 两个穿梭框的自定义样式
     *
     * @param listStyle 默认值：-
     **/
    public Transfer setListStyle(String listStyle) {
        setState("listStyle", listStyle);
        return this;
    }


    /**
     * 各种语言
     *
     * @param locale 默认值：{ itemUnit: 项, itemsUnit: 项, searchPlaceholder: 请输入搜索内容 }
     **/
    public Transfer setLocale(String locale) {
        setState("locale", locale);
        return this;
    }


    /**
     * 操作文案集合，顺序从上至下
     **/
    public String getOperations() {
        return getState("operations", String.class);
    }

    /**
     * 操作文案集合，顺序从上至下
     *
     * @param operations 默认值：[>, <]
     **/
    public Transfer setOperations(String operations) {
        setState("operations", operations);
        return this;
    }


    /**
     * 操作栏的自定义样式
     **/
    public ReactStyle getOperationStyle() {
        return getState("operationStyle", ReactStyle.class);
    }

    /**
     * 操作栏的自定义样式
     *
     * @param operationStyle 默认值：-
     **/
    public Transfer setOperationStyle(ReactStyle operationStyle) {
        setState("operationStyle", operationStyle);
        return this;
    }


    /**
     * 使用分页样式，自定义渲染列表下无效
     **/
    public Boolean getPagination() {
        return getState(STATE_PAGINATION, Boolean.class);
    }

    /**
     * 使用分页样式，自定义渲染列表下无效
     *
     * @param pagination 默认值：false
     **/
    public Transfer setPagination(Boolean pagination) {
        setState(STATE_PAGINATION, pagination);
        return this;
    }


    /**
     * 每行数据渲染函数，该函数的入参为 dataSource 中的项，返回值为 ReactElement。或者返回一个普通对象，其中 label 字段为 ReactElement，value 字段为 title
     **/
    public String getRender() {
        return getState("render", String.class);
    }

    /**
     * 每行数据渲染函数，该函数的入参为 dataSource 中的项，返回值为 ReactElement。或者返回一个普通对象，其中 label 字段为 ReactElement，value 字段为 title
     *
     * @param render 默认值：-
     **/
    public Transfer setRender(String render) {
        setState("render2", render);
        return this;
    }


    /**
     * 自定义顶部多选框标题的集合
     **/
    public Double getSelectAllLabels() {
        return getState("selectAllLabels", Double.class);
    }

    /**
     * 自定义顶部多选框标题的集合
     *
     * @param selectAllLabels 默认值：-
     **/
    public Transfer setSelectAllLabels(Number selectAllLabels) {
        setState("selectAllLabels", selectAllLabels);
        return this;
    }


    /**
     * 设置哪些项应该被选中
     **/
    public Double getSelectedKeys() {
        return getState("selectedKeys", Double.class);
    }

    /**
     * 设置哪些项应该被选中
     *
     * @param selectedKeys 默认值：[]
     **/
    public Transfer setSelectedKeys(Number selectedKeys) {
        setState("selectedKeys", selectedKeys);
        return this;
    }


    /**
     * 是否显示搜索框，或可对两侧搜索框进行配置
     **/
    public Boolean getShowSearch() {
        return getState("showSearch", Boolean.class);
    }

    /**
     * 是否显示搜索框，或可对两侧搜索框进行配置
     *
     * @param showSearch 默认值：false
     **/
    public Transfer setShowSearch(Boolean showSearch) {
        setState("showSearch", showSearch);
        return this;
    }


    /**
     * 展示为单向样式。默认值：FALSE
     *
     * @return
     */
    public Boolean getOneWay() {
        return getState("oneWay", Boolean.class);
    }


    /**
     * 展示为单向样式。默认值：FALSE
     *
     * @param oneWay
     * @return
     */
    public Transfer setOneWay(Boolean oneWay) {
        setState("oneWay", oneWay);
        return this;
    }


    /**
     * 是否展示全选勾选框
     **/
    public Boolean getShowSelectAll() {
        return getState("showSelectAll", Boolean.class);
    }

    /**
     * 是否展示全选勾选框
     *
     * @param showSelectAll 默认值：true
     **/
    public Transfer setShowSelectAll(Boolean showSelectAll) {
        setState("showSelectAll", showSelectAll);
        return this;
    }


    /**
     * 设置校验状态
     **/
    public InputStatus getStatus() {
        return getState(STATE_STATUS, InputStatus.class);
    }

    /**
     * 设置校验状态
     *
     * @param status 默认值：-
     **/
    public Transfer setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return this;
    }


    /**
     * 显示在右侧框数据的 key 集合
     **/
    public Double getTargetKeys() {
        return getState("targetKeys", Double.class);
    }


    /**
     * 显示在右侧框数据的 key 集合
     *
     * @param targetKeys 默认值：[]
     **/
    public Transfer setTargetKeys(Collection<String> targetKeys) {
        setState("targetKeys", targetKeys);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Transfer setHasTitles(boolean hasTitles) {
        setState("hasTitles", hasTitles);
        return this;
    }

    /**
     *
     **/
    public String getTitles() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public Transfer setTitles(String titlesText) {
        setHasTitles(true);
        Element titlesWrapper = getContentElement("titlesWrapper");
        titlesWrapper.setText(titlesText);
        return this;
    }

    /**
     *
     **/
    public Transfer setTitles(Component titles) {
        Element titlesWrapper = getContentElement("titlesWrapper");
        if (titles == null) {
            setHasTitles(false);
            titlesWrapper.removeAllChildren();
        } else {
            setHasTitles(true);
            titlesWrapper.removeAllChildren();
            titlesWrapper.appendChild(titles.getElement());
        }
        return this;
    }

    /**
     *
     **/
    public Transfer setTitles(Collection<String> titleList) {
        setState("titleList", titleList);
        return this;
    }

    /**
     *
     **/
    public Transfer setTitles(String... titles) {
        return setTitles(Arrays.asList(titles));
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************


    /**
     * @param listener
     */
    public Transfer addChangeListener(ComponentEventListener<TransferChangeEvent> listener) {
        super.addListener(TransferChangeEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Transfer addScrollListener(ComponentEventListener<TransferScrollEvent> listener) {
        super.addListener(TransferScrollEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Transfer addSearchListener(ComponentEventListener<TransferSearchEvent> listener) {
        super.addListener(TransferSearchEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Transfer addSelectChangeListener(ComponentEventListener<TransferSelectChangeEvent> listener) {
        super.addListener(TransferSelectChangeEvent.class, listener);
        return this;
    }


}