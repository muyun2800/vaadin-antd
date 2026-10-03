import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Select } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSelectElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoClearSearchValue, setAutoClearSearchValue] = hooks.useState<boolean>('autoClearSearchValue');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [defaultActiveFirstOption, setDefaultActiveFirstOption] = hooks.useState<boolean>('defaultActiveFirstOption');
        const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
        const [defaultValue, setDefaultValue] = hooks.useState<number>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [popupClassName, setPopupClassName] = hooks.useState<string>('popupClassName');
        const [popupMatchSelectWidth, setPopupMatchSelectWidth] = hooks.useState<boolean>('popupMatchSelectWidth');
        // const [dropdownRender, setDropdownRender] = hooks.useState<string>('dropdownRender');
        const [dropdownStyle, setDropdownStyle] = hooks.useState<React.CSSProperties>('dropdownStyle');
        const [fieldNames, setFieldNames] = hooks.useState<any>('fieldNames');
        const [filterOption, setFilterOption] = hooks.useState<boolean>('filterOption');
        const [filterSort, setFilterSort] = hooks.useState<any>('filterSort');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [labelInValue, setLabelInValue] = hooks.useState<boolean>('labelInValue');
        const [listHeight, setListHeight] = hooks.useState<number>('listHeight');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [maxCount, setMaxCount] = hooks.useState<number>('maxCount');
        const [maxTagCount, setMaxTagCount] = hooks.useState<number>('maxTagCount');
        const [maxTagTextLength, setMaxTagTextLength] = hooks.useState<number>('maxTagTextLength');
        const [mode, setMode] = hooks.useState<any>('mode');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [optionFilterProp, setOptionFilterProp] = hooks.useState<string>('optionFilterProp');
        const [optionLabelProp, setOptionLabelProp] = hooks.useState<string>('optionLabelProp');
        const [options, setOptions] = hooks.useState<any>('options');
        const [optionRender, setOptionRender] = hooks.useState<any>('optionRender');
        const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [searchValue, setSearchValue] = hooks.useState<string>('searchValue');
        const [showSearch, setShowSearch] = hooks.useState<boolean>('showSearch');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');
        const [tagRender, setTagRender] = hooks.useState<any>('tagRender');
        const [labelRender, setLabelRender] = hooks.useState<any>('labelRender');
        const [tokenSeparators, setTokenSeparators] = hooks.useState<any>('tokenSeparators');
        const [value, setValue] = hooks.useState<any>('value');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [virtual, setVirtual] = hooks.useState<boolean>('virtual');

        // maxTagPlaceholder
        const [hasMaxTagPlaceholder, setHasMaxTagPlaceholder] = hooks.useState<boolean>('hasMaxTagPlaceholder');
        const maxTagPlaceholderWrapper = hooks.useContent('maxTagPlaceholderWrapper');
        const maxTagPlaceholder = hasMaxTagPlaceholder == true ? maxTagPlaceholderWrapper : undefined;
        // menuItemSelectedIcon
        const [hasMenuItemSelectedIcon, setHasMenuItemSelectedIcon] = hooks.useState<boolean>('hasMenuItemSelectedIcon');
        const menuItemSelectedIconWrapper = hooks.useContent('menuItemSelectedIconWrapper');
        const menuItemSelectedIcon = hasMenuItemSelectedIcon == true ? menuItemSelectedIconWrapper : undefined;
        // notFoundContent
        const [hasNotFoundContent, setHasNotFoundContent] = hooks.useState<boolean>('hasNotFoundContent');
        const notFoundContentWrapper = hooks.useContent('notFoundContentWrapper');
        const notFoundContent = hasNotFoundContent == true ? notFoundContentWrapper : undefined;
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefixWrapper = hooks.useContent('prefixWrapper');
        const prefix = hasPrefix == true ? prefixWrapper : undefined;
        // removeIcon
        const [hasRemoveIcon, setHasRemoveIcon] = hooks.useState<boolean>('hasRemoveIcon');
        const removeIconWrapper = hooks.useContent('removeIconWrapper');
        const removeIcon = hasRemoveIcon == true ? removeIconWrapper : undefined;
        // suffixIcon
        const [hasSuffixIcon, setHasSuffixIcon] = hooks.useState<boolean>('hasSuffixIcon');
        const suffixIconWrapper = hooks.useContent('suffixIconWrapper');
        const suffixIcon = hasSuffixIcon == true ? suffixIconWrapper : undefined;

        // event
        // const fireBlurEvent = hooks.useCustomEvent<any>('blur');
        // const fireClearEvent = hooks.useCustomEvent<any>('clear');
        // const fireDeselectEvent = hooks.useCustomEvent<any>('deselect');
        // const fireDropdownVisibleChangeEvent = hooks.useCustomEvent<any>('dropdownVisibleChange');
        // const fireFocusEvent = hooks.useCustomEvent<any>('focus');
        // const fireInputKeyDownEvent = hooks.useCustomEvent<any>('inputKeyDown');
        // const firePopupScrollEvent = hooks.useCustomEvent<any>('popupScroll');
        // const fireSelectEvent = hooks.useCustomEvent<any>('select');

        const fireSearchEvent = hooks.useCustomEvent<any>('selectSearch');
        const onSearch = (value: any) => {
            fireSearchEvent({ value });
        };
        //
        const fireChangeEvent = hooks.useCustomEvent<any>('selectChange');
        const onChange = (value: any) => {
            //console.log('select change:', value);
            setValue(value);
            fireChangeEvent({ value });
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Select
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoClearSearchValue={autoClearSearchValue}
        autoFocus={autoFocus}
        defaultActiveFirstOption={defaultActiveFirstOption}
        defaultOpen={defaultOpen}
        defaultValue={defaultValue}
        disabled={disabled}
        popupClassName={popupClassName}
        popupMatchSelectWidth={popupMatchSelectWidth}
        //  dropdownRender={dropdownRender}
        dropdownStyle={dropdownStyle}
        fieldNames={fieldNames}
        filterOption={filterOption}
        filterSort={filterSort}
        getPopupContainer={getPopupContainer}
        labelInValue={labelInValue}
        listHeight={listHeight}
        loading={loading}
        maxCount={maxCount}
        maxTagCount={maxTagCount}
        maxTagTextLength={maxTagTextLength}
        mode={mode}
        open={open}
        optionFilterProp={optionFilterProp}
        optionLabelProp={optionLabelProp}
        options={options}
        optionRender={optionRender}
        placeholder={placeholder}
        placement={placement}
        searchValue={searchValue}
        showSearch={showSearch}
        size={size}
        status={status}
        tagRender={tagRender}
        labelRender={labelRender}
        tokenSeparators={tokenSeparators}
        value={value}
        variant={variant}
        virtual={virtual}
        // reactNode
        maxTagPlaceholder={maxTagPlaceholder}
        menuItemSelectedIcon={menuItemSelectedIcon}
        notFoundContent={notFoundContent}
        prefix={prefix}
        removeIcon={removeIcon}
        suffixIcon={suffixIcon}


        // event
        // onBlur={(e) => fireBlurEvent()}
        onChange={onChange}
        //  onClear={(e) => fireClearEvent()}
        //   onDeselect={(e) => fireDeselectEvent()}
        //  onDropdownVisibleChange={(e) => fireDropdownVisibleChangeEvent()}
        //  onFocus={(e) => fireFocusEvent()}
        //  onInputKeyDown={(e) => fireInputKeyDownEvent()}
        //  onPopupScroll={(e) => firePopupScrollEvent()}
        onSearch={onSearch}
        //  onSelect={(e) => fireSelectEvent()}
        ></Select>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-select', AntdSelectElement);
