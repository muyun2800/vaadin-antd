package com.muyun.vaadin.antd.cascader;

import com.muyun.vaadin.antd.cascader.enums.ExpandTrigger;
import com.muyun.vaadin.antd.cascader.enums.ShowCheckedStrategy;
import com.muyun.vaadin.antd.cascader.event.CascaderChangeEvent;
import com.muyun.vaadin.antd.cascader.event.CascaderSearchEvent;
import com.muyun.vaadin.antd.cascader.props.CascaderOption;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Cascader
 *
 * @author muyun
 **/
@JsModule("./antd/cascader/cascader.tsx")
@Tag("antd-cascader")
public class BaseCascader<T extends BaseCascader<T>> extends BaseAntdComponent<T> {


//    protected Class<T> valueType;
//
//    public BaseCascader(Class<T> valueType) {
//        this.valueType = Objects.requireNonNull(valueType);
//        // 注册状态监听器
//        addStateChangeListener(STATE_VALUE, Object.class, p -> {
//        });
//
//    }


    /**
     * 支持清除
     **/
    public Boolean getAllowClear() {
        return getState(STATE_ALLOW_CLEAR, Boolean.class);
    }

    /**
     * 支持清除
     *
     * @param allowClear 默认值：true
     **/
    public T setAllowClear(Boolean allowClear) {
        setState(STATE_ALLOW_CLEAR, allowClear);
        return (T) this;
    }


    /**
     * 是否在选中项后清空搜索框，只在 multiple 为 true 时有效
     **/
    public Boolean getAutoClearSearchValue() {
        return getState("autoClearSearchValue", Boolean.class);
    }

    /**
     * 是否在选中项后清空搜索框，只在 multiple 为 true 时有效
     *
     * @param autoClearSearchValue 默认值：true
     **/
    public T setAutoClearSearchValue(Boolean autoClearSearchValue) {
        setState("autoClearSearchValue", autoClearSearchValue);
        return (T) this;
    }


    /**
     * 自动获取焦点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 自动获取焦点
     *
     * @param autoFocus 默认值：false
     **/
    public T setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return (T) this;
    }


    /**
     * 单选时生效（multiple 下始终都可以选择），点选每级菜单选项值都会发生变化。
     **/
    public Boolean getChangeOnSelect() {
        return getState("changeOnSelect", Boolean.class);
    }

    /**
     * 单选时生效（multiple 下始终都可以选择），点选每级菜单选项值都会发生变化。
     *
     * @param changeOnSelect 默认值：false
     **/
    public T setChangeOnSelect(Boolean changeOnSelect) {
        setState("changeOnSelect", changeOnSelect);
        return (T) this;
    }


    /**
     * 是否默认展示浮层
     **/
    public Boolean getDefaultOpen() {
        return getState("defaultOpen", Boolean.class);
    }

    /**
     * 是否默认展示浮层
     *
     * @param defaultOpen 默认值：-
     **/
    public T setDefaultOpen(Boolean defaultOpen) {
        setState("defaultOpen", defaultOpen);
        return (T) this;
    }


    /**
     * 禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 禁用
     *
     * @param disabled 默认值：false
     **/
    public T setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return (T) this;
    }


    /**
     * 选择后展示的渲染函数
     **/
    public String getDisplayRender() {
        return getState("displayRender", String.class);
    }

    /**
     * 选择后展示的渲染函数
     *
     * @param displayRender 默认值：label => label.join(/)
     **/
    public T setDisplayRender(String displayRender) {
        setState("displayRender", displayRender);
        return (T) this;
    }


    /**
     * 自定义 tag 内容 render，仅在多选时生效
     **/
    public String getTagRender() {
        return getState("tagRender", String.class);
    }

    /**
     * 自定义 tag 内容 render，仅在多选时生效
     *
     * @param tagRender 默认值：-
     **/
    public T setTagRender(String tagRender) {
        setState("tagRender", tagRender);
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
     * 次级菜单的展开方式，可选 'click' 和 'hover'
     **/
    public ExpandTrigger getExpandTrigger() {
        return getState("expandTrigger", ExpandTrigger.class);
    }

    /**
     * 次级菜单的展开方式，可选 'click' 和 'hover'
     *
     * @param expandTrigger 默认值：click
     **/
    public T setExpandTrigger(ExpandTrigger expandTrigger) {
        setState("expandTrigger", expandTrigger);
        return (T) this;
    }


    /**
     * 自定义 options 中 label value children 的字段
     **/
    public String getFieldNames() {
        return getState("fieldNames", String.class);
    }

    /**
     * 自定义 options 中 label value children 的字段
     *
     * @param fieldNames 默认值：{ label: label, value: value, children: children }
     **/
    public T setFieldNames(String fieldNames) {
        setState("fieldNames", fieldNames);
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
     * 用于动态加载选项，无法与 showSearch 一起使用
     **/
    public String getLoadData() {
        return getState("loadData", String.class);
    }

    /**
     * 用于动态加载选项，无法与 showSearch 一起使用
     *
     * @param loadData 默认值：-
     **/
    public T setLoadData(String loadData) {
        setState("loadData", loadData);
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


    /**
     * 控制浮层显隐
     **/
    public Boolean getOpen() {
        return getState(STATE_OPEN, Boolean.class);
    }

    /**
     * 控制浮层显隐
     *
     * @param open 默认值：-
     **/
    public T setOpen(Boolean open) {
        setState(STATE_OPEN, open);
        return (T) this;
    }


    /**
     * 可选项数据源
     **/
    public String getOptions() {
        return getState(STATE_OPTIONS, String.class);
    }

    /**
     * 可选项数据源
     *
     * @param options 默认值：-
     **/
    public T setOptions(Collection<? extends CascaderOption<?>> options) {
        setState(STATE_OPTIONS, options);
        return (T) this;
    }


    /**
     * 输入框占位文本
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 输入框占位文本
     *
     * @param placeholder 默认值：-
     **/
    public T setPlaceholder(String placeholder) {
        setState(STATE_PLACEHOLDER, placeholder);
        return (T) this;
    }


    /**
     * 浮层预设位置
     **/
    public String getPlacement() {
        return getState(STATE_PLACEMENT, String.class);
    }

    /**
     * 浮层预设位置
     *
     * @param placement 默认值：bottomLeft
     **/
    public T setPlacement(String placement) {
        setState(STATE_PLACEMENT, placement);
        return (T) this;
    }


    /**
     * 在选择框中显示搜索框
     **/
    public Boolean getShowSearch() {
        return getState("showSearch", Boolean.class);
    }

    /**
     * 在选择框中显示搜索框
     *
     * @param showSearch 默认值：false
     **/
    public T setShowSearch(Boolean showSearch) {
        setState("showSearch", showSearch);
        return (T) this;
    }


    /**
     * 输入框大小
     **/
    public SizeType getSize() {
        return getState(STATE_SIZE, SizeType.class);
    }

    /**
     * 输入框大小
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


//    /**
//     * 支持多选节点
//     **/
//    public Boolean getMultiple() {
//        return getState(STATE_MULTIPLE, Boolean.class);
//    }
//
//    /**
//     * 支持多选节点
//     *
//     * @param multiple 默认值：-
//     **/
//    public Cascader<T> setMultiple(Boolean multiple) {
//        setState(STATE_MULTIPLE, multiple);
//        return (T)this;
//    }


    /**
     * 定义选中项回填的方式。Cascader.SHOW_CHILD: 只显示选中的子节点。Cascader.SHOW_PARENT: 只显示父节点（当父节点下所有子节点都选中时）。
     **/
    public ShowCheckedStrategy getShowCheckedStrategy() {
        return getState("showCheckedStrategy", ShowCheckedStrategy.class);
    }

    /**
     * 定义选中项回填的方式。Cascader.SHOW_CHILD: 只显示选中的子节点。Cascader.SHOW_PARENT: 只显示父节点（当父节点下所有子节点都选中时）。
     *
     * @param showCheckedStrategy 默认值：Cascader.SHOW_PARENT
     **/
    public T setShowCheckedStrategy(ShowCheckedStrategy showCheckedStrategy) {
        setState("showCheckedStrategy", showCheckedStrategy);
        return (T) this;
    }


    /**
     * 设置搜索的值，需要与 showSearch 配合使用
     **/
    public String getSearchValue() {
        return getState("searchValue", String.class);
    }

    /**
     * 设置搜索的值，需要与 showSearch 配合使用
     *
     * @param searchValue 默认值：-
     **/
    public T setSearchValue(String searchValue) {
        setState("searchValue", searchValue);
        return (T) this;
    }


    /**
     * 下拉菜单列的样式
     **/
    public ReactStyle getPopupMenuColumnStyle() {
        return getState("popupMenuColumnStyle", ReactStyle.class);
    }

    /**
     * 下拉菜单列的样式
     *
     * @param popupMenuColumnStyle 默认值：-
     **/
    public T setPopupMenuColumnStyle(ReactStyle popupMenuColumnStyle) {
        setState("popupMenuColumnStyle", popupMenuColumnStyle);
        return (T) this;
    }


    /**
     * 自定义渲染下拉选项
     **/
    public String getOptionRender() {
        return getState("optionRender", String.class);
    }

    /**
     * 自定义渲染下拉选项
     *
     * @param optionRender 默认值：-
     **/
    public T setOptionRender(String optionRender) {
        setState("optionRender", optionRender);
        return (T) this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private BaseCascader<T> setHasExpandIcon(boolean hasExpandIcon) {
        setState("hasExpandIcon", hasExpandIcon);
        return (T) this;
    }

    /**
     *
     **/
    public String getExpandIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public T setExpandIcon(Component expandIcon) {
        Element expandIconWrapper = getContentElement("expandIconWrapper");
        if (expandIcon == null) {
            setHasExpandIcon(false);
            expandIconWrapper.removeAllChildren();
        } else {
            setHasExpandIcon(true);
            expandIconWrapper.removeAllChildren();
            expandIconWrapper.appendChild(expandIcon.getElement());
        }
        return (T) this;
    }

    /**
     *
     **/
    private BaseCascader<T> setHasMaxTagPlaceholder(boolean hasMaxTagPlaceholder) {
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
    private BaseCascader<T> setHasNotFoundContent(boolean hasNotFoundContent) {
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
    private BaseCascader<T> setHasPrefix(boolean hasPrefix) {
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
    private BaseCascader<T> setHasSuffixIcon(boolean hasSuffixIcon) {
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
    private BaseCascader<T> setHasRemoveIcon(boolean hasRemoveIcon) {
        setState("hasRemoveIcon", hasRemoveIcon);
        return (T) this;
    }

    /**
     *
     **/
    public String getRemoveIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public T setRemoveIcon(Component removeIcon) {
        Element removeIconWrapper = getContentElement("removeIconWrapper");
        if (removeIcon == null) {
            setHasRemoveIcon(false);
            removeIconWrapper.removeAllChildren();
        } else {
            setHasRemoveIcon(true);
            removeIconWrapper.removeAllChildren();
            removeIconWrapper.appendChild(removeIcon.getElement());
        }
        return (T) this;
    }

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public T addChangeListener(ComponentEventListener<CascaderChangeEvent> listener) {
        super.addListener(CascaderChangeEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addSearchListener(ComponentEventListener<CascaderSearchEvent> listener) {
        super.addListener(CascaderSearchEvent.class, listener);
        return (T) this;
    }


}