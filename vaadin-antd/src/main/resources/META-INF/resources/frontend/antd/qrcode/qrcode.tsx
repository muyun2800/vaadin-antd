import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, QRCode } from 'antd';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdQRCodeElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [value, setValue] = hooks.useState<string>('value');
        const [type, setType] = hooks.useState<any>('type');
        const [icon, setIcon] = hooks.useState<string>('icon');
        const [size, setSize] = hooks.useState<number>('size');
        const [iconSize, setIconSize] = hooks.useState<number>('iconSize');
        const [color, setColor] = hooks.useState<string>('color');
        const [bgColor, setBgColor] = hooks.useState<string>('bgColor');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [errorLevel, setErrorLevel] = hooks.useState<any>('errorLevel');
        const [status, setStatus] = hooks.useState<any>('status');
        const [statusRender, setStatusRender] = hooks.useState<any>('statusRender');

        // event
        const fireRefreshEvent = hooks.useCustomEvent<any>('qRCodeRefresh');
        const onRefresh = () => {
            fireRefreshEvent({});
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <QRCode
        className={reactClassName}
        style={reactStyle}
        value={value}
        type={type}
        icon={icon}
        size={size}
        iconSize={iconSize}
        color={color}
        bgColor={bgColor}
        bordered={bordered}
        errorLevel={errorLevel}
        status={status}
        statusRender={statusRender}
        // reactNode
        // event
        onRefresh={onRefresh}></QRCode>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-qrcode', AntdQRCodeElement);
