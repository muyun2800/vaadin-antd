import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Space } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntSpaceElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<any>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<any>('reactStyle');
        const [align, setAlign] = hooks.useState<any>('align');
        const [direction, setDirection] = hooks.useState<any>('direction');
        const [size, setSize] = hooks.useState<any>('size');
        const [split, setSplit] = hooks.useState<string>('split');
        const [wrap, setWrap] = hooks.useState<boolean>('wrap');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Space
        // className={reactClassName}
        classNames={reactClassName}
        style={reactStyle}
        align={align}
        direction={direction}
        size={size}
        split={split}
        wrap={wrap}>
        {contentWrapper}
        </Space>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-space', AntSpaceElement);
