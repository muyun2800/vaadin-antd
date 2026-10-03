import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Popover } from 'antd';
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

class AntdPopoverElement extends ReactAdapterElement {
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
const [getPopupContainer, setGetPopupContainer] = hooks.useState<string>('getPopupContainer');
const [mouseEnterDelay, setMouseEnterDelay] = hooks.useState<number>('mouseEnterDelay');
const [mouseLeaveDelay, setMouseLeaveDelay] = hooks.useState<number>('mouseLeaveDelay');
const [placement, setPlacement] = hooks.useState<any>('placement');
const [trigger, setTrigger] = hooks.useState<any>('trigger');
const [triggerNode, setTriggerNode] = hooks.useState<string>('triggerNode');
const [open, setOpen] = hooks.useState<boolean>('open');
const [zIndex, setZIndex] = hooks.useState<number>('zIndex');

// content
const [hasContent, setHasContent] = hooks.useState<boolean>('hasContent');
const content = hasContent == true ? hooks.useContent('contentWrapper') : null;
// console.log('content:', content);
// title
const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
const title = hasTitle == true ? hooks.useContent('titleWrapper') : null;

// event
const fireOpenChangeEvent = hooks.useCustomEvent<any>('popoverOpenChange');
const onOpenChange = (open: boolean, e: any) => {
setOpen(open);
fireOpenChangeEvent({ open });
};

const thisDom = this;
//console.log("this:", this);
// console.log(" document.getElementById('popover1'):",  document.getElementById('popover1'));

const childrenWrapper = hooks.useContent('childrenWrapper');

//console.log('triggerNode:', triggerNode);
//console.log(' document.getElementById(triggerNode):', document.getElementById(triggerNode));
const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider theme={globalTheme}>
<Popover
className={reactClassName}
style={reactStyle}
align={align}
arrow={arrow}
autoAdjustOverflow={autoAdjustOverflow}
color={color}
defaultOpen={defaultOpen}
destroyTooltipOnHide={false}
forceRender={true}
// fresh={true}
getPopupContainer={(e) => thisDom}
//getPopupContainer={(e) => document.getElementById('outlet')}
// getPopupContainer={getPopupContainer}
mouseEnterDelay={mouseEnterDelay}
mouseLeaveDelay={mouseLeaveDelay}
placement={placement}
trigger={trigger}
open={open}
zIndex={zIndex}
// reactNode
content={content}
title={title}
// 本版本无此属性
// getTriggerDOMNode={(node: any) => document.getElementById(triggerNode)}
// event
onOpenChange={onOpenChange}>
<ComponentWithEvents>{childrenWrapper}</ComponentWithEvents>
</Popover>
</ConfigProvider>
);
}
}

customElements.define('antd-popover', AntdPopoverElement);
