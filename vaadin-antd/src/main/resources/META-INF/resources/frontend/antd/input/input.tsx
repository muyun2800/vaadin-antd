import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement, useEffect, useRef } from 'react';
import React from 'react';
import { ConfigProvider, Input } from 'antd';
import useCommonProps from './input-props';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdInputElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        // 公共的属性
        const { commonGetters, commonSetters } = useCommonProps(hooks);
        // 内容包装器
        // addonBefore
        const [hasAddonBefore, setHasAddonBefore] = hooks.useState<boolean>('hasAddonBefore');
        const addonBeforeWrapper = hooks.useContent2('addonBeforeWrapper', hasAddonBefore);
        // addonAfter
        const [hasAddonAfter, setHasAddonAfter] = hooks.useState<boolean>('hasAddonAfter');
        const addonAfterWrapper = hooks.useContent2('addonAfterWrapper', hasAddonAfter);
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefixWrapper = hooks.useContent2('prefixWrapper', hasPrefix);
        // suffix
        // const [hasSuffix, setHasSuffix] = hooks.useState<boolean>('hasSuffix');
        const suffixWrapper = hooks.useContent('suffixWrapper');
        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Input
        // 公共的属性
    {...commonGetters}
    // reactNode
    addonBefore={addonBeforeWrapper}
    addonAfter={addonAfterWrapper}
    prefix={prefixWrapper}
    suffix={suffixWrapper}></Input>
    </ConfigProvider>
    );
}
}

customElements.define('antd-input', AntdInputElement);
