import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, List } from 'antd';
import parseToFunction from '../common/babel-util';
import { isNil } from 'lodash-es';
import { useThemeStore } from '../common/store/theme-store';

class AntdListElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [dataSource, setDataSource] = hooks.useState<any>('dataSource');
        const [grid, setGrid] = hooks.useState<any>('grid');
        const [itemLayout, setItemLayout] = hooks.useState<any>('itemLayout');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [locale, setLocale] = hooks.useState<any>('locale');
        const [pagination, setPagination] = hooks.useState<any>('pagination');
        const [rowKey, setRowKey] = hooks.useState<string>('rowKey');
        const [size, setSize] = hooks.useState<any>('size');
        const [split, setSplit] = hooks.useState<boolean>('split');

        // footer
        const [hasFooter, setHasFooter] = hooks.useState<boolean>('hasFooter');
        const footer = hasFooter == true ? hooks.useContent('footerWrapper') : null;
        // header
        const [hasHeader, setHasHeader] = hooks.useState<boolean>('hasHeader');
        const header = hasHeader == true ? hooks.useContent('headerWrapper') : null;
        // loadMore
        const [hasLoadMore, setHasLoadMore] = hooks.useState<boolean>('hasLoadMore');
        const loadMore = hasLoadMore == true ? hooks.useContent('loadMoreWrapper') : null;
        // 处理render函数
        const [renderItem, setRenderItem] = hooks.useState<string>('renderItem');
        let renderFunc;
        if (isNil(renderItem) == false) {
            //console.log("renderItem:", renderItem);
            //const code1 = transform(renderItem, { presets: ['react'] }).code as string;
            // console.log("code1:", code1);
            renderFunc = parseToFunction(renderItem);
        }
        // event

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <List
        className={reactClassName}
        style={reactStyle}
        bordered={bordered}
        dataSource={dataSource}
        grid={grid}
        itemLayout={itemLayout}
        loading={loading}
        locale={locale}
        pagination={pagination}
        renderItem={renderFunc}
        rowKey={rowKey}
        size={size}
        split={split}
        // reactNode
        footer={footer}
        header={header}
        loadMore={loadMore}
        // event
        ></List>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-list', AntdListElement);
