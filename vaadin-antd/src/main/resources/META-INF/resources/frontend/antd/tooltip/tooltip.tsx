import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement, useRef } from 'react';
import { ConfigProvider, Tooltip } from 'antd';
import React from 'react';
import { useThemeStore } from '../common/store/theme-store';

const ComponentWithEvents = React.forwardRef<HTMLSpanElement, React.HTMLAttributes<HTMLElement>>((props, ref) => (
<span
ref={ref}
//
onMouseOver={props.onMouseEnter}
onMouseOut={props.onMouseLeave}
//
{...props}></span>
));
class AntdTooltipElement extends ReactAdapterElement {
protected override render(hooks: RenderHooks): ReactElement | null {
const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

const [align, setAlign] = hooks.useState<any>('align');
const [arrow, setArrow] = hooks.useState<boolean>('arrow');
const [autoAdjustOverflow, setAutoAdjustOverflow] = hooks.useState<boolean>('autoAdjustOverflow');
const [color, setColor] = hooks.useState<string>('color');
const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
const [destroyOnHidden, setDestroyOnHidden] = hooks.useState<boolean>('destroyOnHidden');
const [fresh, setFresh] = hooks.useState<boolean>('fresh');
//  const [getPopupContainer, setGetPopupContainer] = hooks.useState<string>('getPopupContainer');
const [mouseEnterDelay, setMouseEnterDelay] = hooks.useState<number>('mouseEnterDelay');
const [mouseLeaveDelay, setMouseLeaveDelay] = hooks.useState<number>('mouseLeaveDelay');
const [placement, setPlacement] = hooks.useState<any>('placement');
const [trigger, setTrigger] = hooks.useState<any>('trigger');
const [open, setOpen] = hooks.useState<boolean>('open');
const [zIndex, setZIndex] = hooks.useState<number>('zIndex');

// title
// const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
// const title = hasTitle == true ? hooks.useContent('titleWrapper') : null;
const titleWrapper = hooks.useContent('titleWrapper');

// event
const fireOpenChangeEvent = hooks.useCustomEvent<any>('tooltipOpenChange');
const onOpenChange = (open: boolean) => {
setOpen(open);
fireOpenChangeEvent({ open: open });
};

const contentWrapper = hooks.useContent('contentWrapper');
const thisDom = this;
const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider theme={globalTheme}>
<Tooltip
className={reactClassName}
style={reactStyle}
align={align}
arrow={arrow}
autoAdjustOverflow={autoAdjustOverflow}
color={color}
defaultOpen={defaultOpen}
destroyTooltipOnHide={false}
//  autoDestroy={false}
forceRender={true}
fresh={fresh}
//
getPopupContainer={() => thisDom}
mouseEnterDelay={mouseEnterDelay}
mouseLeaveDelay={mouseLeaveDelay}
placement={placement}
trigger={trigger}
open={open}
zIndex={zIndex}
// reactNode
title={titleWrapper}
// event
onOpenChange={onOpenChange}>
<ComponentWithEvents>{contentWrapper}</ComponentWithEvents>
</Tooltip>
</ConfigProvider>
);
}
}

customElements.define('antd-tooltip', AntdTooltipElement);
