import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import Marquee from 'react-fast-marquee';
import parse from 'html-react-parser';

class AntdMarqueeElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [autoFill, setAutoFill] = hooks.useState<boolean>('autoFill');
        const [play, setPlay] = hooks.useState<boolean>('play');
        const [pauseOnHover, setPauseOnHover] = hooks.useState<boolean>('pauseOnHover');
        const [pauseOnClick, setPauseOnClick] = hooks.useState<boolean>('pauseOnClick');
        const [direction, setDirection] = hooks.useState<any>('direction');
        const [speed, setSpeed] = hooks.useState<number>('speed');
        const [delay, setDelay] = hooks.useState<number>('delay');
        const [loop, setLoop] = hooks.useState<number>('loop');
        const [gradient, setGradient] = hooks.useState<boolean>('gradient');
        const [gradientColor, setGradientColor] = hooks.useState<string>('gradientColor');
        const [gradientWidth, setGradientWidth] = hooks.useState<number>('gradientWidth');

        // children
        // const [hasChildren, setHasChildren] = hooks.useState<boolean>('hasChildren');
        // const children = (hasChildren == true ? hooks.useContent('childrenWrapper') : null);
        // console.log("marquee", children);

        //const contentWrapper = hooks.useContent('contentWrapper');

        const [content, setContent] = hooks.useState<string>('content');
        // content为html文本，将它转化为react组件
        const contentComponent = parse(content);

        // event
        // const fireFinishEvent = hooks.useCustomEvent<any>('finish');
        //  const fireCycleCompleteEvent = hooks.useCustomEvent<any>('cycleComplete');
        // const fireMountEvent = hooks.useCustomEvent<any>('mount');

        return (
        <Marquee
        style={reactStyle}
        className={reactClassName}
        autoFill={autoFill}
        play={play}
        pauseOnHover={pauseOnHover}
        pauseOnClick={pauseOnClick}
        direction={direction}
        speed={speed}
        delay={delay}
        loop={loop}
        gradient={gradient}
        gradientColor={gradientColor}
        gradientWidth={gradientWidth}
        // reactNode
        // children={children}
        // event
        //   onFinish={(e) => fireFinishEvent()}
        //   onCycleComplete={(e) => fireCycleCompleteEvent()}
        //   onMount={(e) => fireMountEvent()}
        >
        {contentComponent}
        </Marquee>
        );
    }
}

customElements.define('antd-marquee', AntdMarqueeElement);
