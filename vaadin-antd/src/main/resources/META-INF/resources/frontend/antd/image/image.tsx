import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Image } from 'antd';
import { pickMouseEventArgs } from '../common/event-util';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';
class AntdImageElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [alt, setAlt] = hooks.useState<string>('alt');
        const [fallback, setFallback] = hooks.useState<string>('fallback');
        const [height, setHeight] = hooks.useState<number>('height');
        const [preview, setPreview] = hooks.useState<boolean>('preview');
        const [src, setSrc] = hooks.useState<string>('src');
        const [width, setWidth] = hooks.useState<number>('width');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // placeholder
        const [hasPlaceholder, setHasPlaceholder] = hooks.useState<boolean>('hasPlaceholder');
        const placeholder = hasPlaceholder == true ? hooks.useContent('placeholderWrapper') : null;

        // event
        const fireErrorEvent = hooks.useCustomEvent<any>('imageError');
        const onError = (e: any) => {
            fireErrorEvent({});
        };

        const fireClickEvent = hooks.useCustomEvent<any>('mouseClick');
        const onClick = (e: React.MouseEvent<HTMLDivElement>) => {
            fireClickEvent({ mouseEventArgs: pickMouseEventArgs(e) });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);
        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Image
        className={reactClassName}
        style={reactStyle}
        alt={alt}
        fallback={fallback}
        height={height}
        preview={preview}
        src={src}
        width={width}
        // reactNode
        placeholder={placeholder}
        //
        // event
        onError={onError}
        onClick={onClick}>
        {contentWrapper}
        </Image>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-image', AntdImageElement);
