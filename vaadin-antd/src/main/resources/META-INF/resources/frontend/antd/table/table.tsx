import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Table } from 'antd';
import parseToFunction from '../common/babel-util';
import { TablePaginationConfig, TableRowSelection } from 'antd/es/table/interface';
import zh_CN from 'antd/es/locale/zh_CN';
import { isNil } from 'lodash-es';
import { useLocaleStore } from '../common/store/locale-store';

import { useThemeStore } from '../common/store/theme-store';

class AntdTableElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        // const __keepComponents = [Space, Tag];
        // console.log(__keepComponents);

        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [columns, setColumns] = hooks.useState<any>('columns');
        const [components, setComponents] = hooks.useState<any>('components');
        const [dataSource, setDataSource] = hooks.useState<any>('dataSource');
        const [expandable, setExpandable] = hooks.useState<any>('expandable');
        const [footer, setFooter] = hooks.useState<any>('footer');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [locale, setLocale] = hooks.useState<any>('locale');
        const [pagination, setPagination] = hooks.useState<TablePaginationConfig | false>('pagination');
        const [rowClassName, setRowClassName] = hooks.useState<string>('rowClassName');
        const [rowKey, setRowKey] = hooks.useState<string>('rowKey');
        const [rowSelection, setRowSelection] = hooks.useState<TableRowSelection>('rowSelection');
        const [rowHoverable, setRowHoverable] = hooks.useState<boolean>('rowHoverable');
        const [scroll, setScroll] = hooks.useState<any>('scroll');
        const [showHeader, setShowHeader] = hooks.useState<boolean>('showHeader');
        const [showSorterTooltip, setShowSorterTooltip] = hooks.useState<boolean>('showSorterTooltip');
        const [size, setSize] = hooks.useState<any>('size');
        const [sortDirections, setSortDirections] = hooks.useState<any>('sortDirections');
        const [sticky, setSticky] = hooks.useState<boolean>('sticky');
        const [summary, setSummary] = hooks.useState<any>('summary');
        const [tableLayout, setTableLayout] = hooks.useState<any>('tableLayout');
        const [title, setTitle] = hooks.useState<any>('title');
        const [virtual, setVirtual] = hooks.useState<boolean>('virtual');

        // function
        // render

        for (let [index, column] of columns.entries()) {
            // 处理render函数
            let renderStr = column['render'];
            if (isNil(renderStr) == false) {
                //console.log("renderStr:", renderStr);
                //const code1 = transform(renderStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = parseToFunction(renderStr);
                // console.log("renderStr parse to func, ok");
                column['render'] = renderFunc;
            }
            // 处理 sorter函数
            let sorterStr = column['sorter'];
            if (isNil(sorterStr) == false) {
                //console.log("sorterStr:", sorterStr);
                // const code1 = transform(sorterStr, { presets: ['react'] }).code as string;
                //console.log('sorter:', code1);
                const sorterFunc = parseToFunction(sorterStr);
                //console.log('sorterFunc parse to func, ok');
                column['sorter'] = sorterFunc;
            }
        }
        //console.log("columns1:", columns);

        // event
        const fireHeaderRowEvent = hooks.useCustomEvent<any>('headerRow');
        const fireRowEvent = hooks.useCustomEvent<any>('row');
        const fireScrollEvent = hooks.useCustomEvent<any>('scroll');

        //
        const fireChangeEvent = hooks.useCustomEvent<any>('tableChange');
        const onChange = (pagination: any, filters: any, sorter: any, extra: any) => {
            //console.log('tableChange pagination:', pagination);
           // console.log('tableChange filters:', filters);
            //console.log('tableChange sorter:', sorter);
            //console.log('tableChange extra:', extra);
            //setValue(value);
            //fireChangeEvent({ 'pagination': pagination, 'filters': filters, 'sorter': sorter, 'extra': extra });
            fireChangeEvent({ pagination: pagination });
            setPagination(pagination);
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Table
        className={reactClassName}
        style={reactStyle}
        bordered={bordered}
        columns={columns}
        components={components}
        dataSource={dataSource}
        expandable={expandable}
        footer={footer}
        getPopupContainer={getPopupContainer}
        loading={loading}
        locale={locale}
        pagination={pagination}
        rowClassName={rowClassName}
        rowKey={rowKey}
        rowSelection={rowSelection}
        rowHoverable={rowHoverable}
        scroll={scroll}
        showHeader={showHeader}
        showSorterTooltip={showSorterTooltip}
        size={size}
        sortDirections={sortDirections}
        sticky={sticky}
        summary={summary}
        tableLayout={tableLayout}
        title={title}
        virtual={virtual}
        // reactNode
        // event
        onChange={onChange}
        // todo 这是两个回调
        // onHeaderRow={(e: any) => fireHeaderRowEvent({})}
        // onRow={(e: any) => fireRowEvent({})}
        onScroll={() => fireScrollEvent({})}></Table>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-table', AntdTableElement);
