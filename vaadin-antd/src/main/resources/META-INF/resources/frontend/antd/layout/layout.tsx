import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Layout } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdLayoutElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [hasSider, setHasSider] = hooks.useState<boolean>('hasSider');

        // 让本组件占满父容器
        // const boxStyle = {
        //   width: '100%',
        //   height: '100%',
        //   backgroundColor: 'transparent'
        // };

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Layout className={reactClassName} style={reactStyle} hasSider={hasSider}>
        {contentWrapper}
        </Layout>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-layout', AntdLayoutElement);
