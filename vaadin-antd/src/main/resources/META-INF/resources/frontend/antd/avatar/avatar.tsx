import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Avatar, ConfigProvider } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdAvatarElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [text, setText] = hooks.useState<string>('text');

        const [alt, setAlt] = hooks.useState<string>('alt');
        const [gap, setGap] = hooks.useState<number>('gap');
        const [shape, setShape] = hooks.useState<any>('shape');
        const [size, setSize] = hooks.useState<number>('size');
        const [src, setSrc] = hooks.useState<string>('src');
        const [srcSet, setSrcSet] = hooks.useState<string>('srcSet');
        const [draggable, setDraggable] = hooks.useState<boolean>('draggable');
        const [crossOrigin, setCrossOrigin] = hooks.useState<any>('crossOrigin');
        // 内容包装器
        // const contentWrapper = hooks.useContent('contentWrapper');

        // icon
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const icon = hasIcon == true ? hooks.useContent('iconWrapper') : null;

        // event
        const fireErrorEvent = hooks.useCustomEvent<any>('avatarError');
        const onError = () => {
            fireErrorEvent({});
            return false;
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Avatar
        className={reactClassName}
        style={reactStyle}
        alt={alt}
        gap={gap}
        shape={shape}
        size={size}
        src={src}
        srcSet={srcSet}
        draggable={draggable}
        crossOrigin={crossOrigin}
        // reactNode
        icon={icon}
        // event
        onError={onError}>
        {text}
        </Avatar>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-avatar', AntdAvatarElement);
