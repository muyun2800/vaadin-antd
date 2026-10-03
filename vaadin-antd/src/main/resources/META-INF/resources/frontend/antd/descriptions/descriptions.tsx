import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Descriptions } from 'antd';
import { isNil } from 'lodash-es';
import parse from 'html-react-parser';

import { useThemeStore } from '../common/store/theme-store';

class AntdDescriptionsElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [colon, setColon] = hooks.useState<boolean>('colon');
        const [column, setColumn] = hooks.useState<number>('column');
        const [items, setItems] = hooks.useState<any>('items');
        const [layout, setLayout] = hooks.useState<any>('layout');
        const [size, setSize] = hooks.useState<any>('size');

        // extra
        const [hasExtra, setHasExtra] = hooks.useState<boolean>('hasExtra');
        const extra = hasExtra == true ? hooks.useContent('extraWrapper') : null;
        // title
        const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
        const title = hasTitle == true ? hooks.useContent('titleWrapper') : null;

        for (let [index, item] of items.entries()) {
            // 处理 children
            let childrenStr = item['children'];
            //console.log("childrenStr:", childrenStr);
            if (isNil(childrenStr) == false) {
                // childrenStr 为html文本，将它转化为react组件
                const childrenComponent = parse(childrenStr);
                item['children'] = childrenComponent;
                //console.log('childrenComponent:', childrenComponent);
            }
        }
        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Descriptions
        className={reactClassName}
        style={reactStyle}
        bordered={bordered}
        colon={colon}
        column={column}
        items={items}
        layout={layout}
        size={size}
        // reactNode
        extra={extra}
        title={title}
        // event
        ></Descriptions>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-descriptions', AntdDescriptionsElement);
