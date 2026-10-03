import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Row } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdRowElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [align, setAlign] = hooks.useState<any>('align');
        const [gutter, setGutter] = hooks.useState<number | object>('gutter');
        const [justify, setJustify] = hooks.useState<any>('justify');
        const [wrap, setWrap] = hooks.useState<boolean>('wrap');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Row
        align={align}
        gutter={gutter}
        justify={justify}
        wrap={wrap}
        // 样式相关
        style={reactStyle}
        className={reactClassName}
        // reactNode
        // event
        >
        {contentWrapper}
        </Row>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-row', AntdRowElement);
