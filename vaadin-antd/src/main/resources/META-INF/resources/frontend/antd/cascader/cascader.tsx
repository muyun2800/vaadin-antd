import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Cascader, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCascaderElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoClearSearchValue, setAutoClearSearchValue] = hooks.useState<boolean>('autoClearSearchValue');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [changeOnSelect, setChangeOnSelect] = hooks.useState<boolean>('changeOnSelect');

        //const [ reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
        const [defaultValue, setDefaultValue] = hooks.useState<any>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [displayRender, setDisplayRender] = hooks.useState<any>('displayRender');
        const [tagRender, setTagRender] = hooks.useState<any>('tagRender');
        const [popupRender, setPopupRender] = hooks.useState<string>('popupRender');
        const [expandTrigger, setExpandTrigger] = hooks.useState<any>('expandTrigger');
        const [fieldNames, setFieldNames] = hooks.useState<any>('fieldNames');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [loadData, setLoadData] = hooks.useState<any>('loadData');
        const [maxTagCount, setMaxTagCount] = hooks.useState<number>('maxTagCount');
        const [maxTagTextLength, setMaxTagTextLength] = hooks.useState<number>('maxTagTextLength');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [options, setOptions] = hooks.useState<any>('options');
        const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [showSearch, setShowSearch] = hooks.useState<boolean>('showSearch');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');

        const [value, setValue] = hooks.useState<any>('value');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
        const [showCheckedStrategy, setShowCheckedStrategy] = hooks.useState<any>('showCheckedStrategy');
        const [searchValue, setSearchValue] = hooks.useState<string>('searchValue');
        const [popupMenuColumnStyle, setPopupMenuColumnStyle] = hooks.useState<React.CSSProperties>('popupMenuColumnStyle');
        const [optionRender, setOptionRender] = hooks.useState<any>('optionRender');

        // expandIcon
        const [hasExpandIcon, setHasExpandIcon] = hooks.useState<boolean>('hasExpandIcon');
        const expandIcon = hasExpandIcon == true ? hooks.useContent('expandIconWrapper') : null;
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
        // removeIcon
        const [hasRemoveIcon, setHasRemoveIcon] = hooks.useState<boolean>('hasRemoveIcon');
        const removeIcon = hasRemoveIcon == true ? hooks.useContent('removeIconWrapper') : null;

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('cascaderChange');
        const onChange = (value: any, selectOptions: any) => {
            // console.log("value:", value)
            //console.log("selectOptions:", selectOptions)
            fireChangeEvent({ value: value });
            setValue(value);
        };
        // const fireOpenChangeEvent = hooks.useCustomEvent<any>('cascaderOpenChange');
        // const onOpenChange = (e) => {
        //   fireOpenChangeEvent();
        // };
        const fireSearchEvent = hooks.useCustomEvent<any>('cascaderSearch');
        const onSearch = (value: string) => {
            fireSearchEvent({ value: value });
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Cascader
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoClearSearchValue={autoClearSearchValue}
        autoFocus={autoFocus}
        changeOnSelect={changeOnSelect}
        defaultOpen={defaultOpen}
        defaultValue={defaultValue}
        disabled={disabled}
        displayRender={displayRender}
        tagRender={tagRender}
        // popupRender={popupRender}
        expandTrigger={expandTrigger}
        fieldNames={fieldNames}
        getPopupContainer={getPopupContainer}
        loadData={loadData}
        maxTagCount={maxTagCount}
        maxTagTextLength={maxTagTextLength}
        open={open}
        options={options}
        placeholder={placeholder}
        placement={placement}
        showSearch={showSearch}
        size={size}
        status={status}
        value={value}
        variant={variant}
        multiple={multiple}
        showCheckedStrategy={showCheckedStrategy}
        searchValue={searchValue}
        // popupMenuColumnStyle={popupMenuColumnStyle}
        optionRender={optionRender}
        // reactNode
        expandIcon={expandIcon}
        maxTagPlaceholder={maxTagPlaceholder}
        notFoundContent={notFoundContent}
        prefix={prefix}
        suffixIcon={suffixIcon}
        removeIcon={removeIcon}
        // event
        onChange={onChange}
        // onOpenChange={onOpenChange}
        onSearch={onSearch}></Cascader>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-cascader', AntdCascaderElement);
