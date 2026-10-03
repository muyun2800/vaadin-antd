import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Card, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCardGridElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [hoverable, setHoverable] = hooks.useState<boolean>('hoverable');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Card.Grid className={reactClassName} style={reactStyle} hoverable={hoverable}>
        {contentWrapper}
        </Card.Grid>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-card-grid', AntdCardGridElement);
