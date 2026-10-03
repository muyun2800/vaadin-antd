import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Anchor, ConfigProvider } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdAnchorElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [affix, setAffix] = hooks.useState<boolean>('affix');
        const [bounds, setBounds] = hooks.useState<number>('bounds');
        const [getContainer, setGetContainer] = hooks.useState<any>('getContainer');
        const [getCurrentAnchor, setGetCurrentAnchor] = hooks.useState<any>('getCurrentAnchor');
        const [offsetTop, setOffsetTop] = hooks.useState<number>('offsetTop');
        const [showInkInFixed, setShowInkInFixed] = hooks.useState<boolean>('showInkInFixed');
        const [targetOffset, setTargetOffset] = hooks.useState<number>('targetOffset');
        const [items, setItems] = hooks.useState<any>('items');
        const [direction, setDirection] = hooks.useState<any>('direction');
        const [replace, setReplace] = hooks.useState<boolean>('replace');
        // 内容包装器
        //const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('anchorChange');
        const onChange = (currentActiveLink: any) => {
            fireChangeEvent({ currentActiveLink });
        };
        const fireClickEvent = hooks.useCustomEvent<any>('anchorClick');
        const onClick = (ean: any, link: any) => {
            // setValue(value);
            // todo 处理title类型
            fireClickEvent({ title: link.title, href: link.href });
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Anchor
        className={reactClassName}
        style={reactStyle}
        affix={affix}
        bounds={bounds}
        getContainer={getContainer}
        getCurrentAnchor={getCurrentAnchor}
        offsetTop={offsetTop}
        showInkInFixed={showInkInFixed}
        targetOffset={targetOffset}
        items={items}
        direction={direction}
        replace={replace}
        // reactNode
        // event
        onChange={onChange}
        onClick={onClick}></Anchor>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-anchor', AntdAnchorElement);
