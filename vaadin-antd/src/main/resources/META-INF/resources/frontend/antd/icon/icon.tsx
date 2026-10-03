import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';

import * as AllIcons from '@ant-design/icons';
import { pickMouseEventArgs } from '../common/event-util';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';



class AntIconElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [rotate, setRotate] = hooks.useState<number>('rotate');
        const [spin, setSpin] = hooks.useState<boolean>('spin');
        const [twoToneColor, setTwoToneColor] = hooks.useState<string>('twoToneColor');
        // 自定义 iconName
        const [iconName, setIconName] = hooks.useState<string>('iconName');

        // 图标名称到组件的映射
        // @ts-ignore
        const Icon = AllIcons[iconName] as any;

        // 事件
        const fireClickEvent = hooks.useCustomEvent<any>('mouseClick');
        const onClick = (e: any) => {
            fireClickEvent({ mouseEventArgs: pickMouseEventArgs(e) });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);


        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Icon
        className={reactClassName}
        style={reactStyle}
        //

        rotate={rotate}
        spin={spin}
        //
        twoToneColor={twoToneColor}
        // 事件
        onClick={onClick}
        /></ConfigProvider>
        );
    }
}

customElements.define('antd-icon', AntIconElement);
