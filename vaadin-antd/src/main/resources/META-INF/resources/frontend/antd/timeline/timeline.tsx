import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Timeline } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdTimelineElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [mode, setMode] = hooks.useState<any>('mode');
        const [reverse, setReverse] = hooks.useState<boolean>('reverse');
        const [items, setItems] = hooks.useState<any>('items');

        // pending
        const [hasPending, setHasPending] = hooks.useState<boolean>('hasPending');
        const pending = hasPending == true ? hooks.useContent('pendingWrapper') : null;
        // pendingDot
        const [hasPendingDot, setHasPendingDot] = hooks.useState<boolean>('hasPendingDot');
        const pendingDot = hasPendingDot == true ? hooks.useContent('pendingDotWrapper') : null;

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Timeline
        className={reactClassName}
        style={reactStyle}
        mode={mode}
        reverse={reverse}
        items={items}
        // reactNode
        pending={pending}
        pendingDot={pendingDot}
        // event
        ></Timeline>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-timeline', AntdTimelineElement);
