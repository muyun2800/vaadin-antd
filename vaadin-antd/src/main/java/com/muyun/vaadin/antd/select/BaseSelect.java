package com.muyun.vaadin.antd.select;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.InputStatus;
import com.muyun.vaadin.antd.common.enums.SizeType;
import com.muyun.vaadin.antd.common.enums.Variant;
import com.muyun.vaadin.antd.select.event.SelectChangeEvent;
import com.muyun.vaadin.antd.select.event.SelectSearchEvent;
import com.muyun.vaadin.antd.select.props.SelectOption;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import java.util.Collection;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Select
 *
 * @author muyun
 **/

@JsModule("./antd/select/select.tsx")
@Tag("antd-select")
public class BaseSelect<T extends BaseSelect<T>> extends BaseAntdComponent<T> {


    private static final String STATE_MAX_TAG_COUNT = "maxTagCount";


    //  protected Class<T> valueType;


//    public BaseSelect(Class<T> valueType) {
//        this.valueType = Objects.requireNonNull(valueType);
//        // 注册状态监听器
//        addStateChangeListener(STATE_VALUE, Object.class, p -> {
//        });
//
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
     * 是否在选中项后清空搜索框，只在 mode 为 multiple 或 tags 时有效
     **/
    public Boolean getAutoClearSearchValue() {
        return getState("autoClearSearchValue", Boolean.class);
    }

    /**
     * 是否在选中项后清空搜索框，只在 mode 为 multiple 或 tags 时有效
     *
     * @param autoClearSearchValue 默认值：true
     **/
    public T setAutoClearSearchValue(Boolean autoClearSearchValue) {
        setState("autoClearSearchValue", autoClearSearchValue);
        return (T) this;
    }

    /**
     * 默认获取焦点
     **/
    public Boolean getAutoFocus() {
        return getState(STATE_AUTO_FOCUS, Boolean.class);
    }

    /**
     * 默认获取焦点
     *
     * @param autoFocus 默认值：false
     **/
    public T setAutoFocus(Boolean autoFocus) {
        setState(STATE_AUTO_FOCUS, autoFocus);
        return (T) this;
    }

    /**
     * 是否默认高亮第一个选项
     **/
    public Boolean getDefaultActiveFirstOption() {
        return getState("defaultActiveFirstOption", Boolean.class);
    }

    /**
     * 是否默认高亮第一个选项
     *
     * @param defaultActiveFirstOption 默认值：true
     **/
    public T setDefaultActiveFirstOption(Boolean defaultActiveFirstOption) {
        setState("defaultActiveFirstOption", defaultActiveFirstOption);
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
//        return (T)this;
//    }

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
     * 下拉菜单的 className 属性
     **/
    public String getPopupClassName() {
        return getState("popupClassName", String.class);
    }

    /**
     * 下拉菜单的 className 属性
     *
     * @param popupClassName 默认值：-
     **/
    public T setPopupClassName(String popupClassName) {
        setState("popupClassName", popupClassName);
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
    public String getDropdownRender() {
        return getState("dropdownRender", String.class);
    }

    /**
     * 自定义下拉框内容
     *
     * @param dropdownRender 默认值：-
     **/
    public T setDropdownRender(String dropdownRender) {
        setState("dropdownRender", dropdownRender);
        return (T) this;
    }

    /**
     * 下拉菜单的 style 属性
     **/
    public ReactStyle getDropdownStyle() {
        return getState("dropdownStyle", ReactStyle.class);
    }

    /**
     * 下拉菜单的 style 属性
     *
     * @param dropdownStyle 默认值：-
     **/
    public T setDropdownStyle(ReactStyle dropdownStyle) {
        setState("dropdownStyle", dropdownStyle);
        return (T) this;
    }

    /**
     * 自定义节点 label、value、options、groupLabel 的字段
     **/
    public String getFieldNames() {
        return getState("fieldNames", String.class);
    }

    /**
     * 自定义节点 label、value、options、groupLabel 的字段
     *
     * @param fieldNames 默认值：{ label: label, value: value, options: options, groupLabel: label }
     **/
    public T setFieldNames(String fieldNames) {
        setState("fieldNames", fieldNames);
        return (T) this;
    }

    /**
     * 是否根据输入项进行筛选。当其为一个函数时，会接收 inputValue option 两个参数，当 option 符合筛选条件时，应返回 true，反之则返回 false。示例
     **/
    public Boolean getFilterOption() {
        return getState("filterOption", Boolean.class);
    }

    /**
     * 是否根据输入项进行筛选。当其为一个函数时，会接收 inputValue option 两个参数，当 option 符合筛选条件时，应返回 true，反之则返回 false。示例
     *
     * @param filterOption 默认值：true
     **/
    public T setFilterOption(Boolean filterOption) {
        setState("filterOption", filterOption);
        return (T) this;
    }

    /**
     * 搜索时对筛选结果项的排序函数, 类似Array.sort里的 compareFunction
     **/
    public Double getFilterSort() {
        return getState("filterSort", Double.class);
    }

    /**
     * 搜索时对筛选结果项的排序函数, 类似Array.sort里的 compareFunction
     *
     * @param filterSort 默认值：-
     **/
    public T setFilterSort(Number filterSort) {
        setState("filterSort", filterSort);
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
     * 是否把每个选项的 label 包装到 value 中，会把 Select 的 value 类型从 string 变为 { value: string, label: ReactNode } 的格式
     **/
    public Boolean getLabelInValue() {
        return getState("labelInValue", Boolean.class);
    }

    /**
     * 是否把每个选项的 label 包装到 value 中，会把 Select 的 value 类型从 string 变为 { value: string, label: ReactNode } 的格式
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
     * 加载中状态
     **/
    public Boolean getLoading() {
        return getState(STATE_LOADING, Boolean.class);
    }

    /**
     * 加载中状态
     *
     * @param loading 默认值：false
     **/
    public T setLoading(Boolean loading) {
        setState(STATE_LOADING, loading);
        return (T) this;
    }

    /**
     * 指定可选中的最多 items 数量，仅在 mode 为 multiple 或 tags 时生效
     **/
    public Double getMaxCount() {
        return getState("maxCount", Double.class);
    }

    /**
     * 指定可选中的最多 items 数量，仅在 mode 为 multiple 或 tags 时生效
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
        return getState(STATE_MAX_TAG_COUNT, Double.class);
    }

    /**
     * 最多显示多少个 tag，响应式模式会对性能产生损耗
     *
     * @param maxTagCount 默认值：-
     **/
    public T setMaxTagCount(Number maxTagCount) {
        setState(STATE_MAX_TAG_COUNT, maxTagCount);
        return (T) this;
    }

    public T setMaxTagCountResponsive() {
        setState(STATE_MAX_TAG_COUNT, "responsive");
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
     * 搜索时过滤对应的 option 属性，如设置为 children 表示对内嵌内容进行搜索。若通过 options 属性配置选项内容，建议设置 optionFilterProp="label" 来对内容进行搜索。
     **/
    public String getOptionFilterProp() {
        return getState("optionFilterProp", String.class);
    }

    /**
     * 搜索时过滤对应的 option 属性，如设置为 children 表示对内嵌内容进行搜索。若通过 options 属性配置选项内容，建议设置 optionFilterProp="label" 来对内容进行搜索。
     *
     * @param optionFilterProp 默认值：value
     **/
    public T setOptionFilterProp(String optionFilterProp) {
        setState("optionFilterProp", optionFilterProp);
        return (T) this;
    }

    /**
     * 回填到选择框的 Option 的属性值，默认是 Option 的子元素。比如在子元素需要高亮效果时，此值可以设为 value。示例
     **/
    public String getOptionLabelProp() {
        return getState("optionLabelProp", String.class);
    }

    /**
     * 回填到选择框的 Option 的属性值，默认是 Option 的子元素。比如在子元素需要高亮效果时，此值可以设为 value。示例
     *
     * @param optionLabelProp 默认值：children
     **/
    public T setOptionLabelProp(String optionLabelProp) {
        setState("optionLabelProp", optionLabelProp);
        return (T) this;
    }


//    public <T2> Select<T> setOptionsRaw(Collection<SelectOption<T2>> options) {
//        setState(STATE_OPTIONS, options);
//        return (T)this;
//    }


    /**
     * 数据化配置选项内容，相比 jsx 定义会获得更好的渲染性能
     *
     * @param options 默认值：-
     **/
    public T setOptions(Collection<? extends SelectOption<?>> options) {
        setState(STATE_OPTIONS, options);
        return (T) this;
    }


//    /**
//     * 数据化配置选项内容，相比 jsx 定义会获得更好的渲染性能
//     *
//     * @param options 默认值：-
//     **/
//    @SafeVarargs
//    public final T setOptions(SelectOption<?>... options) {
//        setOptions(List.of(options));
//        return (T)this;
//    }


//    /**
//     * 使用值集合来设置Options
//     *
//     * @param optionValues
//     * @return
//     */
//
//    public final Select<T> setOptionValues(Collection<T> optionValues) {
//        Collection<SelectOption<T>> selectOptions = new ArrayList<>();
//        for (T optionValue : optionValues) {
//            SelectOption<T> selectOption = new SelectOption<>();
//            selectOption.setValue(optionValue);
//            selectOption.setLabel(optionValue.toString());
//            selectOptions.add(selectOption);
//        }
//        setOptions(selectOptions);
//        return (T)this;
//    }
//
//    /**
//     * 使用值数组来设置Options
//     *
//     * @param optionValues
//     * @return
//     */
//    public final Select<T> setOptionValues(T... optionValues) {
//        setOptionValues(List.of(optionValues));
//        return (T)this;
//    }


    /**
     * 自定义渲染下拉选项
     **/
    public Double getOptionRender() {
        return getState("optionRender", Double.class);
    }

    /**
     * 自定义渲染下拉选项
     *
     * @param optionRender 默认值：-
     **/
    public T setOptionRender(Number optionRender) {
        setState("optionRender", optionRender);
        return (T) this;
    }

    /**
     * 选择框默认文本
     **/
    public String getPlaceholder() {
        return getState(STATE_PLACEHOLDER, String.class);
    }

    /**
     * 选择框默认文本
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
    public String getPlacement() {
        return getState(STATE_PLACEMENT, String.class);
    }

    /**
     * 选择框弹出的位置
     *
     * @param placement 默认值：bottomLeft
     **/
    public T setPlacement(String placement) {
        setState(STATE_PLACEMENT, placement);
        return (T) this;
    }

    /**
     * 控制搜索文本
     **/
    public String getSearchValue() {
        return getState("searchValue", String.class);
    }

    /**
     * 控制搜索文本
     *
     * @param searchValue 默认值：-
     **/
    public T setSearchValue(String searchValue) {
        setState("searchValue", searchValue);
        return (T) this;
    }

    /**
     * 配置是否可搜索
     **/
    public Boolean getShowSearch() {
        return getState("showSearch", Boolean.class);
    }

    /**
     * 配置是否可搜索
     *
     * @param showSearch 默认值：单选为 false，多选为 true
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
     * @param size 默认值：middle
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
     * 自定义 tag 内容 render，仅在 mode 为 multiple 或 tags 时生效
     **/
    public String getTagRender() {
        return getState("tagRender", String.class);
    }

    /**
     * 自定义 tag 内容 render，仅在 mode 为 multiple 或 tags 时生效
     *
     * @param tagRender 默认值：-
     **/
    public T setTagRender(String tagRender) {
        setState("tagRender", tagRender);
        return (T) this;
    }

    /**
     * 自定义当前选中的 label 内容 render （LabelInValueType的定义见 LabelInValueType）
     **/
    public String getLabelRender() {
        return getState("labelRender", String.class);
    }

    /**
     * 自定义当前选中的 label 内容 render （LabelInValueType的定义见 LabelInValueType）
     *
     * @param labelRender 默认值：-
     **/
    public T setLabelRender(String labelRender) {
        setState("labelRender", labelRender);
        return (T) this;
    }

    /**
     * 自动分词的分隔符，仅在 mode="tags" 时生效
     **/
    public String getTokenSeparators() {
        return getState("tokenSeparators", String.class);
    }

    /**
     * 自动分词的分隔符，仅在 mode="tags" 时生效
     *
     * @param tokenSeparators 默认值：-
     **/
    public T setTokenSeparators(String tokenSeparators) {
        setState("tokenSeparators", tokenSeparators);
        return (T) this;
    }


    /**
     * 指定当前选中的条目，多选时为一个数组。（value 数组引用未变化时，Select 不会更新）
     **/
//    public Collection<T> getValueList() {
//        try {
//            return (Collection<T>) getState(STATE_VALUE, Object.class);
//        } catch (Exception e) {
//            return Collections.emptyList();
//        }
//    }


//    /**
//     * 指定当前选中的条目，多选时为一个数组。（value 数组引用未变化时，Select 不会更新）
//     *
//     * @param value 默认值：-
//     **/
//    public Select<T> setValue(Collection<T> value) {
//        setState(STATE_VALUE, value);
//        return (T)this;
//    }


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


//    /**
//     * 指定当前选中的条目，多选时为一个数组。（value 数组引用未变化时，Select 不会更新）
//     **/
//
//    public T getValue() {
//        try {
//            return (T) getState(STATE_VALUE, Object.class);
//        } catch (Exception e) {
//            return null;
//        }
//    }
//
//
//    public T setValue(T value) {
//        setState(STATE_VALUE, value);
//        return (T)this;
//    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    /**
     *
     **/
    private BaseSelect<T> setHasMaxTagPlaceholder(boolean hasMaxTagPlaceholder) {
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
    private BaseSelect<T> setHasMenuItemSelectedIcon(boolean hasMenuItemSelectedIcon) {
        setState("hasMenuItemSelectedIcon", hasMenuItemSelectedIcon);
        return (T) this;
    }

    /**
     *
     **/
    public String getMenuItemSelectedIcon() {
        throw new UnsupportedOperationException();
    }


    /**
     *
     **/
    public T setMenuItemSelectedIcon(Component menuItemSelectedIcon) {
        Element menuItemSelectedIconWrapper = getContentElement("menuItemSelectedIconWrapper");
        if (menuItemSelectedIcon == null) {
            setHasMenuItemSelectedIcon(false);
            menuItemSelectedIconWrapper.removeAllChildren();
        } else {
            setHasMenuItemSelectedIcon(true);
            menuItemSelectedIconWrapper.removeAllChildren();
            menuItemSelectedIconWrapper.appendChild(menuItemSelectedIcon.getElement());
        }
        return (T) this;
    }

    /**
     *
     **/
    private BaseSelect<T> setHasNotFoundContent(boolean hasNotFoundContent) {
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
    private BaseSelect<T> setHasPrefix(boolean hasPrefix) {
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
    private BaseSelect<T> setHasRemoveIcon(boolean hasRemoveIcon) {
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

    /**
     *
     **/
    private BaseSelect<T> setHasSuffixIcon(boolean hasSuffixIcon) {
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


    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public T addChangeListener(ComponentEventListener<SelectChangeEvent> listener) {
        super.addListener(SelectChangeEvent.class, listener);
        return (T) this;
    }

    /**
     * @param listener
     */
    public T addSearchListener(ComponentEventListener<SelectSearchEvent> listener) {
        super.addListener(SelectSearchEvent.class, listener);
        return (T) this;
    }


}