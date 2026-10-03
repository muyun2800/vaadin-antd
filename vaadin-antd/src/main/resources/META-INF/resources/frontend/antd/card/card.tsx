import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Card, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCardElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [actions, setActions] = hooks.useState<any>('actions');
        const [activeTabKey, setActiveTabKey] = hooks.useState<string>('activeTabKey');
        const [variant, setVariant] = hooks.useState<any>('variant');
        // const [ cover, setCover] = hooks.useState<string>('cover');
        const [defaultActiveTabKey, setDefaultActiveTabKey] = hooks.useState<string>('defaultActiveTabKey');
        //  const [ extra, setExtra] = hooks.useState<string>('extra');
        const [hoverable, setHoverable] = hooks.useState<boolean>('hoverable');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [size, setSize] = hooks.useState<any>('size');
        const [tabBarExtraContent, setTabBarExtraContent] = hooks.useState<string>('tabBarExtraContent');
        const [tabList, setTabList] = hooks.useState<any>('tabList');
        const [tabProps, setTabProps] = hooks.useState<any>('tabProps');
        // const [title, setTitle] = hooks.useState<string>('title');
        const [type, setType] = hooks.useState<any>('type');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        const coverWrapper = hooks.useContent('coverWrapper');
        //   const extraWrapper = hooks.useContent('extraWrapper');

        // title
        const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
        const title = hasTitle ? hooks.useContent('titleWrapper') : undefined;

        // extra
        const [hasExtra, setHasExtra] = hooks.useState<boolean>('hasExtra');
        const extra = hasExtra ? hooks.useContent('extraWrapper') : undefined;

        // 事件
        const fireTabChangeEvent = hooks.useCustomEvent<any>('cardTabChange');
        const onTabChange = (key: string) => {
            fireTabChangeEvent({ key });
            setActiveTabKey(key);
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Card
        className={reactClassName}
        style={reactStyle}
        actions={actions}
        activeTabKey={activeTabKey}
        variant={variant}
        cover={coverWrapper}
        defaultActiveTabKey={defaultActiveTabKey}
        hoverable={hoverable}
        loading={loading}
        size={size}
        tabList={tabList}
        tabProps={tabProps}
        title={title}
        extra={extra}
        type={type}
        tabBarExtraContent={tabBarExtraContent}
        onTabChange={onTabChange}>
        {contentWrapper}
        </Card>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-card', AntdCardElement);
