import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Statistic } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdStatisticElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [decimalSeparator, setDecimalSeparator] = hooks.useState<string>('decimalSeparator');
        const [formatter, setFormatter] = hooks.useState<any>('formatter');
        const [groupSeparator, setGroupSeparator] = hooks.useState<string>('groupSeparator');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [precision, setPrecision] = hooks.useState<number>('precision');
        const [value, setValue] = hooks.useState<number>('value');
        const [valueStyle, setValueStyle] = hooks.useState<React.CSSProperties>('valueStyle');

        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefix = hasPrefix == true ? hooks.useContent('prefixWrapper') : null;
        // suffix
        const [hasSuffix, setHasSuffix] = hooks.useState<boolean>('hasSuffix');
        const suffix = hasSuffix == true ? hooks.useContent('suffixWrapper') : null;
        // title
        const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
        const title = hasTitle == true ? hooks.useContent('titleWrapper') : null;

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Statistic
        className={reactClassName}
        style={reactStyle}
        decimalSeparator={decimalSeparator}
        formatter={formatter}
        groupSeparator={groupSeparator}
        loading={loading}
        precision={precision}
        value={value}
        valueStyle={valueStyle}
        // reactNode
        prefix={prefix}
        suffix={suffix}
        title={title}
        // event
        ></Statistic>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-statistic', AntdStatisticElement);
