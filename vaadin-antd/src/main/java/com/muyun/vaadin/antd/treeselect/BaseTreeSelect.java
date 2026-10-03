package com.muyun.vaadin.antd.treeselect;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.treeselect.enums.SelectPlacement;
import com.muyun.vaadin.antd.treeselect.event.*;
import com.muyun.vaadin.antd.treeselect.props.TreeSelectItem;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * TreeSelect
 *
 * @author muyun
 **/

@JsModule("./antd/treeselect/tree-select.tsx")
@Tag("antd-tree-select")
public class BaseTreeSelect<T extends BaseTreeSelect<T>> extends BaseAntdComponent<T> {


//    protected Class<T> valueType;
//
//
//    public BaseTreeSelect(Class<T> valueType) {
//        this.valueType = Objects.requireNonNull(valueType);
//
//        // 注册状态监听器
//        addStateChangeListener(STATE_VALUE, Object.class, p -> {
//        });
//    }


    /**
     * 自定义清除按钮
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 自定义清除按钮
     *
     * @param allowClear 默认值：false
     **/
    public T setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return (T) this;
    }


    /**
     * 当多选模式下值被选择，自动清空搜索框
     **/
    public Boolean getAutoClearSearchValue() {
        return getState("autoClearSearchValue", Boolean.class);
    }

    /**
     * 当多选模式下值被选择，自动清空搜索框
     *
     * @param autoClearSearchValue 默认值：true
     **/
    public T setAutoClearSearchValue(Boolean autoClearSearchValue) {
        setState("autoClearSearchValue", autoClearSearchValue);
        return (T) this;
    }


    /**
     * 是否默认展开下拉菜单
     **/
    public Boolean getDefaultOpen() {
        return getState("defaultOpen", Boolean.class);
    }

    /**
     * 是否默认展开下拉菜单
     *
     * @param defaultOpen 默认值：-
     **/
    public T setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
        return (T) this;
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
    public T setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return (T) this;
    }


    /**
     * 下拉菜单和选择器同宽。默认将设置 min-width，当值小于选择框宽度时会被忽略。false 时会关闭虚拟滚动
     **/
    public Boolean getPopupMatchSelectWidth() {
        return getState("popupMatchSelectWidth", Boolean.class);
    }

    /**
     * 下拉菜单和选择器同宽。默认将设置 min-width，当值小于选择框宽度时会被忽略。false 时会关闭虚拟滚动
     *
     * @param popupMatchSelectWidth 默认值：true
     **/
    public T setPopupMatchSelectWidth(Boolean popupMatchSelectWidth) {
        setState("popupMatchSelectWidth", popupMatchSelectWidth);
        return (T) this;
    }


    /**
     * 自定义下拉框内容
     **/
    public String getPopupRender() {
        return getState("popupRender", String.class);
    }

    /**
     * 自定义下拉框内容
     *
     * @param popupRender 默认值：-
     **/
    public T setPopupRender(String popupRender) {
        setState("popupRender", popupRender);
        return (T) this;
    }


    /**
     * 自定义节点 label、value、children 的字段
     **/
    public String getFieldNames() {
        return getState("fieldNames", String.class);
    }

    /**
     * 自定义节点 label、value、children 的字段
     *
     * @param fieldNames 默认值：{ label: label, value: value, children: children }
     **/
    public T setFieldNames(String fieldNames) {
        setState("fieldNames", fieldNames);
        return (T) this;
    }


    /**
     * 是否根据输入项进行筛选，默认用 treeNodeFilterProp 的值作为要筛选的 TreeNode 的属性值
     **/
    public Boolean getFilterTreeNode() {
        return getState("filterTreeNode", Boolean.class);
    }

    /**
     * 是否根据输入项进行筛选，默认用 treeNodeFilterProp 的值作为要筛选的 TreeNode 的属性值
     *
     * @param filterTreeNode 默认值：function
     **/
    public T setFilterTreeNode(Boolean filterTreeNode) {
        setState("filterTreeNode", filterTreeNode);
        return (T) this;
    }


    /**
     * 菜单渲染父节点。默认渲染到 body 上，如果你遇到菜单滚动定位问题，试试修改为滚动的区域，并相对其定位。示例
     **/
    public String getGetPopupContainer() {
        return getState("getPopupContainer", String.class);
    }

    /**
     * 菜单渲染父节点。默认渲染到 body 上，如果你遇到菜单滚动定位问题，试试修改为滚动的区域，并相对其定位。示例
     *
     * @param getPopupContainer 默认值：() => document.body
     **/
    public T setGetPopupContainer(String getPopupContainer) {
        setState("getPopupContainer", getPopupContainer);
        return (T) this;
    }


    /**
     * 是否把每个选项的 label 包装到 value 中，会把 value 类型从 string 变为 {value: string, label: ReactNode, halfChecked(treeCheckStrictly 时有效): string[] } 的格式
     **/
    public Boolean getLabelInValue() {
        return getState("labelInValue", Boolean.class);
    }

    /**
     * 是否把每个选项的 label 包装到 value 中，会把 value 类型从 string 变为 {value: string, label: ReactNode, halfChecked(treeCheckStrictly 时有效): string[] } 的格式
     *
     * @param labelInValue 默认值：false
     **/
    public T setLabelInValue(Boolean labelInValue) {
        setState("labelInValue", labelInValue);
        return (T) this;
    }


    /**
     * 设置弹窗滚动高度
     **/
    public Double getListHeight() {
        return getState("listHeight", Double.class);
    }

    /**
     * 设置弹窗滚动高度
     *
     * @param listHeight 默认值：256
     **/
    public T setListHeight(Number listHeight) {
        setState("listHeight", listHeight);
        return (T) this;
    }


    /**
     * 异步加载数据。在过滤时不会调用以防止网络堵塞，可参考 FAQ 获得更多内容
     **/
    public String getLoadData() {
        return getState("loadData", String.class);
    }

    /**
     * 异步加载数据。在过滤时不会调用以防止网络堵塞，可参考 FAQ 获得更多内容
     *
     * @param loadData 默认值：-
     **/
    public T setLoadData(String loadData) {
        setState("loadData", loadData);
        return (T) this;
    }


    /**
     * 指定可选中的最多 items 数量，仅在 multiple=true 时生效。如果此时 (showCheckedStrategy = 'SHOW_ALL' 且未开启 treeCheckStrictly)，或使用 showCheckedStrategy = 'SHOW_PARENT'，则maxCount无效。
     **/
    public Double getMaxCount() {
        return getState("maxCount", Double.class);
    }

    /**
     * 指定可选中的最多 items 数量，仅在 multiple=true 时生效。如果此时 (showCheckedStrategy = 'SHOW_ALL' 且未开启 treeCheckStrictly)，或使用 showCheckedStrategy = 'SHOW_PARENT'，则maxCount无效。
     *
     * @param maxCount 默认值：-
     **/
    public T setMaxCount(Number maxCount) {
        setState("maxCount", maxCount);
        return (T) this;
    }


    /**
     * 最多显示多少个 tag，响应式模式会对性能产生损耗
     **/
    public Double getMaxTagCount() {
        return getState("maxTagCount", Double.class);
    }

    /**
     * 最多显示多少个 tag，响应式模式会对性能产生损耗
     *
     * @param maxTagCount 默认值：-
     **/
    public T setMaxTagCount(Number maxTagCount) {
        setState("maxTagCount", maxTagCount);
        return (T) this;
    }


    /**
     * 最大显示的 tag 文本长度
     **/
    public Double getMaxTagTextLength() {
        return getState("maxTagTextLength", Double.class);
    }

    /**
     * 最大显示的 tag 文本长度
     *
     * @param maxTagTextLength 默认值：-
     **/
    public T setMaxTagTextLength(Number maxTagTextLength) {
        setState("maxTagTextLength", maxTagTextLength);
        return (T) this;
    }


//    /**
//     * 支持多选（当设置 treeCheckable 时自动变为 true）
//     **/
//    protected Boolean getMultiple() {
//        return getState(STATE_MULTIPLE, Boolean.class);
//    }
//
//    /**
//     * 支持多选（当设置 treeCheckable 时自动变为 true）
//     *
//     * @param multiple 默认值：false
//     **/
//    protected TreeSelect<T> setMultiple(Boolean multiple) {
//        setState(STATE_MULTIPLE, multiple);
//        return (T)this;
//    }


    /**
     * 是否展开下拉菜单
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 是否展开下拉菜单
     *
     * @param open 默认值：-
     **/
    public T setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return (T) this;
    }


    /**
     * 选择框默认文字
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 选择框默认文字
     *
     * @param placeholder 默认值：-
     **/
    public T setPlaceholder(String placeholder) {
        setState(STATE_PLACEHOLDER, placeholder);
        return (T) this;
    }


    /**
     * 选择框弹出的位置
     **/
    public SelectPlacement getPlacement() {
        return getState(STATE_PLACEMENT, SelectPlacement.class);
    }

    /**
     * 选择框弹出的位置
     *
     * @param placement 默认值：bottomLeft
     **/
    public T setPlacement(SelectPlacement placement) {
        setState(STATE_PLACEMENT, placement);
        return (T) this;
    }


    /**
     * 搜索框的值，可以通过 onSearch 获取用户输入
     **/
    public String getSearchValue() {
        return getState("searchValue", String.class);
    }

    /**
     * 搜索框的值，可以通过 onSearch 获取用户输入
     *
     * @param searchValue 默认值：-
     **/
    public T setSearchValue(String searchValue) {
        setState("searchValue", searchValue);
        return (T) this;
    }


    /**
     * 配置 treeCheckable 时，定义选中项回填的方式。TreeSelect.SHOW_ALL: 显示所有选中节点(包括父节点)。TreeSelect.SHOW_PARENT: 只显示父节点(当父节点下所有子节点都选中时)。 默认只显示子节点
     **/
    public String getShowCheckedStrategy() {
        return getState("showCheckedStrategy", String.class);
    }

    /**
     * 配置 treeCheckable 时，定义选中项回填的方式。TreeSelect.SHOW_ALL: 显示所有选中节点(包括父节点)。TreeSelect.SHOW_PARENT: 只显示父节点(当父节点下所有子节点都选中时)。 默认只显示子节点
     *
     * @param showCheckedStrategy 默认值：TreeSelect.SHOW_CHILD
     **/
    public T setShowCheckedStrategy(String showCheckedStrategy) {
        setState("showCheckedStrategy", showCheckedStrategy);
        return (T) this;
    }


    /**
     * 是否支持搜索框
     **/
    public Boolean getShowSearch() {
        return getState("showSearch", Boolean.class);
    }

    /**
     * 是否支持搜索框
     *
     * @param showSearch 默认值：单选：false 。 多选：true
     **/
    public T setShowSearch(Boolean showSearch) {
        setState("showSearch", showSearch);
        return (T) this;
    }


    /**
     * 选择框大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 选择框大小
     *
     * @param size 默认值：-
     **/
    public T setSize(SizeType size) {
        setState(STATE_SIZE, size);
        return (T) this;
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
    public T setStatus(InputStatus status) {
        setState(STATE_STATUS, status);
        return (T) this;
    }


    /**
     * 自定义 tag 内容，多选时生效
     **/
    public String getTagRender() {
        return getState("tagRender", String.class);
    }

    /**
     * 自定义 tag 内容，多选时生效
     *
     * @param tagRender 默认值：-
     **/
    public T setTagRender(String tagRender) {
        setState("tagRender", tagRender);
        return (T) this;
    }


    /**
     * 显示 Checkbox
     **/
    public Boolean getTreeCheckable() {
        return getState("treeCheckable", Boolean.class);
    }

    /**
     * 显示 Checkbox
     *
     * @param treeCheckable 默认值：false
     **/
    public T setTreeCheckable(Boolean treeCheckable) {
        setState("treeCheckable", treeCheckable);
        return (T) this;
    }


    /**
     * checkable 状态下节点选择完全受控（父子节点选中状态不再关联），会使得 labelInValue 强制为 true
     **/
    public Boolean getTreeCheckStrictly() {
        return getState("treeCheckStrictly", Boolean.class);
    }

    /**
     * checkable 状态下节点选择完全受控（父子节点选中状态不再关联），会使得 labelInValue 强制为 true
     *
     * @param treeCheckStrictly 默认值：false
     **/
    public T setTreeCheckStrictly(Boolean treeCheckStrictly) {
        setState("treeCheckStrictly", treeCheckStrictly);
        return (T) this;
    }


    /**
     * treeNodes 数据，如果设置则不需要手动构造 TreeNode 节点（value 在整个树范围内唯一）
     **/
    public String getTreeData() {
        return getState("treeData", String.class);
    }


    /**
     * treeNodes 数据，如果设置则不需要手动构造 TreeNode 节点（value 在整个树范围内唯一）
     *
     * @param treeData 默认值：[]
     **/
    public T setTreeData(Collection<? extends TreeSelectItem<?>> treeData) {
        setState("treeData", treeData);
        return (T) this;
    }


    /**
     * 使用简单格式的 treeData，具体设置参考可设置的类型 (此时 treeData 应变为这样的数据结构: [{id:1, pId:0, value:'1', title:"test1",...},...]， pId 是父节点的 id)
     **/
    public Boolean getTreeDataSimpleMode() {
        return getState("treeDataSimpleMode", Boolean.class);
    }

    /**
     * 使用简单格式的 treeData，具体设置参考可设置的类型 (此时 treeData 应变为这样的数据结构: [{id:1, pId:0, value:'1', title:"test1",...},...]， pId 是父节点的 id)
     *
     * @param treeDataSimpleMode 默认值：false
     **/
    public T setTreeDataSimpleMode(Boolean treeDataSimpleMode) {
        setState("treeDataSimpleMode", treeDataSimpleMode);
        return (T) this;
    }


    /**
     * 自定义渲染节点
     **/
    public String getTreeTitleRender() {
        return getState("treeTitleRender", String.class);
    }

    /**
     * 自定义渲染节点
     *
     * @param treeTitleRender 默认值：-
     **/
    public T setTreeTitleRender(String treeTitleRender) {
        setState("treeTitleRender", treeTitleRender);
        return (T) this;
    }


    /**
     * 默认展开所有树节点
     **/
    public Boolean getTreeDefaultExpandAll() {
        return getState("treeDefaultExpandAll", Boolean.class);
    }

    /**
     * 默认展开所有树节点
     *
     * @param treeDefaultExpandAll 默认值：false
     **/
    public T setTreeDefaultExpandAll(Boolean treeDefaultExpandAll) {
        setState("treeDefaultExpandAll", treeDefaultExpandAll);
        return (T) this;
    }


    /**
     * 默认展开的树节点
     **/
    public String getTreeDefaultExpandedKeys() {
        return getState("treeDefaultExpandedKeys", String.class);
    }

    /**
     * 默认展开的树节点
     *
     * @param treeDefaultExpandedKeys 默认值：-
     **/
    public T setTreeDefaultExpandedKeys(String treeDefaultExpandedKeys) {
        setState("treeDefaultExpandedKeys", treeDefaultExpandedKeys);
        return (T) this;
    }


    /**
     * 点击节点 title 时的展开逻辑，可选：false | click | doubleClick
     **/
    public Boolean getTreeExpandAction() {
        return getState("treeExpandAction", Boolean.class);
    }

    /**
     * 点击节点 title 时的展开逻辑，可选：false | click | doubleClick
     *
     * @param treeExpandAction 默认值：false
     **/
    public T setTreeExpandAction(Boolean treeExpandAction) {
        setState("treeExpandAction", treeExpandAction);
        return (T) this;
    }


    /**
     * 设置展开的树节点
     **/
    public String getTreeExpandedKeys() {
        return getState("treeExpandedKeys", String.class);
    }

    /**
     * 设置展开的树节点
     *
     * @param treeExpandedKeys 默认值：-
     **/
    public T setTreeExpandedKeys(String treeExpandedKeys) {
        setState("treeExpandedKeys", treeExpandedKeys);
        return (T) this;
    }


    /**
     * 是否展示 TreeNode title 前的图标，没有默认样式，如设置为 true，需要自行定义图标相关样式
     **/
    public Boolean getTreeIcon() {
        return getState("treeIcon", Boolean.class);
    }

    /**
     * 是否展示 TreeNode title 前的图标，没有默认样式，如设置为 true，需要自行定义图标相关样式
     *
     * @param treeIcon 默认值：false
     **/
    public T setTreeIcon(Boolean treeIcon) {
        setState("treeIcon", treeIcon);
        return (T) this;
    }


    /**
     * 是否展示线条样式，请参考 Tree - showLine
     **/
    public Boolean getTreeLine() {
        return getState("treeLine", Boolean.class);
    }

    /**
     * 是否展示线条样式，请参考 Tree - showLine
     *
     * @param treeLine 默认值：false
     **/
    public T setTreeLine(Boolean treeLine) {
        setState("treeLine", treeLine);
        return (T) this;
    }


    /**
     * （受控）已经加载的节点，需要配合 loadData 使用
     **/
    public String getTreeLoadedKeys() {
        return getState("treeLoadedKeys", String.class);
    }

    /**
     * （受控）已经加载的节点，需要配合 loadData 使用
     *
     * @param treeLoadedKeys 默认值：[]
     **/
    public T setTreeLoadedKeys(String treeLoadedKeys) {
        setState("treeLoadedKeys", treeLoadedKeys);
        return (T) this;
    }


    /**
     * 输入项过滤对应的 treeNode 属性
     **/
    public String getTreeNodeFilterProp() {
        return getState("treeNodeFilterProp", String.class);
    }

    /**
     * 输入项过滤对应的 treeNode 属性
     *
     * @param treeNodeFilterProp 默认值：value
     **/
    public T setTreeNodeFilterProp(String treeNodeFilterProp) {
        setState("treeNodeFilterProp", treeNodeFilterProp);
        return (T) this;
    }


    /**
     * 作为显示的 prop 设置
     **/
    public String getTreeNodeLabelProp() {
        return getState("treeNodeLabelProp", String.class);
    }

    /**
     * 作为显示的 prop 设置
     *
     * @param treeNodeLabelProp 默认值：title
     **/
    public T setTreeNodeLabelProp(String treeNodeLabelProp) {
        setState("treeNodeLabelProp", treeNodeLabelProp);
        return (T) this;
    }


    /**
     * 形态变体
     **/
    public Variant getVariant() {
        return getState(STATE_VARIANT, Variant.class);
    }

    /**
     * 形态变体
     *
     * @param variant 默认值：outlined
     **/
    public T setVariant(Variant variant) {
        setState(STATE_VARIANT, variant);
        return (T) this;
    }


    /**
     * 设置 false 时关闭虚拟滚动
     **/
    public Boolean getVirtual() {
        return getState("virtual", Boolean.class);
    }

    /**
     * 设置 false 时关闭虚拟滚动
     *
     * @param virtual 默认值：true
     **/
    public T setVirtual(Boolean virtual) {
        setState("virtual", virtual);
        return (T) this;
    }


//
//    /**
//     * 指定默认选中的条目
//     **/
//    public T getDefaultValue() {
//        return (T) getState(STATE_DEFAULT_VALUE, Object.class);
//    }
//
//    /**
//     * 指定默认选中的条目
//     *
//     * @param defaultValue 默认值：-
//     **/
//    public T setDefaultValue(T defaultValue) {
//        setState(STATE_DEFAULT_VALUE, defaultValue);
//        return (T) this;
//    }
//
//    /**
//     * 获取当前选中的条目。 r
//     **/
//    public T getValue() {
//        return getState(STATE_VALUE, valueType);
//    }
//
//
//    /**
//     * 指定当前选中的条目
//     *
//     * @param value 默认值：-
//     **/
//    public T setValue(T value) {
//        setState(STATE_VALUE, value);
//        return (T) this;
//    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************


    /**
     *
     **/
    private BaseTreeSelect<T> setHasMaxTagPlaceholder(boolean hasMaxTagPlaceholder) {
        setState("hasMaxTagPlaceholder", hasMaxTagPlaceholder);
        return (T) this;
    }

    /**
     *
     **/
    public String getMaxTagPlaceholder() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public T setMaxTagPlaceholder(String maxTagPlaceholderText) {
        setHasMaxTagPlaceholder(true);
        Element maxTagPlaceholderWrapper = getContentElement("maxTagPlaceholderWrapper");
        maxTagPlaceholderWrapper.setText(maxTagPlaceholderText);
        return (T) this;
    }

    /**
     *
     **/
    public T setMaxTagPlaceholder(Component maxTagPlaceholder) {
        Element maxTagPlaceholderWrapper = getContentElement("maxTagPlaceholderWrapper");
        if (maxTagPlaceholder == null) {
            setHasMaxTagPlaceholder(false);
            maxTagPlaceholderWrapper.removeAllChildren();
        } else {
            setHasMaxTagPlaceholder(true);
            maxTagPlaceholderWrapper.removeAllChildren();
            maxTagPlaceholderWrapper.appendChild(maxTagPlaceholder.getElement());
        }
        return (T) this;
    }

    /**
     *
     **/
    private BaseTreeSelect<T> setHasNotFoundContent(boolean hasNotFoundContent) {
        setState("hasNotFoundContent", hasNotFoundContent);
        return (T) this;
    }

    /**
     *
     **/
    public String getNotFoundContent() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public T setNotFoundContent(String notFoundContentText) {
        setHasNotFoundContent(true);
        Element notFoundContentWrapper = getContentElement("notFoundContentWrapper");
        notFoundContentWrapper.setText(notFoundContentText);
        return (T) this;
    }

    /**
     *
     **/
    public T setNotFoundContent(Component notFoundContent) {
        Element notFoundContentWrapper = getContentElement("notFoundContentWrapper");
        if (notFoundContent == null) {
            setHasNotFoundContent(false);
            notFoundContentWrapper.removeAllChildren();
        } else {
            setHasNotFoundContent(true);
            notFoundContentWrapper.removeAllChildren();
            notFoundContentWrapper.appendChild(notFoundContent.getElement());
        }
        return (T) this;
    }

    /**
     *
     **/
    private BaseTreeSelect<T> setHasPrefix(boolean hasPrefix) {
        setState("hasPrefix", hasPrefix);
        return (T) this;
    }

    /**
     *
     **/
    public String getPrefix() {
        throw new UnsupportedOperationException();
    }

    /**
     *
     **/
    public T setPrefix(String prefixText) {
        setHasPrefix(true);
        Element prefixWrapper = getContentElement("prefixWrapper");
        prefixWrapper.setText(prefixText);
        return (T) this;
    }

    /**
     *
     **/
    public T setPrefix(Component prefix) {
        Element prefixWrapper = getContentElement("prefixWrapper");
        if (prefix == null) {
            setHasPrefix(false);
            prefixWrapper.removeAllChildren();
        } else {
            setHasPrefix(true);
            prefixWrapper.removeAllChildren();
            prefixWrapper.appendChild(prefix.getElement());
        }
        return (T) this;
    }

    /**
     *
     **/
    private BaseTreeSelect<T> setHasSuffixIcon(boolean hasSuffixIcon) {
        setState("hasSuffixIcon", hasSuffixIcon);
        return (T) this;
    }

    /**
     *
     **/
    public String getSuffixIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public T setSuffixIcon(Component suffixIcon) {
        Element suffixIconWrapper = getContentElement("suffixIconWrapper");
        if (suffixIcon == null) {
            setHasSuffixIcon(false);
            suffixIconWrapper.removeAllChildren();
        } else {
            setHasSuffixIcon(true);
            suffixIconWrapper.removeAllChildren();
            suffixIconWrapper.appendChild(suffixIcon.getElement());
        }
        return (T) this;
    }

    /**
     *
     **/
    private BaseTreeSelect<T> setHasSwitcherIcon(boolean hasSwitcherIcon) {
        setState("hasSwitcherIcon", hasSwitcherIcon);
        return (T) this;
    }

    /**
     *
     **/
    public String getSwitcherIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public T setSwitcherIcon(Component switcherIcon) {
        Element switcherIconWrapper = getContentElement("switcherIconWrapper");
        if (switcherIcon == null) {
            setHasSwitcherIcon(false);
            switcherIconWrapper.removeAllChildren();
        } else {
            setHasSwitcherIcon(true);
            switcherIconWrapper.removeAllChildren();
            switcherIconWrapper.appendChild(switcherIcon.getElement());
        }
        return (T) this;
    }


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public T addChangeListener(ComponentEventListener<TreeSelectChangeEvent> listener) {
        super.addListener(TreeSelectChangeEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addSearchListener(ComponentEventListener<TreeSelectSearchEvent> listener) {
        super.addListener(TreeSelectSearchEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addSelectListener(ComponentEventListener<TreeSelectSelectEvent> listener) {
        super.addListener(TreeSelectSelectEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addTreeExpandListener(ComponentEventListener<TreeSelectTreeExpandEvent> listener) {
        super.addListener(TreeSelectTreeExpandEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addPopupScrollListener(ComponentEventListener<TreeSelectPopupScrollEvent> listener) {
        super.addListener(TreeSelectPopupScrollEvent.class, listener);
        return (T) this;
    }


}