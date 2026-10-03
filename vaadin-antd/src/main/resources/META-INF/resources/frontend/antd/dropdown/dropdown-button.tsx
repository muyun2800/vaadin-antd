import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Dropdown } from 'antd';

import * as AllIcons from '@ant-design/icons';

import { useThemeStore } from '../common/store/theme-store';

// 添加css, 匹配 .ant-dropdown-trigger，当hasIcon为false时，
//const useStyles = createStyles(({ css }) => ({
//    hideIcon: css`
//    .ant-dropdown-trigger {
//      display: none !important;
//    }
//  `,
//}));

class AntdDropdownButtonElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [arrow, setArrow] = hooks.useState<boolean>('arrow');
        const [autoAdjustOverflow, setAutoAdjustOverflow] = hooks.useState<boolean>('autoAdjustOverflow');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [destroyOnHidden, setDestroyOnHidden] = hooks.useState<boolean>('destroyOnHidden');
        const [popupRender, setPopupRender] = hooks.useState<any>('popupRender');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<string>('getPopupContainer');
        const [menu, setMenu] = hooks.useState<any>('menu');
        const [overlayClassName, setOverlayClassName] = hooks.useState<string>('overlayClassName');
        const [overlayStyle, setOverlayStyle] = hooks.useState<React.CSSProperties>('overlayStyle');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [trigger, setTrigger] = hooks.useState<any>('trigger');
        const [open, setOpen] = hooks.useState<boolean>('open');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const fireOpenChangeEvent = hooks.useCustomEvent<any>('dropdownOpenChange');
        const onOpenChange = (open: boolean, info: any) => {
            //console.log('fireOpenChangeEvent:', open, info);
            //setValue(value);
            fireOpenChangeEvent({ open: open });
        };

        // dropdownButton 特有的
        const [buttonsRender, setButtonsRender] = hooks.useState<any>('buttonsRender');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [danger, setDanger] = hooks.useState<any>('danger');
        // icon相关
        const [iconPosition, setIconPosition] = hooks.useState<string>('iconPosition');
        const [iconName, setIconName] = hooks.useState<string>('iconName');
        // const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon')
        // const iconWrapper = hooks.useContent('iconWrapper');
        const [size, setSize] = hooks.useState<any>('size');
        const [type, setType] = hooks.useState<any>('type');
        const [text, setText] = hooks.useState<string>('text');
        const fireButtonClickEvent = hooks.useCustomEvent<any>('dropdownButtonClick');
        const onButtonClick = (e: any) => {
            // console.log("fireButtonClickEvent:", open, info)
            //setValue(value);
            fireButtonClickEvent({});
        };
        // @ts-ignore
        const Icon = AllIcons[iconName] as any;
        let icon = undefined;
        if (Icon) {
        // 创建icon实例
        icon = <Icon />;
    }

    const globalTheme = useThemeStore((state: any) => state.theme);

    return (
    <ConfigProvider theme={globalTheme}>
    <Dropdown.Button
    className={reactClassName}
    style={reactStyle}
    // className={!hasIcon ? styles.hideIcon : ''}
    arrow={arrow}
    // autoAdjustOverflow={autoAdjustOverflow}
    autoFocus={autoFocus}
    disabled={disabled}
    //popupRender={popupRender}
    destroyPopupOnHide={false}
    dropdownRender={popupRender}
    // getPopupContainer={getPopupContainer}
    menu={menu}
    overlayClassName={overlayClassName}
    overlayStyle={overlayStyle}
    placement={placement}
    trigger={trigger}
    open={open}
    // event
    onOpenChange={onOpenChange}
    // dropdownButton 特有的
    buttonsRender={buttonsRender}
    loading={loading}
    danger={danger}
    icon={icon}
    size={size}
    type={type}
    onClick={onButtonClick}>
    {text}
    </Dropdown.Button>
    </ConfigProvider>
    );
}
}

customElements.define('antd-dropdown-button', AntdDropdownButtonElement);
