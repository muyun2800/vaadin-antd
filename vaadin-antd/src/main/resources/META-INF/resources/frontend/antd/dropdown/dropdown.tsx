import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Dropdown } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

const ComponentWithEvents = React.forwardRef<HTMLDivElement, React.HTMLAttributes<HTMLElement>>((props, ref) => (
<div
ref={ref}
//
onMouseOver={props.onMouseEnter}
onMouseOut={props.onMouseLeave}
//
{...props}></div>
));

class AntdDropdownElement extends ReactAdapterElement {
protected override render(hooks: RenderHooks): ReactElement | null {
const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

const [arrow, setArrow] = hooks.useState<boolean>('arrow');
const [autoAdjustOverflow, setAutoAdjustOverflow] = hooks.useState<boolean>('autoAdjustOverflow');
const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
const [destroyOnHidden, setDestroyOnHidden] = hooks.useState<boolean>('destroyOnHidden');
const [popupRender, setPopupRender] = hooks.useState<string>('popupRender');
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
// console.log('fireOpenChangeEvent:', open, info);
setOpen(open);
fireOpenChangeEvent({ open: open });
};

//  菜单事件
const fireMenuClickEvent = hooks.useCustomEvent<any>('dropdownMenuClick');
if (menu != null && menu != undefined) {
menu['onClick'] = function (info: any) {
fireMenuClickEvent({ key: info.key });
};
}
// console.log("menu:", menu);

const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider theme={globalTheme}>
<Dropdown
className={reactClassName}
//  style={reactStyle}
arrow={arrow}
autoAdjustOverflow={autoAdjustOverflow}
autoFocus={autoFocus}
disabled={disabled}
//popupRender={popupRender}
destroyPopupOnHide={false}
forceRender={true}
// dropdownRender={popupRender}
// getPopupContainer={getPopupContainer}
menu={menu}
overlayClassName={overlayClassName}
overlayStyle={overlayStyle}
placement={placement}
trigger={trigger}
open={open}
// event
onOpenChange={onOpenChange}>
<ComponentWithEvents>{contentWrapper}</ComponentWithEvents>
</Dropdown>
</ConfigProvider>
);
}
}

customElements.define('antd-dropdown', AntdDropdownElement);
