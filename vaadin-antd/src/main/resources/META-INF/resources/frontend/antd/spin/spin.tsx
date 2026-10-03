import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Spin } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSpinElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [delay, setDelay] = hooks.useState<number>('delay');
        const [fullscreen, setFullscreen] = hooks.useState<boolean>('fullscreen');
        const [percent, setPercent] = hooks.useState<any>('percent');
        const [size, setSize] = hooks.useState<any>('size');
        const [spinning, setSpinning] = hooks.useState<boolean>('spinning');
        const [wrapperClassName, setWrapperClassName] = hooks.useState<string>('wrapperClassName');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // indicator
        const [hasIndicator, setHasIndicator] = hooks.useState<boolean>('hasIndicator');
        const indicator = hasIndicator == true ? hooks.useContent('indicatorWrapper') : null;
        // tip
        const [hasTip, setHasTip] = hooks.useState<boolean>('hasTip');
        const tip = hasTip == true ? hooks.useContent('tipWrapper') : null;

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Spin
        className={reactClassName}
        style={reactStyle}
        delay={delay}
        fullscreen={fullscreen}
        percent={percent}
        size={size}
        spinning={spinning}
        wrapperClassName={wrapperClassName}
        // reactNode
        // @ts-ignore
        indicator={indicator}
        tip={tip}
        // event
        >
        {contentWrapper}
        </Spin>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-spin', AntdSpinElement);
