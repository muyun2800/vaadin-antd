import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Layout } from 'antd';
import { CollapseType } from 'antd/es/layout/Sider';
const { Sider } = Layout;
import { useThemeStore } from '../common/store/theme-store';

class AntdSiderElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [breakpoint, setBreakpoint] = hooks.useState<any>('breakpoint');

        const [collapsed, setCollapsed] = hooks.useState<boolean>('collapsed');
        const [collapsedWidth, setCollapsedWidth] = hooks.useState<number>('collapsedWidth');
        const [collapsible, setCollapsible] = hooks.useState<boolean>('collapsible');
        const [defaultCollapsed, setDefaultCollapsed] = hooks.useState<boolean>('defaultCollapsed');
        const [reverseArrow, setReverseArrow] = hooks.useState<boolean>('reverseArrow');

        const [theme, setTheme] = hooks.useState<any>('theme');
        const [trigger, setTrigger] = hooks.useState<string>('trigger');
        const [width, setWidth] = hooks.useState<string>('width');
        const [zeroWidthTriggerStyle, setZeroWidthTriggerStyle] = hooks.useState<any>('zeroWidthTriggerStyle');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // 让本组件占满父容器
        //  const boxStyle = {
        //    width: '100%',
        //    height: '100%',
        //    backgroundColor: 'transparent'
        // };

        // 事件
        const fireBreakpointEvent = hooks.useCustomEvent<any>('siderBreakpoint');
        const onBreakpoint = (broken: boolean) => {
            fireBreakpointEvent({ broken });
        };
        //
        const fireCollapseEvent = hooks.useCustomEvent<any>('siderCollapse');
        const onCollapse = (collapsed: boolean, type: CollapseType) => {
            fireCollapseEvent({ collapsed, type });
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Sider
        className={reactClassName}
        style={reactStyle}
        breakpoint={breakpoint}
        collapsed={collapsed}
        collapsedWidth={collapsedWidth}
        collapsible={collapsible}
        defaultCollapsed={defaultCollapsed}
        reverseArrow={reverseArrow}
        theme={theme}
        trigger={trigger}
        width={width}
        zeroWidthTriggerStyle={zeroWidthTriggerStyle}
        // todo 事件处理
        onBreakpoint={onBreakpoint}
        onCollapse={onCollapse}>
        {contentWrapper}
        </Sider>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-layout-sider', AntdSiderElement);
