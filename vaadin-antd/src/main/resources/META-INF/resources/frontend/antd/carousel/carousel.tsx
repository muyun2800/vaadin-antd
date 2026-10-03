import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Carousel, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCarouselElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [arrows, setArrows] = hooks.useState<boolean>('arrows');
        const [autoplay, setAutoplay] = hooks.useState<boolean>('autoplay');
        const [autoplaySpeed, setAutoplaySpeed] = hooks.useState<number>('autoplaySpeed');
        const [adaptiveHeight, setAdaptiveHeight] = hooks.useState<boolean>('adaptiveHeight');
        const [dotPosition, setDotPosition] = hooks.useState<any>('dotPosition');
        const [dots, setDots] = hooks.useState<boolean>('dots');
        const [draggable, setDraggable] = hooks.useState<boolean>('draggable');
        const [fade, setFade] = hooks.useState<boolean>('fade');
        const [infinite, setInfinite] = hooks.useState<boolean>('infinite');
        const [speed, setSpeed] = hooks.useState<number>('speed');
        const [easing, setEasing] = hooks.useState<string>('easing');
        const [effect, setEffect] = hooks.useState<any>('effect');
        const [afterChange, setAfterChange] = hooks.useState<any>('afterChange');
        const [beforeChange, setBeforeChange] = hooks.useState<any>('beforeChange');
        const [waitForAnimate, setWaitForAnimate] = hooks.useState<boolean>('waitForAnimate');
        // 内容包装器
        const [contentWrapperNameList, setContentWrapperNameList] = hooks.useState<any>('contentWrapperNameList');

        // 解析服务端传输过来的Panel的信息，构建js侧的Panel实例。
        //console.log('contentWrapperNameList', contentWrapperNameList);
        let contentWrapperList: any[] = [];
        for (let [index, contentWrapperName] of contentWrapperNameList.entries()) {
            // 内容包装器
            const contentWrapper = hooks.useContent(contentWrapperName);
            contentWrapperList.push(contentWrapper);
        }
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Carousel
        className={reactClassName}
        style={reactStyle}
        arrows={arrows}
        autoplay={autoplay}
        autoplaySpeed={autoplaySpeed}
        adaptiveHeight={adaptiveHeight}
        dotPosition={dotPosition}
        dots={dots}
        draggable={draggable}
        fade={fade}
        infinite={infinite}
        speed={speed}
        easing={easing}
        effect={effect}
        afterChange={afterChange}
        beforeChange={beforeChange}
        waitForAnimate={waitForAnimate}
        // reactNode
        // event
        >
        {contentWrapperList}
        </Carousel>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-carousel', AntdCarouselElement);
