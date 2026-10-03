import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Col, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdColElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [flex, setFlex] = hooks.useState<number>('flex');
        const [offset, setOffset] = hooks.useState<number>('offset');
        const [order, setOrder] = hooks.useState<number>('order');
        const [pull, setPull] = hooks.useState<number>('pull');
        const [push, setPush] = hooks.useState<number>('push');
        const [span, setSpan] = hooks.useState<number>('span');
        const [xs, setXs] = hooks.useState<number>('xs');
        const [sm, setSm] = hooks.useState<number>('sm');
        const [md, setMd] = hooks.useState<number>('md');
        const [lg, setLg] = hooks.useState<number>('lg');
        const [xl, setXl] = hooks.useState<number>('xl');
        const [xxl, setXxl] = hooks.useState<number>('xxl');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Col
        className={reactClassName}
        style={reactStyle}
        flex={flex}
        offset={offset}
        order={order}
        pull={pull}
        push={push}
        span={span}
        xs={xs}
        sm={sm}
        md={md}
        lg={lg}
        xl={xl}
        xxl={xxl}

        // reactNode
        // event
        >
        {contentWrapper}
        </Col>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-col', AntdColElement);
