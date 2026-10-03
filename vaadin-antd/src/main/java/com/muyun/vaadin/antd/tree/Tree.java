package com.muyun.vaadin.antd.tree;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.util.TypeUtils;
import com.muyun.vaadin.antd.tree.event.*;
import com.muyun.vaadin.antd.tree.props.StrictlyCheckedKeys;
import com.muyun.vaadin.antd.tree.props.TreeNode;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;
import elemental.json.impl.JreJsonObject;
import elemental.json.impl.JsonUtil;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Tree
 *
 * @author muyun
 **/
@JsModule("./antd/tree/tree.tsx")
@Tag("antd-tree")
public class Tree<T> extends BaseAntdComponent<Tree<T>> {


    public static final String STATE_SELECTED_KEYS = "selectedKeys";

    public static final String DEFAULT_SELECTED_KEYS = "defaultSelectedKeys";

    public static final String STATE_CHECKED_KEYS = "checkedKeys";

    public static final String STATE_DEFAULT_CHECKED_KEYS = "defaultCheckedKeys";


    public static final String STATE_EXPANDED_KEYS = "expandedKeys";

    public static final String STATE_DEFAULT_EXPANDED_KEYS = "defaultExpandedKeys";

    public static final String STATE_DEFAULT_EXPAND_ALL = "defaultExpandAll";

    public static final String STATE_DEFAULT_EXPAND_PARENT = "defaultExpandParent";


    protected Class<T> valueType;


    public Tree(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        // 注册状态监听器
        addStateChangeListener(STATE_SELECTED_KEYS, Object.class, p -> {
        });
        addStateChangeListener(STATE_CHECKED_KEYS, Object.class, p -> {
        });
        addStateChangeListener(STATE_EXPANDED_KEYS, Object.class, p -> {
        });
    }


    /**
     * 是否允许拖拽时放置在该节点
     **/
    public Boolean getAllowDrop() {
        return getState("allowDrop", Boolean.class);
    }

    /**
     * 是否允许拖拽时放置在该节点
     *
     * @param allowDrop 默认值：-
     **/
    public Tree<T> setAllowDrop(Boolean allowDrop) {
        setState("allowDrop", allowDrop);
        return this;
    }


    /**
     * 是否自动展开父节点
     **/
    public Boolean getAutoExpandParent() {
        return getState("autoExpandParent", Boolean.class);
    }

    /**
     * 是否自动展开父节点
     *
     * @param autoExpandParent 默认值：false
     **/
    public Tree<T> setAutoExpandParent(Boolean autoExpandParent) {
        setState("autoExpandParent", autoExpandParent);
        return this;
    }


    /**
     * 是否节点占据一行
     **/
    public Boolean getBlockNode() {
        return getState("blockNode", Boolean.class);
    }

    /**
     * 是否节点占据一行
     *
     * @param blockNode 默认值：false
     **/
    public Tree<T> setBlockNode(Boolean blockNode) {
        setState("blockNode", blockNode);
        return this;
    }


    /**
     * 节点前添加 Checkbox 复选框
     **/
    public Boolean getCheckable() {
        return getState("checkable", Boolean.class);
    }

    /**
     * 节点前添加 Checkbox 复选框
     *
     * @param checkable 默认值：false
     **/
    public Tree<T> setCheckable(Boolean checkable) {
        setState("checkable", checkable);
        return this;
    }


    /**
     * checkable 状态下节点选择完全受控（父子节点选中状态不再关联）
     **/
    public Boolean getCheckStrictly() {
        return getState("checkStrictly", Boolean.class);
    }

    /**
     * checkable 状态下节点选择完全受控（父子节点选中状态不再关联）
     *
     * @param checkStrictly 默认值：false
     **/
    public Tree<T> setCheckStrictly(Boolean checkStrictly) {
        setState("checkStrictly", checkStrictly);
        return this;
    }


    /**
     * 默认展开所有树节点
     **/
    public Boolean getDefaultExpandAll() {
        return getState(STATE_DEFAULT_EXPAND_ALL, Boolean.class);
    }

    /**
     * 默认展开所有树节点
     *
     * @param defaultExpandAll 默认值：false
     **/
    public Tree<T> setDefaultExpandAll(Boolean defaultExpandAll) {
        setState(STATE_DEFAULT_EXPAND_ALL, defaultExpandAll);
        return this;
    }


    /**
     * 默认展开父节点
     **/
    public Boolean getDefaultExpandParent() {
        return getState(STATE_DEFAULT_EXPAND_PARENT, Boolean.class);
    }

    /**
     * 默认展开父节点
     *
     * @param defaultExpandParent 默认值：true
     **/
    public Tree<T> setDefaultExpandParent(Boolean defaultExpandParent) {
        setState(STATE_DEFAULT_EXPAND_PARENT, defaultExpandParent);
        return this;
    }


    /**
     * 将树禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 将树禁用
     *
     * @param disabled 默认值：false
     **/
    public Tree<T> setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return this;
    }


    /**
     * 设置节点可拖拽，可以通过 icon: false 关闭拖拽提示图标
     **/
    public Boolean getDraggable() {
        return getState(STATE_DRAGGABLE, Boolean.class);
    }

    /**
     * 设置节点可拖拽，可以通过 icon: false 关闭拖拽提示图标
     *
     * @param draggable 默认值：false
     **/
    public Tree<T> setDraggable(Boolean draggable) {
        setState(STATE_DRAGGABLE, draggable);
        return this;
    }


    /**
     * 自定义节点 title、key、children 的字段
     **/
    public String getFieldNames() {
        return getState("fieldNames", String.class);
    }

    /**
     * 自定义节点 title、key、children 的字段
     *
     * @param fieldNames 默认值：{ title: title, key: key, children: children }
     **/
    public Tree<T> setFieldNames(String fieldNames) {
        setState("fieldNames", fieldNames);
        return this;
    }


    /**
     * 按需筛选树节点（高亮），返回 true
     **/
    public String getFilterTreeNode() {
        return getState("filterTreeNode", String.class);
    }

    /**
     * 按需筛选树节点（高亮），返回 true
     *
     * @param filterTreeNode 默认值：-
     **/
    public Tree<T> setFilterTreeNode(String filterTreeNode) {
        setState("filterTreeNode", filterTreeNode);
        return this;
    }


    /**
     * 设置虚拟滚动容器高度，设置后内部节点不再支持横向滚动
     **/
    public Double getHeight() {
        return getState(STATE_HEIGHT, Double.class);
    }

    /**
     * 设置虚拟滚动容器高度，设置后内部节点不再支持横向滚动
     *
     * @param height 默认值：-
     **/
    public Tree<T> setHeight(Number height) {
        setState(STATE_HEIGHT, height);
        return this;
    }


    /**
     * 异步加载数据
     **/
    public String getLoadData() {
        return getState("loadData", String.class);
    }

    /**
     * 异步加载数据
     *
     * @param loadData 默认值：-
     **/
    public Tree<T> setLoadData(String loadData) {
        setState("loadData", loadData);
        return this;
    }


    /**
     * 支持点选多个节点（节点本身）
     **/
    public Boolean getMultiple() {
        return getState(STATE_MULTIPLE, Boolean.class);
    }

    /**
     * 支持点选多个节点（节点本身）
     *
     * @param multiple 默认值：false
     **/
    public Tree<T> setMultiple(Boolean multiple) {
        setState(STATE_MULTIPLE, multiple);
        return this;
    }


    /**
     * 添加在 Tree 最外层的 style
     **/
    public ReactStyle getRootStyle() {
        return getState("rootStyle", ReactStyle.class);
    }

    /**
     * 添加在 Tree 最外层的 style
     *
     * @param rootStyle 默认值：-
     **/
    public Tree<T> setRootStyle(ReactStyle rootStyle) {
        setState("rootStyle", rootStyle);
        return this;
    }


    /**
     * 是否可选中
     **/
    public Boolean getSelectable() {
        return getState("selectable", Boolean.class);
    }

    /**
     * 是否可选中
     *
     * @param selectable 默认值：true
     **/
    public Tree<T> setSelectable(Boolean selectable) {
        setState("selectable", selectable);
        return this;
    }


    /**
     * 控制是否展示 icon 节点，没有默认样式
     **/
    public Boolean getShowIcon() {
        return getState("showIcon", Boolean.class);
    }

    /**
     * 控制是否展示 icon 节点，没有默认样式
     *
     * @param showIcon 默认值：false
     **/
    public Tree<T> setShowIcon(Boolean showIcon) {
        setState("showIcon", showIcon);
        return this;
    }


    /**
     * 是否展示连接线
     **/
    public Boolean getShowLine() {
        return getState("showLine", Boolean.class);
    }

    /**
     * 是否展示连接线
     *
     * @param showLine 默认值：false
     **/
    public Tree<T> setShowLine(Boolean showLine) {
        setState("showLine", showLine);
        return this;
    }


    /**
     * 自定义渲染节点
     **/
    public String getTitleRender() {
        return getState("titleRender", String.class);
    }

    /**
     * 自定义渲染节点
     *
     * @param titleRender 默认值：-
     **/
    public Tree<T> setTitleRender(String titleRender) {
        setState("titleRender", titleRender);
        return this;
    }


    /**
     * treeNodes 数据，如果设置则不需要手动构造 TreeNode 节点（key 在整个树范围内唯一）
     **/
    public String getTreeData() {
        return getState("treeData", String.class);
    }

    /**
     * treeNodes 数据，如果设置则不需要手动构造 TreeNode 节点（key 在整个树范围内唯一）
     *
     * @param treeData 默认值：-
     **/
    public Tree<T> setTreeData(Collection<TreeNode<T>> treeData) {
        setState("treeData", treeData);
        return this;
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
    public Tree<T> setVirtual(Boolean virtual) {
        setState("virtual", virtual);
        return this;
    }


    /**
     * （受控）设置选中的树节点，多选需设置 multiple 为 true
     **/
    public List<T> getSelectedKeys() {
        // return getState(STATE_SELECTED_KEYS, valueType);
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_SELECTED_KEYS, listTypeReference);
    }

    /**
     * （受控）设置选中的树节点，多选需设置 multiple 为 true
     *
     * @param selectedKeys 默认值：-
     **/
    public Tree<T> setSelectedKeys(Collection<T> selectedKeys) {
        setState(STATE_SELECTED_KEYS, selectedKeys);
        return this;
    }


    /**
     * （受控）已经加载的节点，需要配合 loadData 使用
     **/
    public List<T> getLoadedKeys() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState("loadedKeys", listTypeReference);
    }

    /**
     * （受控）已经加载的节点，需要配合 loadData 使用
     *
     * @param loadedKeys 默认值：[]
     **/
    public Tree<T> setLoadedKeys(Collection<T> loadedKeys) {
        setState("loadedKeys", loadedKeys);
        return this;
    }


    /**
     * （受控）展开指定的树节点
     **/
    public List<T> getExpandedKeys() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_EXPANDED_KEYS, listTypeReference);
    }

    /**
     * （受控）展开指定的树节点
     *
     * @param expandedKeys 默认值：[]
     **/
    public Tree<T> setExpandedKeys(Collection<T> expandedKeys) {
        setState(STATE_EXPANDED_KEYS, expandedKeys);
        return this;
    }


    /**
     * 默认选中的树节点
     **/
    public List<T> getDefaultSelectedKeys() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(DEFAULT_SELECTED_KEYS, listTypeReference);
    }

    /**
     * 默认选中的树节点
     *
     * @param defaultSelectedKeys 默认值：[]
     **/
    public Tree<T> setDefaultSelectedKeys(Collection<T> defaultSelectedKeys) {
        setState(DEFAULT_SELECTED_KEYS, defaultSelectedKeys);
        return this;
    }


    /**
     * 默认展开指定的树节点
     **/
    public List<T> getDefaultExpandedKeys() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_DEFAULT_EXPANDED_KEYS, listTypeReference);
    }


    /**
     * 默认展开指定的树节点
     *
     * @param defaultExpandedKeys 默认值：[]
     **/
    public Tree<T> setDefaultExpandedKeys(Collection<String> defaultExpandedKeys) {
        setState(STATE_DEFAULT_EXPANDED_KEYS, defaultExpandedKeys);
        return this;
    }

    /**
     * 默认选中复选框的树节点
     **/
    public List<T> getDefaultCheckedKeys() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_DEFAULT_CHECKED_KEYS, listTypeReference);
    }

    /**
     * 默认选中复选框的树节点
     *
     * @param defaultCheckedKeys 默认值：[]
     **/
    public Tree<T> setDefaultCheckedKeys(Collection<T> defaultCheckedKeys) {
        setState(STATE_DEFAULT_CHECKED_KEYS, defaultCheckedKeys);
        return this;
    }


    // ******************************************   CheckedKeys 相关     ************************************************


    /**
     * （受控）选中复选框的树节点（注意：父子节点有关联，如果传入父节点 key，则子节点自动选中；相应当子节点 key 都传入，父节点也自动选中。
     * 当设置 checkable 和 checkStrictly，它是一个有checked和halfChecked属性的对象，并且父子节点的选中与否不再关联
     **/
    public List<T> getCheckedKeys() {
        TypeReference<List<T>> listTypeReference = TypeUtils.getListTypeReference(valueType);
        return getState(STATE_CHECKED_KEYS, listTypeReference);
    }


    /**
     * （受控）选中复选框的树节点（注意：父子节点有关联，如果传入父节点 key，则子节点自动选中；相应当子节点 key 都传入，父节点也自动选中。
     * 当设置 checkable 和 checkStrictly，它是一个有checked和halfChecked属性的对象，并且父子节点的选中与否不再关联
     *
     * @param checkedKeys 默认值：[]
     **/
    public Tree<T> setCheckedKeys(Collection<T> checkedKeys) {
        setState(STATE_CHECKED_KEYS, checkedKeys);
        return this;
    }


    public StrictlyCheckedKeys<T> getStrictlyCheckedKeys() {
        JreJsonObject rawValue = (JreJsonObject) getElement().getPropertyRaw(STATE_CHECKED_KEYS);
        String json = JsonUtil.stringify(rawValue);

        JSONObject obj = JSONUtil.parseObj(json);
        StrictlyCheckedKeys<T> result = new StrictlyCheckedKeys<>();

        JSONArray checked = obj.getJSONArray("checked");
        if (checked != null) {
            result.setChecked(checked.toList(valueType));
        }
        JSONArray halfChecked = obj.getJSONArray("halfChecked");
        if (halfChecked != null) {
            result.setHalfChecked(halfChecked.toList(valueType));
        }
        return result;


    }


    /**
     * @param strictlyCheckedKeys
     * @return
     */
    public Tree<T> setStrictlyCheckedKeys(StrictlyCheckedKeys strictlyCheckedKeys) {
        setState(STATE_CHECKED_KEYS, strictlyCheckedKeys);
        return this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private Tree<T> setHasIcon(boolean hasIcon) {
        setState("hasIcon", hasIcon);
        return this;
    }

    /**
     *
     **/
    public String getIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Tree<T> setIcon(Component icon) {
        Element iconWrapper = getContentElement("iconWrapper");
        if (icon == null) {
            setHasIcon(false);
            iconWrapper.removeAllChildren();
        } else {
            setHasIcon(true);
            iconWrapper.removeAllChildren();
            iconWrapper.appendChild(icon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Tree<T> setHasSwitcherIcon(boolean hasSwitcherIcon) {
        setState("hasSwitcherIcon", hasSwitcherIcon);
        return this;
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
    public Tree<T> setSwitcherIcon(Component switcherIcon) {
        Element switcherIconWrapper = getContentElement("switcherIconWrapper");
        if (switcherIcon == null) {
            setHasSwitcherIcon(false);
            switcherIconWrapper.removeAllChildren();
        } else {
            setHasSwitcherIcon(true);
            switcherIconWrapper.removeAllChildren();
            switcherIconWrapper.appendChild(switcherIcon.getElement());
        }
        return this;
    }

    /**
     *
     **/
    private Tree<T> setHasSwitcherLoadingIcon(boolean hasSwitcherLoadingIcon) {
        setState("hasSwitcherLoadingIcon", hasSwitcherLoadingIcon);
        return this;
    }

    /**
     *
     **/
    public String getSwitcherLoadingIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public Tree<T> setSwitcherLoadingIcon(Component switcherLoadingIcon) {
        Element switcherLoadingIconWrapper = getContentElement("switcherLoadingIconWrapper");
        if (switcherLoadingIcon == null) {
            setHasSwitcherLoadingIcon(false);
            switcherLoadingIconWrapper.removeAllChildren();
        } else {
            setHasSwitcherLoadingIcon(true);
            switcherLoadingIconWrapper.removeAllChildren();
            switcherLoadingIconWrapper.appendChild(switcherLoadingIcon.getElement());
        }
        return this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public Tree<T> addStrictlyCheckListener(ComponentEventListener<TreeStrictlyCheckEvent> listener) {
        super.addListener(TreeStrictlyCheckEvent.class, listener);
        return this;
    }

    /**
     * @param listener
     */
    public Tree<T> addCheckListener(ComponentEventListener<TreeCheckEvent> listener) {
        super.addListener(TreeCheckEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addDragEndListener(ComponentEventListener<TreeDragEndEvent> listener) {
        super.addListener(TreeDragEndEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addDragEnterListener(ComponentEventListener<TreeDragEnterEvent> listener) {
        super.addListener(TreeDragEnterEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addDragLeaveListener(ComponentEventListener<TreeDragLeaveEvent> listener) {
        super.addListener(TreeDragLeaveEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addDragOverListener(ComponentEventListener<TreeDragOverEvent> listener) {
        super.addListener(TreeDragOverEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addDragStartListener(ComponentEventListener<TreeDragStartEvent> listener) {
        super.addListener(TreeDragStartEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addDropListener(ComponentEventListener<TreeDropEvent> listener) {
        super.addListener(TreeDropEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addExpandListener(ComponentEventListener<TreeExpandEvent> listener) {
        super.addListener(TreeExpandEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addLoadListener(ComponentEventListener<TreeLoadEvent> listener) {
        super.addListener(TreeLoadEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addRightClickListener(ComponentEventListener<TreeRightClickEvent> listener) {
        super.addListener(TreeRightClickEvent.class, listener);
        return this;
    }


    /**
     * @param listener
     */
    public Tree<T> addSelectListener(ComponentEventListener<TreeSelectEvent> listener) {
        super.addListener(TreeSelectEvent.class, listener);
        return this;
    }


}