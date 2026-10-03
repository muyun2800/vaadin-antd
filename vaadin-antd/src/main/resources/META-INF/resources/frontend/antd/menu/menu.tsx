import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Menu } from 'antd';
import * as AllIcons from '@ant-design/icons';
import { isNil } from 'lodash-es';
import { useThemeStore } from '../common/store/theme-store';

class AntdMenuElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [defaultOpenKeys, setDefaultOpenKeys] = hooks.useState<any>('defaultOpenKeys');
        const [defaultSelectedKeys, setDefaultSelectedKeys] = hooks.useState<any>('defaultSelectedKeys');
        const [forceSubMenuRender, setForceSubMenuRender] = hooks.useState<boolean>('forceSubMenuRender');
        const [inlineCollapsed, setInlineCollapsed] = hooks.useState<boolean>('inlineCollapsed');
        const [inlineIndent, setInlineIndent] = hooks.useState<number>('inlineIndent');
        const [items, setItems] = hooks.useState<any>('items');
        const [mode, setMode] = hooks.useState<any>('mode');
        const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
        const [openKeys, setOpenKeys] = hooks.useState<any>('openKeys');
        const [selectable, setSelectable] = hooks.useState<boolean>('selectable');
        const [selectedKeys, setSelectedKeys] = hooks.useState<any>('selectedKeys');

        const [subMenuCloseDelay, setSubMenuCloseDelay] = hooks.useState<number>('subMenuCloseDelay');
        const [subMenuOpenDelay, setSubMenuOpenDelay] = hooks.useState<number>('subMenuOpenDelay');
        const [theme, setTheme] = hooks.useState<any>('theme');
        const [triggerSubMenuAction, setTriggerSubMenuAction] = hooks.useState<any>('triggerSubMenuAction');

        // expandIcon
        const [hasExpandIcon, setHasExpandIcon] = hooks.useState<boolean>('hasExpandIcon');
        const expandIcon = hasExpandIcon == true ? hooks.useContent('expandIconWrapper') : null;
        // overflowedIndicator
        const [hasOverflowedIndicator, setHasOverflowedIndicator] = hooks.useState<boolean>('hasOverflowedIndicator');
        const overflowedIndicator = hasOverflowedIndicator == true ? hooks.useContent('overflowedIndicatorWrapper') : null;

        // event
        const fireDeselectEvent = hooks.useCustomEvent<any>('deselect');
        const fireOpenChangeEvent = hooks.useCustomEvent<any>('openChange');
        const fireSelectEvent = hooks.useCustomEvent<any>('select');

        const fireClickEvent = hooks.useCustomEvent<any>('menuClick');
        const onClick = (menuInfo: any) => {
            //console.log('menuClick:', menuInfo);
            // setValue(value);
            fireClickEvent({ key: menuInfo.key, keyPath: menuInfo.keyPath });
        };

        // console.log('items', items);
        // 处理item中的图标
        for (let [index, menuItem] of items.entries()) {
            // 处理render函数
            processMenu(menuItem);
        }
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Menu
        className={reactClassName}
        style={reactStyle}
        defaultOpenKeys={defaultOpenKeys}
        defaultSelectedKeys={defaultSelectedKeys}
        forceSubMenuRender={forceSubMenuRender}
        inlineCollapsed={inlineCollapsed}
        inlineIndent={inlineIndent}
        items={items}
        mode={mode}
        multiple={multiple}
        openKeys={openKeys}
        selectable={selectable}
        selectedKeys={selectedKeys}
        subMenuCloseDelay={subMenuCloseDelay}
        subMenuOpenDelay={subMenuOpenDelay}
        theme={theme}
        triggerSubMenuAction={triggerSubMenuAction}
        // reactNode
        expandIcon={expandIcon}
        overflowedIndicator={overflowedIndicator}
        // event
        onClick={onClick}
        onDeselect={(e) => fireDeselectEvent({})}
        onOpenChange={(e) => fireOpenChangeEvent({})}
        onSelect={(e) => fireSelectEvent({})}></Menu>
        </ConfigProvider>
        );
    }
}

/**
 *
 * @param menuItem
 */
function processMenu(menuItem: any) {
    // @ts-ignore
    const Icon = AllIcons[menuItem.icon] as any;
    if (isNil(Icon) == false) {
    menuItem.icon = <Icon />;
}
if (menuItem.children && menuItem.children.length) {
menuItem.children.forEach((child: any) => processMenu(child));
}
}

customElements.define('antd-menu', AntdMenuElement);
