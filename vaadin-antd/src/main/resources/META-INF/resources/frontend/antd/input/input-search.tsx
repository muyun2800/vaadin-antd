import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Input } from 'antd';
import useCommonProps from './input-props';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdInputSearchElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        // const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        // const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        // const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        // const [count, setCount] = hooks.useState<any>('count');
        // const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        // const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        // const [readOnly, setReadOnly] = hooks.useState<boolean>('readOnly');
        // //  const [ id, setId] = hooks.useState<string>('id');
        // const [maxLength, setMaxLength] = hooks.useState<number>('maxLength');
        // // const [prefix, setPrefix] = hooks.useState<string>('prefix');
        // //const [suffix, setSuffix] = hooks.useState<string>('suffix');
        // const [showCount, setShowCount] = hooks.useState<boolean>('showCount');
        // const [status, setStatus] = hooks.useState<any>('status');
        // const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        // const [size, setSize] = hooks.useState<any>('size');
        // const [type, setType] = hooks.useState<string>('type');
        // const [value, setValue] = hooks.useState<string>('value');
        // const [variant, setVariant] = hooks.useState<any>('variant');

        // todo 事件处理
        // const [onChange, setOnChange] = hooks.useState<string>('onChange');
        // const [onPressEnter, setOnPressEnter] = hooks.useState<string>('onPressEnter');
        // const [onClear, setOnClear] = hooks.useState<any>('onClear');

        // 公共的属性
        const { commonGetters, commonSetters } = useCommonProps(hooks);

        // 内容包装器。 注意：addonAfter 和 enterButton 冲突, 移除
        // addonBefore
        const [hasAddonBefore, setHasAddonBefore] = hooks.useState<boolean>('hasAddonBefore');
        const addonBeforeWrapper = hooks.useContent2('addonBeforeWrapper', hasAddonBefore);
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefixWrapper = hooks.useContent2('prefixWrapper', hasPrefix);
        // suffix
        // const [hasSuffix, setHasSuffix] = hooks.useState<boolean>('hasSuffix');
        const suffixWrapper = hooks.useContent('suffixWrapper');

        // Search 特有的
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [enterButton, setEnterButton] = hooks.useState<any>('enterButton');
        //
        const fireSearchEvent = hooks.useCustomEvent<any>('inputSearch');
        const onSearch = (value: string) => {
            fireSearchEvent({ value });
        };
        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Input.Search
        // 公共的属性
    {...commonGetters}
    // reactNode
    addonBefore={addonBeforeWrapper}
    prefix={prefixWrapper}
    suffix={suffixWrapper}
    // event
    // onPressEnter={onPressEnter}
    // onClear={onClear}
    // Search 特有的
    loading={loading}
    enterButton={enterButton}
    onSearch={onSearch}></Input.Search>
    </ConfigProvider>
    );
}
}

customElements.define('antd-input-search', AntdInputSearchElement);
