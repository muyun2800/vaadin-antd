import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Tour } from 'antd';
import parseToFunction from '../common/babel-util';
import parse from 'html-react-parser';
import { isNil } from 'lodash-es';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdTourElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        //const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        // const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [arrow, setArrow] = hooks.useState<boolean>('arrow');
        const [closeIcon, setCloseIcon] = hooks.useState<string>('closeIcon');
        const [disabledInteraction, setDisabledInteraction] = hooks.useState<boolean>('disabledInteraction');
        const [gap, setGap] = hooks.useState<any>('gap');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [mask, setMask] = hooks.useState<React.CSSProperties>('mask');
        const [type, setType] = hooks.useState<any>('type');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [current, setCurrent] = hooks.useState<number>('current');
        const [scrollIntoViewOptions, setScrollIntoViewOptions] = hooks.useState<boolean>('scrollIntoViewOptions');
        const [indicatorsRender, setIndicatorsRender] = hooks.useState<any>('indicatorsRender');

        const [zIndex, setZIndex] = hooks.useState<number>('zIndex');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [steps, setSteps] = hooks.useState<any>('steps');

        // 注意：每次渲染时 这个都会被调用
        for (let [index, step] of steps.entries()) {
            // 处理 target 函数
            let targetId = step['target'];
            if (isNil(targetId) == false) {
                step['target'] = () => document.getElementById(targetId);
            }
            // 处理 cover
            let coverStr = step['cover'];
            //console.log("coverStr:", coverStr);
            if (isNil(coverStr) == false) {
                if (typeof coverStr == 'string') {
                    // coverStr 为html文本，将它转化为react组件
                    const coverComponent = parse(coverStr);
                    //console.log("coverComponent:", coverComponent);
                    step['cover'] = coverComponent;
                }
            }
        }
        // 处理 indicatorsRender 函数
        let indicatorsRender2;
        if (isNil(indicatorsRender) == false) {
            //console.log("renderStr:", renderStr);
            // const code1 = transform(indicatorsRender, { presets: ['react'] }).code as string;
            // console.log("code1:", code1);
            const renderFunc = parseToFunction(indicatorsRender);
            // console.log("renderStr parse to func, ok");
            indicatorsRender2 = renderFunc;
        }

        // event
        const fireFinishEvent = hooks.useCustomEvent<any>('tourFinish');
        const onFinish = () => {
            fireFinishEvent({});
            setOpen(false);
        };
        //
        const fireCloseEvent = hooks.useCustomEvent<any>('tourClose');
        const onClose = (current: number) => {
            fireCloseEvent({ current: current });
            setOpen(false);
        };
        //
        const fireChangeEvent = hooks.useCustomEvent<any>('tourChange');
        const onChange = (current: number) => {
            fireChangeEvent({ current: current });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Tour
        //className={reactClassName}
        //  style={reactStyle}
        arrow={arrow}
        closeIcon={closeIcon}
        disabledInteraction={disabledInteraction}
        gap={gap}
        placement={placement}
        mask={mask}
        type={type}
        open={open}
        current={current}
        scrollIntoViewOptions={scrollIntoViewOptions}
        indicatorsRender={indicatorsRender2}
        zIndex={zIndex}
        getPopupContainer={getPopupContainer}
        steps={steps}
        // reactNode
        // event
        onFinish={onFinish}
        onClose={onClose}
        onChange={onChange}></Tour>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-tour', AntdTourElement);
