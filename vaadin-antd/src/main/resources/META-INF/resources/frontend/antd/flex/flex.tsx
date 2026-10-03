import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Flex } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntFlexElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [vertical, setVertical] = hooks.useState<boolean>('vertical');
        const [wrap, setWrap] = hooks.useState<any>('wrap');
        const [justify, setJustify] = hooks.useState<string>('justify');
        const [align, setAlign] = hooks.useState<string>('align');
        const [flex, setFlex] = hooks.useState<string>('flex');
        const [gap, setGap] = hooks.useState<string | number>('gap');
        const [component, setComponent] = hooks.useState<string>('component');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // 让本组件占满父容器
        const boxStyle = {
            width: '100%',
            height: '100%',
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Flex
        className={reactClassName}
        style={reactStyle}
        vertical={vertical}
        wrap={wrap}
        justify={justify}
        align={align}
        flex={flex}
        gap={gap}
        component={component}>
        {contentWrapper}
        </Flex>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-flex', AntFlexElement);
