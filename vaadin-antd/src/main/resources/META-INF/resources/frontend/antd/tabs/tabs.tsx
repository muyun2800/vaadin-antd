import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement, useEffect } from 'react';
import React from 'react';
import { ConfigProvider, Tabs } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdTabsElement extends ReactAdapterElement {


    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [activeKey, setActiveKey] = hooks.useState<string>('activeKey');
        const [animated, setAnimated] = hooks.useState<boolean>('animated');
        const [centered, setCentered] = hooks.useState<boolean>('centered');
        const [defaultActiveKey, setDefaultActiveKey] = hooks.useState<string>('defaultActiveKey');
        const [hideAdd, setHideAdd] = hooks.useState<boolean>('hideAdd');
        const [indicator, setIndicator] = hooks.useState<any>('indicator');
        const [items, setItems] = hooks.useState<any>('items');
        const [more, setMore] = hooks.useState<any>('more');
        const [popupClassName, setPopupClassName] = hooks.useState<string>('popupClassName');
        const [renderTabBar, setRenderTabBar] = hooks.useState<any>('renderTabBar');
        const [size, setSize] = hooks.useState<any>('size');
        const [tabBarGutter, setTabBarGutter] = hooks.useState<number>('tabBarGutter');
        const [tabBarStyle, setTabBarStyle] = hooks.useState<React.CSSProperties>('tabBarStyle');
        const [tabPosition, setTabPosition] = hooks.useState<any>('tabPosition');
        //  const [ destroyOnHidden, setDestroyOnHidden] = hooks.useState<boolean>('destroyOnHidden');
        const [type, setType] = hooks.useState<any>('type');

        // addIcon
        const [hasAddIcon, setHasAddIcon] = hooks.useState<boolean>('hasAddIcon');
        const addIcon = hasAddIcon == true ? hooks.useContent('addIconWrapper') : null;
        // removeIcon
        const [hasRemoveIcon, setHasRemoveIcon] = hooks.useState<boolean>('hasRemoveIcon');
        const removeIcon = hasRemoveIcon == true ? hooks.useContent('removeIconWrapper') : null;
        // tabBarExtraContent
        const [hasTabBarExtraContent, setHasTabBarExtraContent] = hooks.useState<boolean>('hasTabBarExtraContent');
        const tabBarExtraContent = hasTabBarExtraContent == true ? hooks.useContent('tabBarExtraContentWrapper') : null;

        // event
        // const fireTabClickEvent = hooks.useCustomEvent<any>('tabClick');
        //const fireTabScrollEvent = hooks.useCustomEvent<any>('tabScroll');

        const fireChangeEvent = hooks.useCustomEvent<any>('tabsChange');
        const onChange = (activeKey: any) => {
            setActiveKey(activeKey);
            fireChangeEvent({ activeKey });
        };
        //
        const fireEditEvent = hooks.useCustomEvent<any>('tabsEdit');
        const onEdit = (e: any, action: any) => {
            if (action == 'add') {
                fireEditEvent({ action: action });
            } else if (action == 'remove') {
                fireEditEvent({ targetKey: e, action: action });
            }
        };

        // items 子项处理
        if (items) {
            for (let [index, item] of items.entries()) {
                if (item.childrenWrapperId) {
                // children 定义
                item.children = <div id={item.childrenWrapperId}> </div>;
            }
        }
    }

    //
    useEffect(() => {
        //console.log('new activeKey:', activeKey);
        // @ts-ignore 调用服务端方法
        this.$server.onTabChildrenRender(activeKey);
        //
    }, [activeKey]);

    const globalTheme = useThemeStore((state: any) => state.theme);

    return (
    <ConfigProvider theme={globalTheme}>
    <Tabs
    className={reactClassName}
    style={reactStyle}
    activeKey={activeKey}
    animated={animated}
    centered={centered}
    defaultActiveKey={defaultActiveKey}
    hideAdd={hideAdd}
    indicator={indicator}
    items={items}
    more={more}
    popupClassName={popupClassName}
    renderTabBar={renderTabBar}
    size={size}
    tabBarGutter={tabBarGutter}
    tabBarStyle={tabBarStyle}
    tabPosition={tabPosition}
    //destroyOnHidden = { destroyOnHidden }
    type={type}
    // reactNode
    addIcon={addIcon}
    removeIcon={removeIcon}
    tabBarExtraContent={tabBarExtraContent}
    // event
    onChange={onChange}
    onEdit={onEdit}
    // onTabClick={(e) => fireTabClickEvent()}
    //  onTabScroll={(e) => fireTabScrollEvent()}
    ></Tabs>
    </ConfigProvider>
    );
}
}

customElements.define('antd-tabs', AntdTabsElement);
