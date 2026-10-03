import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Breadcrumb, ConfigProvider } from 'antd';
import { ItemType } from 'antd/es/breadcrumb/Breadcrumb';
import { useThemeStore } from '../common/store/theme-store';

class AntBreadcrumbElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [itemRender, setItemRender] = hooks.useState<any>('itemRender');
        const [params, setParams] = hooks.useState<any>('params');
        const [items, setItems] = hooks.useState<ItemType[]>('items');
        const [separator, setSeparator] = hooks.useState<string>('separator');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Breadcrumb
        style={reactStyle}
        className={reactClassName}
        itemRender={itemRender}
        params={params}
        items={items}
        separator={separator}>
        ;
    </Breadcrumb>
    </ConfigProvider>
    );
}
}

customElements.define('antd-breadcrumb', AntBreadcrumbElement);
