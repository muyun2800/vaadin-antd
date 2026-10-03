import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Watermark } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdWatermarkElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [width, setWidth] = hooks.useState<number>('width');
        const [height, setHeight] = hooks.useState<number>('height');
        const [inherit, setInherit] = hooks.useState<boolean>('inherit');
        const [rotate, setRotate] = hooks.useState<number>('rotate');
        const [zIndex, setZIndex] = hooks.useState<number>('zIndex');
        const [image, setImage] = hooks.useState<string>('image');
        const [content, setContent] = hooks.useState<string | string[]>('content');
        const [font, setFont] = hooks.useState<any>('font');
        const [gap, setGap] = hooks.useState<any>('gap');
        const [offset, setOffset] = hooks.useState<any>('offset');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Watermark
        className={reactClassName}
        style={reactStyle}
        width={width}
        height={height}
        inherit={inherit}
        rotate={rotate}
        zIndex={zIndex}
        image={image}
        content={content}
        font={font}
        gap={gap}
        offset={offset}
        // reactNode
        // event
        >
        {contentWrapper}
        </Watermark>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-watermark', AntdWatermarkElement);
