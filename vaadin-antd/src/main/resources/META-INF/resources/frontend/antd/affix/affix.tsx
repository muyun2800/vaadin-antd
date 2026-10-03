import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Affix, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdAffixElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [offsetBottom, setOffsetBottom] = hooks.useState<number>('offsetBottom');
        const [offsetTop, setOffsetTop] = hooks.useState<number>('offsetTop');
        const [target, setTarget] = hooks.useState<any>('target');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('affixChange');
        const onChange = (value: any) => {
            fireChangeEvent({ value });
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Affix
        className={reactClassName}
        style={reactStyle}
        offsetBottom={offsetBottom}
        offsetTop={offsetTop}
        target={target}
        // reactNode
        // event
        onChange={onChange}>
        {contentWrapper}
        </Affix>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-affix', AntdAffixElement);
