import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { useState, useEffect } from 'react';
import { ConfigProvider, Tooltip } from 'antd';
import { FullscreenOutlined, FullscreenExitOutlined } from '@ant-design/icons';
import { toggleFullScreen } from '../common/fullscreen-util';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntFullScreenIconElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [rotate, setRotate] = hooks.useState<number>('rotate');
        const [spin, setSpin] = hooks.useState<boolean>('spin');
        const [twoToneColor, setTwoToneColor] = hooks.useState<string>('twoToneColor');

        const [isFullscreen, setIsFullscreen] = useState(false);

        // 监听全屏状态变化
        useEffect(() => {
            const handleFullscreenChange = () => {
                setIsFullscreen(!!document.fullscreenElement);
            };
            document.addEventListener('fullscreenchange', handleFullscreenChange);
            return () => {
                document.removeEventListener('fullscreenchange', handleFullscreenChange);
            };
        }, []);

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        if (isFullscreen == false) {
        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Tooltip title="全屏">
        <FullscreenOutlined
        style={reactStyle}
        //
        className={reactClassName}
        rotate={rotate}
        spin={spin}
        //
        twoToneColor={twoToneColor}
        onClick={toggleFullScreen}
        />
        </Tooltip>
        </ConfigProvider>
        );
    } else {
return (
<ConfigProvider locale={globalLocale} theme={theme}>
<Tooltip title="退出全屏">
<FullscreenExitOutlined
style={reactStyle}
//
className={reactClassName}
rotate={rotate}
spin={spin}
//
twoToneColor={twoToneColor}
onClick={toggleFullScreen}
/>
</Tooltip>
</ConfigProvider>
);
}
}
}

customElements.define('antd-fullscreen-icon', AntFullScreenIconElement);
