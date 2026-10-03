import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Modal } from 'antd';
import zh_CN from 'antd/es/locale/zh_CN';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdModalElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        // const [afterClose, setAfterClose] = hooks.useState<any>('afterClose');
        const [centered, setCentered] = hooks.useState<boolean>('centered');
        const [closable, setClosable] = hooks.useState<boolean>('closable');
        const [confirmLoading, setConfirmLoading] = hooks.useState<boolean>('confirmLoading');
        const [destroyOnClose, setdestroyOnClose] = hooks.useState<boolean>('destroyOnClose');
        const [focusTriggerAfterClose, setFocusTriggerAfterClose] = hooks.useState<boolean>('focusTriggerAfterClose');
        //const [forceRender, setForceRender] = hooks.useState<boolean>('forceRender');
        // const [getContainer, setGetContainer] = hooks.useState<string>('getContainer');
        const [keyboard, setKeyboard] = hooks.useState<boolean>('keyboard');
        const [mask, setMask] = hooks.useState<boolean>('mask');
        const [maskClosable, setMaskClosable] = hooks.useState<boolean>('maskClosable');
        //const [modalRender, setModalRender] = hooks.useState<string>('modalRender');
        const [okButtonProps, setOkButtonProps] = hooks.useState<any>('okButtonProps');
        const [cancelButtonProps, setCancelButtonProps] = hooks.useState<any>('cancelButtonProps');
        const [okType, setOkType] = hooks.useState<any>('okType');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [width, setWidth] = hooks.useState<number>('width');
        const [wrapClassName, setWrapClassName] = hooks.useState<string>('wrapClassName');
        const [zIndex, setZIndex] = hooks.useState<number>('zIndex');

        const [okText, setOkText] = hooks.useState<string>('okText');
        const [cancelText, setCancelText] = hooks.useState<string>('cancelText');

        // const [afterOpenChange, setAfterOpenChange] = hooks.useState<any>('afterOpenChange');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        // footer, 替换默认的footer实现。设置null是有含义的，为不要footer； 不设置或者设置为undefined时为采用默认的footer
        const [hasFooter, setHasFooter] = hooks.useState<boolean>('hasFooter', false);
        const footer = hasFooter == true ? hooks.useContent('footerWrapper') : undefined;
        //console.log('footer', footer);

        // title
        const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
        const titleWrapper = hooks.useContent2('titleWrapper', hasTitle);
        // closeIcon
        const [hasCloseIcon, setHasCloseIcon] = hooks.useState<boolean>('hasCloseIcon');
        const closeIcon = hasCloseIcon == true ? hooks.useContent('closeIconWrapper') : null;

        // event
        const fireCancelEvent = hooks.useCustomEvent<any>('modalCancel');
        const onCancel = (e: any) => {
            fireCancelEvent({});
        };
        //
        const fireOkEvent = hooks.useCustomEvent<any>('modalOk');
        const onOk = (e: any) => {
            fireOkEvent({});
        };
        //
        const fireAfterCloseEvent = hooks.useCustomEvent<any>('modalAfterClose');
        const afterClose = () => {
            fireAfterCloseEvent({});
        };
        //
        const fireAfterOpenChangeEvent = hooks.useCustomEvent<any>('modalAfterOpenChange');
        const afterOpenChange = (open: boolean) => {
            fireAfterOpenChangeEvent({ open });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Modal
        className={reactClassName}
        style={reactStyle}
        centered={centered}
        closable={closable}
        confirmLoading={confirmLoading}
        // destroyOnClose={destroyOnClose}
        focusTriggerAfterClose={focusTriggerAfterClose}
        forceRender={true}
        getContainer={false}
        keyboard={keyboard}
        mask={mask}
        maskClosable={maskClosable}
        //  modalRender={modalRender}
        okButtonProps={okButtonProps}
        cancelButtonProps={cancelButtonProps}
        okType={okType}
        loading={loading}
        open={open}
        width={width}
        wrapClassName={wrapClassName}
        zIndex={zIndex}
        okText={okText}
        cancelText={cancelText}
        // reactNode
        closeIcon={closeIcon}
        footer={footer}
        title={titleWrapper}
        // event
        onCancel={onCancel}
        onOk={onOk}
        afterClose={afterClose}
        afterOpenChange={afterOpenChange}>
        {contentWrapper}
        </Modal>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-modal', AntdModalElement);
