import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import zh_CN from 'antd/es/locale/zh_CN';
import { ConfigProvider, Pagination } from 'antd';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdPaginationElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [align, setAlign] = hooks.useState<any>('align');
        const [current, setCurrent] = hooks.useState<number>('current');
        const [defaultCurrent, setDefaultCurrent] = hooks.useState<number>('defaultCurrent');
        const [defaultPageSize, setDefaultPageSize] = hooks.useState<number>('defaultPageSize');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [hideOnSinglePage, setHideOnSinglePage] = hooks.useState<boolean>('hideOnSinglePage');
        //  const [itemRender, setItemRender] = hooks.useState<string>('itemRender');
        const [pageSize, setPageSize] = hooks.useState<number>('pageSize');
        const [pageSizeOptions, setPageSizeOptions] = hooks.useState<any>('pageSizeOptions');
        const [responsive, setResponsive] = hooks.useState<boolean>('responsive');
        const [showLessItems, setShowLessItems] = hooks.useState<boolean>('showLessItems');
        const [showQuickJumper, setShowQuickJumper] = hooks.useState<boolean>('showQuickJumper');
        const [showSizeChanger, setShowSizeChanger] = hooks.useState<boolean>('showSizeChanger');
        const [showTitle, setShowTitle] = hooks.useState<boolean>('showTitle');
        const [showTotal, setShowTotal] = hooks.useState<string>('showTotal');
        const [simple, setSimple] = hooks.useState<boolean>('simple');
        const [size, setSize] = hooks.useState<any>('size');
        const [total, setTotal] = hooks.useState<number>('total');

        // total函数
        const showTotalFunction = eval(showTotal);

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('paginationChange');
        const onChange = (page: number, pageSize: number) => {
            fireChangeEvent({ page: page, pageSize: pageSize });
            // setValue(value);
        };
        // const fireShowSizeChangeEvent = hooks.useCustomEvent<any>('showSizeChange');

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Pagination
        className={reactClassName}
        style={reactStyle}
        align={align}
        current={current}
        defaultCurrent={defaultCurrent}
        defaultPageSize={defaultPageSize}
        disabled={disabled}
        hideOnSinglePage={hideOnSinglePage}
        //   itemRender={itemRender}
        pageSize={pageSize}
        pageSizeOptions={pageSizeOptions}
        responsive={responsive}
        showLessItems={showLessItems}
        showQuickJumper={showQuickJumper}
        showSizeChanger={showSizeChanger}
        showTitle={showTitle}
        showTotal={showTotalFunction}
        simple={simple}
        size={size}
        total={total}
        // reactNode
        // event
        onChange={onChange}
        // onShowSizeChange={(e) => fireShowSizeChangeEvent()}
        ></Pagination>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pagination', AntdPaginationElement);
