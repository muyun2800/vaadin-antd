import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { JSXElementConstructor, ReactElement } from 'react';
import { ConfigProvider, Skeleton } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSkeletonElement extends ReactAdapterElement {
    // @ts-ignore
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [active, setActive] = hooks.useState<boolean>('active');
        const [avatar, setAvatar] = hooks.useState<boolean>('avatar');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [paragraph, setParagraph] = hooks.useState<boolean>('paragraph');
        const [round, setRound] = hooks.useState<boolean>('round');
        const [title, setTitle] = hooks.useState<boolean>('title');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <>
        <ConfigProvider theme={globalTheme}>
        <Skeleton
        className={reactClassName}
        style={reactStyle}
        active={active}
        avatar={avatar}
        loading={loading}
        paragraph={paragraph}
        round={round}
        title={title}></Skeleton>
        <div style={{ display: loading ? 'none' : 'contents' }}>{contentWrapper}</div>
        </ConfigProvider>
        </>
        );
    }
}

// @ts-ignore
customElements.define('antd-skeleton', AntdSkeletonElement);
