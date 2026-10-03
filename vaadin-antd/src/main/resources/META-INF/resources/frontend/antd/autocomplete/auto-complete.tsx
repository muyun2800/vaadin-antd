import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { AutoComplete, ConfigProvider } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdAutoCompleteElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [backfill, setBackfill] = hooks.useState<boolean>('backfill');
        const [reactChildren, setReactChildren] = hooks.useState<string>('reactChildren');
        //  const [ reactChildren, setReactChildren] = hooks.useState<string>('reactChildren');
        const [defaultActiveFirstOption, setDefaultActiveFirstOption] = hooks.useState<boolean>('defaultActiveFirstOption');
        const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [popupRender, setPopupRender] = hooks.useState<string>('popupRender');
        const [popupMatchSelectWidth, setPopupMatchSelectWidth] = hooks.useState<boolean>('popupMatchSelectWidth');
        const [filterOption, setFilterOption] = hooks.useState<boolean>('filterOption');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [options, setOptions] = hooks.useState<any>('options');
        const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        const [status, setStatus] = hooks.useState<any>('status');
        const [size, setSize] = hooks.useState<any>('size');
        const [value, setValue] = hooks.useState<string>('value');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [virtual, setVirtual] = hooks.useState<boolean>('virtual');

        // notFoundContent
        const [hasNotFoundContent, setHasNotFoundContent] = hooks.useState<boolean>('hasNotFoundContent');
        const notFoundContent = hasNotFoundContent == true ? hooks.useContent('notFoundContentWrapper') : null;

        // event
        const fireSearchEvent = hooks.useCustomEvent<any>('autoCompleteSearch');
        const onSearch = (value: string) => {
            //console.log("value:", value)
            fireSearchEvent({ value: value });
        };
        const fireSelectEvent = hooks.useCustomEvent<any>('autoCompleteSelect');
        const onSelect = (value: any) => {
            // console.log("onSelect:", value)
            fireSelectEvent({ value: value });
        };
        const fireBlurEvent = hooks.useCustomEvent<any>('autoCompleteBlur');
        const onBlur = (e: any) => {
            fireBlurEvent({});
        };
        const fireChangeEvent = hooks.useCustomEvent<any>('autoCompleteChange');
        const onChange = (e: any) => {
            fireChangeEvent({});
        };
        const fireOpenChangeEvent = hooks.useCustomEvent<any>('autoCompleteOpenChange');
        const onOpenChange = (e: any) => {
            fireOpenChangeEvent({});
        };
        const fireFocusEvent = hooks.useCustomEvent<any>('autoCompleteFocus');
        const onFocus = (e: any) => {
            fireFocusEvent({});
        };
        const fireClearEvent = hooks.useCustomEvent<any>('autoCompleteClear');
        const onClear = () => {
            fireClearEvent({});
        };
        const fireInputKeyDownEvent = hooks.useCustomEvent<any>('autoCompleteInputKeyDown');
        const onInputKeyDown = (e: any) => {
            fireInputKeyDownEvent({});
        };
        const firePopupScrollEvent = hooks.useCustomEvent<any>('autoCompletePopupScroll');
        const onPopupScroll = (e: any) => {
            firePopupScrollEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <AutoComplete
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoFocus={autoFocus}
        backfill={backfill}
        children={reactChildren}
        defaultActiveFirstOption={defaultActiveFirstOption}
        defaultOpen={defaultOpen}
        defaultValue={defaultValue}
        disabled={disabled}
        // popupRender={popupRender}
        popupMatchSelectWidth={popupMatchSelectWidth}
        filterOption={filterOption}
        getPopupContainer={getPopupContainer}
        open={open}
        options={options}
        placeholder={placeholder}
        status={status}
        size={size}
        value={value}
        variant={variant}
        virtual={virtual}
        //reactNode
        notFoundContent={notFoundContent}
        // event
        onSearch={onSearch}
        onSelect={onSelect}
        onBlur={onBlur}
        onChange={onChange}
        //  onOpenChange={onOpenChange}
        onFocus={onFocus}
        onClear={onClear}
        onInputKeyDown={onInputKeyDown}
        onPopupScroll={onPopupScroll}></AutoComplete>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-auto-complete', AntdAutoCompleteElement);
