import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Drawer } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdDrawerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [afterOpenChange, setAfterOpenChange] = hooks.useState<any>('afterOpenChange');

        // const [destroyOnClose, setDestroyOnClose] = hooks.useState<boolean>('destroyOnClose');
        // const [forceRender, setForceRender] = hooks.useState<boolean>('forceRender');
        // const [getContainer, setGetContainer] = hooks.useState<string>('getContainer');
        const [height, setHeight] = hooks.useState<number>('height');
        const [keyboard, setKeyboard] = hooks.useState<boolean>('keyboard');
        const [mask, setMask] = hooks.useState<boolean>('mask');
        const [maskClosable, setMaskClosable] = hooks.useState<boolean>('maskClosable');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [push, setPush] = hooks.useState<boolean>('push');
        const [rootStyle, setRootStyle] = hooks.useState<React.CSSProperties>('rootStyle');
        const [size, setSize] = hooks.useState<any>('size');

        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [width, setWidth] = hooks.useState<number>('width');
        const [zIndex, setZIndex] = hooks.useState<number>('zIndex');
        const [drawerRender, setDrawerRender] = hooks.useState<any>('drawerRender');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // closeIcon
        const [hasCloseIcon, setHasCloseIcon] = hooks.useState<boolean>('hasCloseIcon');
        const closeIcon = hasCloseIcon == true ? hooks.useContent('closeIconWrapper') : null;
        // extra
        const [hasExtra, setHasExtra] = hooks.useState<boolean>('hasExtra');
        const extra = hasExtra == true ? hooks.useContent('extraWrapper') : null;
        // footer
        const [hasFooter, setHasFooter] = hooks.useState<boolean>('hasFooter');
        const footer = hasFooter == true ? hooks.useContent('footerWrapper') : null;
        // title
        const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
        const titleWrapper = hasTitle == true ? hooks.useContent('titleWrapper') : null;

        // event
        const fireCloseEvent = hooks.useCustomEvent<any>('drawerClose');
        const onClose = (e: any) => {
            setOpen(false);
            fireCloseEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Drawer
        className={reactClassName}
        style={reactStyle}
        autoFocus={autoFocus}
        afterOpenChange={afterOpenChange}
        destroyOnClose={false}
        forceRender={true}
        getContainer={false}
        height={height}
        keyboard={keyboard}
        mask={mask}
        maskClosable={maskClosable}
        placement={placement}
        push={push}
        rootStyle={rootStyle}
        size={size}
        loading={loading}
        open={open}
        width={width}
        zIndex={zIndex}
        drawerRender={drawerRender}
        // reactNode
        closeIcon={closeIcon}
        extra={extra}
        footer={footer}
        title={titleWrapper}
        // event
        onClose={onClose}>
        {contentWrapper}
        </Drawer>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-drawer', AntdDrawerElement);
