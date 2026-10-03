import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Input } from 'antd';
import useCommonProps from './input-props';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdInputPasswordElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        // const [autoComplete, setAutoComplete] = hooks.useState<string>('autoComplete');
        // const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        // const [visibilityToggle, setVisibilityToggle] = hooks.useState<boolean>('visibilityToggle');
        // const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        // const [readOnly, setReadOnly] = hooks.useState<boolean>('readOnly');
        // const [reactId, setReactId] = hooks.useState<string>('reactId');
        // const [size, setSize] = hooks.useState<any>('size');
        // const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        // const [value, setValue] = hooks.useState<string>('value');
        // //
        // const [status, setStatus] = hooks.useState<any>('status');

        // 公共的属性
        const { commonGetters, commonSetters } = useCommonProps(hooks);

        // 内容包装器。注意，这里不需要 suffix
        // addonBefore
        const [hasAddonBefore, setHasAddonBefore] = hooks.useState<boolean>('hasAddonBefore');
        const addonBeforeWrapper = hooks.useContent2('addonBeforeWrapper', hasAddonBefore);
        // addonAfter
        const [hasAddonAfter, setHasAddonAfter] = hooks.useState<boolean>('hasAddonAfter');
        const addonAfterWrapper = hooks.useContent2('addonAfterWrapper', hasAddonAfter);
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefixWrapper = hooks.useContent2('prefixWrapper', hasPrefix);
        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Input.Password
        // 公共的属性
    {...commonGetters}
    // autoComplete={autoComplete}
    // placeholder={placeholder}
    // visibilityToggle={visibilityToggle}
    // disabled={disabled}
    // readOnly={readOnly}
    // id={reactId}
    // size={size}
    // defaultValue={defaultValue}
    // value={value}
    // status={status}
    // reactNode. 注意，这里不需要 suffix
    addonBefore={addonBeforeWrapper}
    addonAfter={addonAfterWrapper}
    prefix={prefixWrapper}></Input.Password>
    </ConfigProvider>
    );
}
}

customElements.define('antd-input-password', AntdInputPasswordElement);
