import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Mentions } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdMentionsElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [autoSize, setAutoSize] = hooks.useState<boolean>('autoSize');
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        const [filterOption, setFilterOption] = hooks.useState<any>('filterOption');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [prefix, setPrefix] = hooks.useState<string>('prefix');
        const [split, setSplit] = hooks.useState<string>('split');
        const [status, setStatus] = hooks.useState<any>('status');
        const [validateSearch, setValidateSearch] = hooks.useState<any>('validateSearch');
        const [value, setValue] = hooks.useState<string>('value');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [options, setOptions] = hooks.useState<any>('options');

        // notFoundContent
        const [hasNotFoundContent, setHasNotFoundContent] = hooks.useState<boolean>('hasNotFoundContent');
        const notFoundContent = hasNotFoundContent == true ? hooks.useContent('notFoundContentWrapper') : null;

        // event
        const fireBlurEvent = hooks.useCustomEvent<any>('mentionsBlur');
        const onBlur = (e: any) => {
            fireBlurEvent({});
        };
        const fireChangeEvent = hooks.useCustomEvent<any>('mentionsChange');
        const onChange = (text: string) => {
            fireChangeEvent({ text });
            setValue(text);
        };
        const fireClearEvent = hooks.useCustomEvent<any>('mentionsClear');
        const onClear = () => {
            fireClearEvent({});
        };
        const fireFocusEvent = hooks.useCustomEvent<any>('mentionsFocus');
        const onFocus = (e: any) => {
            fireFocusEvent({});
        };
        const fireResizeEvent = hooks.useCustomEvent<any>('mentionsResize');
        const onResize = (e: any) => {
            fireResizeEvent({});
        };
        const fireSearchEvent = hooks.useCustomEvent<any>('mentionsSearch');
        const onSearch = (e: any) => {
            fireSearchEvent({});
        };
        const fireSelectEvent = hooks.useCustomEvent<any>('mentionsSelect');
        const onSelect = (option: any, prefix: any) => {
            fireSelectEvent({ key: option.key, value: option.value });
        };
        const firePopupScrollEvent = hooks.useCustomEvent<any>('mentionsPopupScroll');
        const onPopupScroll = (e: any) => {
            firePopupScrollEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Mentions
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoFocus={autoFocus}
        autoSize={autoSize}
        defaultValue={defaultValue}
        filterOption={filterOption}
        getPopupContainer={getPopupContainer}
        placement={placement}
        prefix={prefix}
        split={split}
        status={status}
        validateSearch={validateSearch}
        value={value}
        variant={variant}
        options={options}
        // reactNode
        notFoundContent={notFoundContent}
        // event
        onBlur={onBlur}
        onChange={onChange}
        onClear={onClear}
        onFocus={onFocus}
        onResize={onResize}
        onSearch={onSearch}
        onSelect={onSelect}
        onPopupScroll={onPopupScroll}></Mentions>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-mentions', AntdMentionsElement);
