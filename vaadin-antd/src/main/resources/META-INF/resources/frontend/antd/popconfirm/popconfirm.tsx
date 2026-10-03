import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Popconfirm } from 'antd';
import type { AlignType } from '@rc-component/trigger/lib/interface';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';
import React from 'react';

const ComponentWithEvents = React.forwardRef<HTMLSpanElement, React.HTMLAttributes<HTMLElement>>((props, ref) => (
<span
ref={ref}
//
onMouseOver={props.onMouseEnter}
onMouseOut={props.onMouseLeave}
//
{...props}></span>
));

class AntdPopconfirmElement extends ReactAdapterElement {
protected override render(hooks: RenderHooks): ReactElement | null {
const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

const [cancelButtonProps, setCancelButtonProps] = hooks.useState<any>('cancelButtonProps');
const [cancelText, setCancelText] = hooks.useState<string>('cancelText');
const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
const [okButtonProps, setOkButtonProps] = hooks.useState<any>('okButtonProps');
const [okText, setOkText] = hooks.useState<string>('okText');
const [okType, setOkType] = hooks.useState<any>('okType');
const [showCancel, setShowCancel] = hooks.useState<boolean>('showCancel');
const [align, setAlign] = hooks.useState<AlignType>('align');
const [arrow, setArrow] = hooks.useState<boolean>('arrow');
const [autoAdjustOverflow, setAutoAdjustOverflow] = hooks.useState<boolean>('autoAdjustOverflow');
const [color, setColor] = hooks.useState<string>('color');
const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
const [destroyTooltipOnHide, setDestroyTooltipOnHide] = hooks.useState<boolean>('destroyTooltipOnHide');
const [fresh, setFresh] = hooks.useState<boolean>('fresh');
//const [getPopupContainer, setGetPopupContainer] = hooks.useState<string>('getPopupContainer');
const [mouseEnterDelay, setMouseEnterDelay] = hooks.useState<number>('mouseEnterDelay');
const [mouseLeaveDelay, setMouseLeaveDelay] = hooks.useState<number>('mouseLeaveDelay');
const [placement, setPlacement] = hooks.useState<any>('placement');
const [trigger, setTrigger] = hooks.useState<any>('trigger');
const [open, setOpen] = hooks.useState<boolean>('open');
const [zIndex, setZIndex] = hooks.useState<number>('zIndex');

// icon
//const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
// const icon = (hasIcon == true ? hooks.useContent('iconWrapper') : null);
const [icon, setIcon] = hooks.useState<string>('icon');
// title
// const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
// const title = (hasTitle == true ? hooks.useContent('titleWrapper') : null);
const [title, setTitle] = hooks.useState<string>('title');
// description
// const [hasDescription, setHasDescription] = hooks.useState<boolean>('hasDescription');
// const description = (hasDescription == true ? hooks.useContent('descriptionWrapper') : null);
const [description, setDescription] = hooks.useState<string>('description');

// event
const fireOpenChangeEvent = hooks.useCustomEvent<any>('popconfirmOpenChange');
const onOpenChange = (open: boolean, e: any) => {
setOpen(open);
fireOpenChangeEvent({ open });
};
const fireConfirmEvent = hooks.useCustomEvent<any>('popconfirmConfirm');
const onConfirm = (e: any) => {
fireConfirmEvent({});
};
//
const fireCancelEvent = hooks.useCustomEvent<any>('popconfirmCancel');
const onCancel = (e: any) => {
fireCancelEvent({});
};
//
const firePopupClickEvent = hooks.useCustomEvent<any>('popconfirmPopupClick');
const onPopupClick = (e: any) => {
firePopupClickEvent({});
};

//console.log('align', align);
const contentWrapper = hooks.useContent('contentWrapper');

const globalLocale = useLocaleStore((state: any) => state.locale);
const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider locale={globalLocale} theme={globalTheme}>
<Popconfirm
className={reactClassName}
style={reactStyle}
cancelButtonProps={cancelButtonProps}
cancelText={cancelText}
disabled={disabled}
okButtonProps={okButtonProps}
okText={okText}
okType={okType}
showCancel={showCancel}
align={align}
arrow={arrow}
autoAdjustOverflow={autoAdjustOverflow}
color={color}
defaultOpen={defaultOpen}
destroyTooltipOnHide={false}
fresh={fresh}
// getPopupContainer={() => document.getElementById('outlet')}
mouseEnterDelay={mouseEnterDelay}
mouseLeaveDelay={mouseLeaveDelay}
placement={placement}
trigger={trigger}
open={open}
zIndex={zIndex}
// reactNode
icon={icon}
title={title}
description={description}
// event
onCancel={onCancel}
onConfirm={onConfirm}
onPopupClick={onPopupClick}
onOpenChange={onOpenChange}>
<ComponentWithEvents>{contentWrapper}</ComponentWithEvents>
</Popconfirm>
</ConfigProvider>
);
}
}

customElements.define('antd-popconfirm', AntdPopconfirmElement);
