import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, TreeSelect } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdTreeSelectElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoClearSearchValue, setAutoClearSearchValue] = hooks.useState<boolean>('autoClearSearchValue');

        const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [popupMatchSelectWidth, setPopupMatchSelectWidth] = hooks.useState<boolean>('popupMatchSelectWidth');
        const [popupRender, setPopupRender] = hooks.useState<string>('popupRender');
        const [fieldNames, setFieldNames] = hooks.useState<any>('fieldNames');
        const [filterTreeNode, setFilterTreeNode] = hooks.useState<boolean>('filterTreeNode');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [labelInValue, setLabelInValue] = hooks.useState<boolean>('labelInValue');
        const [listHeight, setListHeight] = hooks.useState<number>('listHeight');
        const [loadData, setLoadData] = hooks.useState<any>('loadData');
        const [maxCount, setMaxCount] = hooks.useState<number>('maxCount');
        const [maxTagCount, setMaxTagCount] = hooks.useState<number>('maxTagCount');
        const [maxTagTextLength, setMaxTagTextLength] = hooks.useState<number>('maxTagTextLength');
        const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [searchValue, setSearchValue] = hooks.useState<string>('searchValue');
        const [showCheckedStrategy, setShowCheckedStrategy] = hooks.useState<any>('showCheckedStrategy');
        const [showSearch, setShowSearch] = hooks.useState<boolean>('showSearch');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');

        const [tagRender, setTagRender] = hooks.useState<any>('tagRender');
        const [treeCheckable, setTreeCheckable] = hooks.useState<boolean>('treeCheckable');
        const [treeCheckStrictly, setTreeCheckStrictly] = hooks.useState<boolean>('treeCheckStrictly');
        const [treeData, setTreeData] = hooks.useState<any>('treeData');
        const [treeDataSimpleMode, setTreeDataSimpleMode] = hooks.useState<boolean>('treeDataSimpleMode');
        const [treeTitleRender, setTreeTitleRender] = hooks.useState<any>('treeTitleRender');
        const [treeDefaultExpandAll, setTreeDefaultExpandAll] = hooks.useState<boolean>('treeDefaultExpandAll');
        const [treeDefaultExpandedKeys, setTreeDefaultExpandedKeys] = hooks.useState<any>('treeDefaultExpandedKeys');
        const [treeExpandAction, setTreeExpandAction] = hooks.useState<any>('treeExpandAction');
        const [treeExpandedKeys, setTreeExpandedKeys] = hooks.useState<any>('treeExpandedKeys');
        const [treeIcon, setTreeIcon] = hooks.useState<boolean>('treeIcon');
        const [treeLine, setTreeLine] = hooks.useState<boolean>('treeLine');
        const [treeLoadedKeys, setTreeLoadedKeys] = hooks.useState<any>('treeLoadedKeys');
        const [treeNodeFilterProp, setTreeNodeFilterProp] = hooks.useState<string>('treeNodeFilterProp');
        const [treeNodeLabelProp, setTreeNodeLabelProp] = hooks.useState<string>('treeNodeLabelProp');
        const [value, setValue] = hooks.useState<string>('value');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [virtual, setVirtual] = hooks.useState<boolean>('virtual');

        // maxTagPlaceholder
        const [hasMaxTagPlaceholder, setHasMaxTagPlaceholder] = hooks.useState<boolean>('hasMaxTagPlaceholder');
        const maxTagPlaceholder = hasMaxTagPlaceholder == true ? hooks.useContent('maxTagPlaceholderWrapper') : null;
        // notFoundContent
        const [hasNotFoundContent, setHasNotFoundContent] = hooks.useState<boolean>('hasNotFoundContent');
        const notFoundContent = hasNotFoundContent == true ? hooks.useContent('notFoundContentWrapper') : null;
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefix = hasPrefix == true ? hooks.useContent('prefixWrapper') : null;
        // suffixIcon
        const [hasSuffixIcon, setHasSuffixIcon] = hooks.useState<boolean>('hasSuffixIcon');
        const suffixIcon = hasSuffixIcon == true ? hooks.useContent('suffixIconWrapper') : null;
        // switcherIcon
        const [hasSwitcherIcon, setHasSwitcherIcon] = hooks.useState<boolean>('hasSwitcherIcon');
        const switcherIcon = hasSwitcherIcon == true ? hooks.useContent('switcherIconWrapper') : null;

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('treeSelectChange');
        const onChange = (value: any, labelList: any, extra: any) => {
            fireChangeEvent({ value: value, labelList: labelList });
            //console.log('onChange value', value);
            // console.log("labelList", labelList);
            setValue(value);
        };
        const fireSearchEvent = hooks.useCustomEvent<any>('treeSelectSearch');
        const onSearch = (e: any) => {
            fireSearchEvent({});
        };
        const fireSelectEvent = hooks.useCustomEvent<any>('treeSelectSelect');
        const onSelect = (value: any, item: any) => {
            //console.log("value", value);
            //console.log("item", item);
            fireSelectEvent({ value: value, item: item });
        };
        const fireTreeExpandEvent = hooks.useCustomEvent<any>('treeSelectTreeExpand');
        const onTreeExpand = (e: any) => {
            fireTreeExpandEvent({});
        };
        const firePopupScrollEvent = hooks.useCustomEvent<any>('treeSelectPopupScroll');
        const onPopupScroll = (e: any) => {
            firePopupScrollEvent({});
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <TreeSelect
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoClearSearchValue={autoClearSearchValue}
        defaultOpen={defaultOpen}
        defaultValue={defaultValue}
        disabled={disabled}
        popupMatchSelectWidth={popupMatchSelectWidth}
        //popupRender={popupRender}
        fieldNames={fieldNames}
        filterTreeNode={filterTreeNode}
        getPopupContainer={getPopupContainer}
        labelInValue={labelInValue}
        listHeight={listHeight}
        loadData={loadData}
        maxCount={maxCount}
        maxTagCount={maxTagCount}
        maxTagTextLength={maxTagTextLength}
        multiple={multiple}
        open={open}
        placeholder={placeholder}
        placement={placement}
        searchValue={searchValue}
        showCheckedStrategy={showCheckedStrategy}
        showSearch={showSearch}
        size={size}
        status={status}
        tagRender={tagRender}
        treeCheckable={treeCheckable}
        treeCheckStrictly={treeCheckStrictly}
        treeData={treeData}
        treeDataSimpleMode={treeDataSimpleMode}
        treeTitleRender={treeTitleRender}
        treeDefaultExpandAll={treeDefaultExpandAll}
        treeDefaultExpandedKeys={treeDefaultExpandedKeys}
        treeExpandAction={treeExpandAction}
        treeExpandedKeys={treeExpandedKeys}
        treeIcon={treeIcon}
        treeLine={treeLine}
        treeLoadedKeys={treeLoadedKeys}
        treeNodeFilterProp={treeNodeFilterProp}
        treeNodeLabelProp={treeNodeLabelProp}
        value={value}
        variant={variant}
        virtual={virtual}
        // reactNode
        maxTagPlaceholder={maxTagPlaceholder}
        notFoundContent={notFoundContent}
        prefix={prefix}
        suffixIcon={suffixIcon}
        switcherIcon={switcherIcon}
        // event
        onChange={onChange}
        onSearch={onSearch}
        onSelect={onSelect}
        onTreeExpand={onTreeExpand}
        onPopupScroll={onPopupScroll}></TreeSelect>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-tree-select', AntdTreeSelectElement);
