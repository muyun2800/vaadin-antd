import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { MouseEventHandler, ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, FloatButton } from 'antd';
import { pickMouseEventArgs } from '../common/event-util';

import { useThemeStore } from '../common/store/theme-store';

class AntFloatButtonElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [description, setDescription] = hooks.useState<string>('description');
        const [tooltip, setTooltip] = hooks.useState<string>('tooltip');
        const [type, setType] = hooks.useState<any>('type');
        const [shape, setShape] = hooks.useState<any>('shape');
        // const [onClick, setOnClick] = hooks.useState<string>('onClick');
        const [href, setHref] = hooks.useState<string>('href');
        const [target, setTarget] = hooks.useState<string>('target');
        const [htmlType, setHtmlType] = hooks.useState<any>('htmlType');
        const [badge, setBadge] = hooks.useState<any>('badge');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');

        // icon相关
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const icon = hasIcon == true ? hooks.useContent('iconWrapper') : null;

        const fireClickEvent = hooks.useCustomEvent<any>('mouseClick');
        const onClick = (e: any) => {
            fireClickEvent({ mouseEventArgs: pickMouseEventArgs(e) });
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <FloatButton
        style={reactStyle}
        className={reactClassName}
        description={description}
        tooltip={tooltip}
        type={type}
        shape={shape}
        //  onClick={onClick}
        href={href}
        target={target}
        htmlType={htmlType}
        badge={badge}
        icon={icon}
        onClick={onClick}></FloatButton>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-float-button', AntFloatButtonElement);
