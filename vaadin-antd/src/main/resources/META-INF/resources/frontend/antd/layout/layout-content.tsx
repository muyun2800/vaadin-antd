import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Layout } from 'antd';
const { Content } = Layout;
import { useThemeStore } from '../common/store/theme-store';

class AntdContentElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        // 让本组件占满父容器
        //  const boxStyle = {
        //    width: '100%',
        //    height: '100%',
        //    backgroundColor: 'transparent'
        // };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Content className={reactClassName} style={reactStyle}>
        {contentWrapper}
        </Content>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-layout-content', AntdContentElement);
