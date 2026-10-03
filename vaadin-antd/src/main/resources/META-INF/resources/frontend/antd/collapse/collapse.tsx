import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Collapse, ConfigProvider } from 'antd';
import parse from 'html-react-parser';
import { isNil } from 'lodash-es';

import { useThemeStore } from '../common/store/theme-store';

class AntdCollapseElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [accordion, setAccordion] = hooks.useState<boolean>('accordion');
        const [activeKey, setActiveKey] = hooks.useState<string | string[]>('activeKey');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [collapsible, setCollapsible] = hooks.useState<any>('collapsible');
        const [defaultActiveKey, setDefaultActiveKey] = hooks.useState<string>('defaultActiveKey');
        const [destroyOnHidden, setDestroyOnHidden] = hooks.useState<any>('destroyOnHidden');
        const [expandIcon, setExpandIcon] = hooks.useState<any>('expandIcon');
        const [expandIconPosition, setExpandIconPosition] = hooks.useState<any>('expandIconPosition');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [size, setSize] = hooks.useState<any>('size');
        const [items, setItems] = hooks.useState<any>('items');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('collapseChange');
        const onChange = (keyList: string[]) => {
            fireChangeEvent({ keyList: keyList });
        };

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
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Collapse
        className={reactClassName}
        style={reactStyle}
        accordion={accordion}
        activeKey={activeKey}
        bordered={bordered}
        collapsible={collapsible}
        defaultActiveKey={defaultActiveKey}
        //destroyOnHidden={destroyOnHidden}
        expandIcon={expandIcon}
        expandIconPosition={expandIconPosition}
        ghost={ghost}
        size={size}
        items={items}
        // reactNode
        // event
        onChange={onChange}></Collapse>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-collapse', AntdCollapseElement);
