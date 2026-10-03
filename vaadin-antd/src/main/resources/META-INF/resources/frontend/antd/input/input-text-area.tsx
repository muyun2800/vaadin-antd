import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Input } from 'antd';
import useCommonProps from './input-props';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdInputTextAreaElement extends ReactAdapterElement {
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
        // const [onChange, setOnChange] = hooks.useState<string>('onChange');
        // const [onPressEnter, setOnPressEnter] = hooks.useState<any>('onPressEnter');
        // const [onClear, setOnClear] = hooks.useState<any>('onClear');

        // 公共的属性
        const { commonGetters, commonSetters } = useCommonProps(hooks);

        // 内容包装器。 注意： 无 addonBefore addonAfter suffix prefix等属性

        // textArea特有的
        const [autoSize, setAutoSize] = hooks.useState<boolean>('autoSize');
        const [rows, setRows] = hooks.useState<number>('rows');

        //

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Input.TextArea
        // 公共的属性
    {...commonGetters}
    // onPressEnter={onPressEnter}
    //  onClear={onClear}
    // textArea特有的
    autoSize={autoSize}
    rows={rows}></Input.TextArea>
    </ConfigProvider>
    );
}
}

customElements.define('antd-input-text-area', AntdInputTextAreaElement);
