import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Space } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSpaceCompactElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [block, setBlock] = hooks.useState<boolean>('block');
        const [direction, setDirection] = hooks.useState<any>('direction');
        const [size, setSize] = hooks.useState<any>('size');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Space.Compact className={reactClassName} style={reactStyle} block={block} direction={direction} size={size}>
        {contentWrapper}
        </Space.Compact>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-space-compact', AntdSpaceCompactElement);
