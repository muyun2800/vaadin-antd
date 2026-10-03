import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Transfer } from 'antd';
import parseToFunction from '../common/babel-util';
import { isNil } from 'lodash-es';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdTransferElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [selectionsIcon, setSelectionsIcon] = hooks.useState<string>('selectionsIcon');

        const [footer, setFooter] = hooks.useState<any>('footer');
        const [listStyle, setListStyle] = hooks.useState<any>('listStyle');
        const [locale, setLocale] = hooks.useState<any>('locale');
        const [operations, setOperations] = hooks.useState<any>('operations');
        const [operationStyle, setOperationStyle] = hooks.useState<React.CSSProperties>('operationStyle');
        const [pagination, setPagination] = hooks.useState<boolean>('pagination');
        const [oneWay, setOneWay] = hooks.useState<boolean>('oneWay');
        const [selectAllLabels, setSelectAllLabels] = hooks.useState<any>('selectAllLabels');
        const [selectedKeys, setSelectedKeys] = hooks.useState<any>('selectedKeys');
        const [showSearch, setShowSearch] = hooks.useState<boolean>('showSearch');
        const [showSelectAll, setShowSelectAll] = hooks.useState<boolean>('showSelectAll');
        const [status, setStatus] = hooks.useState<any>('status');
        const [targetKeys, setTargetKeys] = hooks.useState<number[] | string[]>('targetKeys');

        const [dataSource, setDataSource] = hooks.useState<any>('dataSource');

        // 处理render函数。将java侧传过来的字符串转换化js函数
        const [render, setRender] = hooks.useState<string>('render2');
        //console.log("render:", render)
        let renderFunc;
        if (isNil(render) == false) {
            // const jsCode = transform(render, { presets: ['react'] }).code as string;
            // console.log("jsCode:", jsCode)
            renderFunc = parseToFunction(render);
            //  console.log("renderFunc:", renderFunc)
        }
        // 处理filterOption 函数。将java侧传过来的字符串转换化js函数
        const [filterOption, setFilterOption] = hooks.useState<any>('filterOption');
        //console.log("filterOption:", filterOption)
        let filterOptionFunc;
        if (isNil(filterOption) == false) {
            // const jsCode = transform(filterOption, { presets: ['react'] }).code as string;
            // console.log("jsCode:", jsCode)
            filterOptionFunc = parseToFunction(filterOption);
            //  console.log("filterOptionFunc:", filterOptionFunc)
        }

        // titles
        const [titleList, setTitleList] = hooks.useState<string[]>('titleList');
        // const [hasTitles, setHasTitles] = hooks.useState<boolean>('hasTitles');
        // const titles = (hasTitles == true ? hooks.useContent('titlesWrapper') : null);

        // 事件
        const fireChangeEvent = hooks.useCustomEvent<any>('transferChange');
        const onChange = (targetKeys: any, direction: any, moveKeys: any) => {
            fireChangeEvent({ targetKeys: targetKeys, direction: direction, moveKeys: moveKeys });
            setTargetKeys(targetKeys);
        };
        //
        const fireScrollEvent = hooks.useCustomEvent<any>('transferScroll');
        const onScroll = (direction: any) => {
            fireScrollEvent({ direction: direction });
        };
        //
        const fireSearchEvent = hooks.useCustomEvent<any>('transferSearch');
        const onSearch = (direction: any, value: any) => {
            fireSearchEvent({ direction: direction, value: value });
        };
        //
        const fireSelectChangeEvent = hooks.useCustomEvent<any>('transferSelectChange');
        const onSelectChange = (sourceSelectedKeys: any, targetSelectedKeys: any) => {
            fireSelectChangeEvent({ sourceSelectedKeys: sourceSelectedKeys, targetSelectedKeys: targetSelectedKeys });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Transfer
        className={reactClassName}
        style={reactStyle}
        dataSource={dataSource}
        disabled={disabled}
        selectionsIcon={selectionsIcon}
        filterOption={filterOption}
        footer={footer}
        listStyle={listStyle}
        locale={locale}
        operations={operations}
        operationStyle={operationStyle}
        pagination={pagination}
        render={renderFunc}
        selectAllLabels={selectAllLabels}
        selectedKeys={selectedKeys}
        showSearch={showSearch}
        showSelectAll={showSelectAll}
        status={status}
        targetKeys={targetKeys}
        oneWay={oneWay}
        // reactNode
        titles={titleList}
        // event

        onChange={onChange}
        onScroll={onScroll}
        onSearch={onSearch}
        onSelectChange={onSelectChange}></Transfer>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-transfer', AntdTransferElement);
