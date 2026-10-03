import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Splitter } from 'antd';
import { omit } from 'lodash-es';
import { useThemeStore } from '../common/store/theme-store';

class AntdSplitterElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [layout, setLayout] = hooks.useState<any>('layout');
        const [lazy, setLazy] = hooks.useState<boolean>('lazy');
        const [resizable, setResizable] = hooks.useState<boolean>('resizable');

        const [panelList, sePanelList] = hooks.useState<any>('panelList');

        // event
        const fireResizeStartEvent = hooks.useCustomEvent<any>('splitterResizeStart');
        const onResizeStart = (sizes: any) => {
            fireResizeStartEvent({ sizes });
        };
        //
        const fireResizeEvent = hooks.useCustomEvent<any>('splitterResize');
        const onResize = (sizes: any) => {
            fireResizeEvent({ sizes });
        };
        //
        const fireResizeEndEvent = hooks.useCustomEvent<any>('splitterResizeEnd');
        const onResizeEnd = (sizes: any) => {
            fireResizeEndEvent({ sizes });
        };

        // 解析服务端传输过来的Panel的信息，构建js侧的Panel实例。
        // console.log('panelList', panelList);
        let realPanelList: any[] = [];
        for (let [index, panel] of panelList.entries()) {
            // 保留除children之外的字段作为props
            const panelProps = omit(panel, ['contentWrapperName']);
            //console.log('panelProps', panelProps);
            // 第1个panel设置 resizable
            if (index == 0) {
                panelProps.resizable = resizable;
            }
            // 内容包装器
            const contentWrapper = hooks.useContent(panel.contentWrapperName);
            //Splitter.Panel实例创建
            let realPanel = (
            <Splitter.Panel key={index} {...panelProps}>
{contentWrapper}
</Splitter.Panel>
);
realPanelList.push(realPanel);
}
const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider theme={globalTheme}>
<Splitter
className={reactClassName}
style={reactStyle}
layout={layout}
lazy={lazy}
// event
onResizeStart={onResizeStart}
onResize={onResize}
onResizeEnd={onResizeEnd}>
{realPanelList}
</Splitter>
</ConfigProvider>
);
}
}

customElements.define('antd-splitter', AntdSplitterElement);
