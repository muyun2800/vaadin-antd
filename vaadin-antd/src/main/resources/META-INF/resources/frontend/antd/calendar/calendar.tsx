import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Calendar, CalendarMode } from 'antd';
import dayjs from 'dayjs';
// 默认语言为 en-US，所以如果需要使用其他语言，推荐在入口文件全局设置 locale
import 'dayjs/locale/zh-cn';
import zh_CN from 'antd/es/locale/zh_CN';
import { SelectInfo } from 'antd/es/calendar/generateCalendar';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdCalendarElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [cellRender, setCellRender] = hooks.useState<any>('cellRender');
        // const [ dateFullCellRender, setDateFullCellRender] = hooks.useState<str
        // ing>('dateFullCellRender');
        const [fullCellRender, setFullCellRender] = hooks.useState<any>('fullCellRender');
        const [defaultValue, setDefaultValue] = hooks.useState<any>('defaultValue');
        const [disabledDate, setDisabledDate] = hooks.useState<any>('disabledDate');
        const [fullscreen, setFullscreen] = hooks.useState<boolean>('fullscreen');
        const [showWeek, setShowWeek] = hooks.useState<boolean>('showWeek');
        const [headerRender, setHeaderRender] = hooks.useState<any>('headerRender');
        const [locale, setLocale] = hooks.useState<string>('locale');
        const [mode, setMode] = hooks.useState<any>('mode');
        const [validRange, setValidRange] = hooks.useState<any>('validRange');
        const [value, setValue] = hooks.useState<any>('value');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('calendarChange');
        const onChange = (date: any) => {
            fireChangeEvent({ date: date });
        };
        const firePanelChangeEvent = hooks.useCustomEvent<any>('calendarPanelChange');
        const onPanelChange = (date: any, mode: CalendarMode) => {
            //console.log('date:', date, 'mode:', mode);
            setValue(date);
            firePanelChangeEvent({ date: date });
        };
        const fireSelectEvent = hooks.useCustomEvent<any>('calendarSelect');
        const onSelect = (date: any, selectInfo: SelectInfo) => {
            setValue(date);
            fireSelectEvent({ date: date });
        };

        dayjs.locale('zh-cn');

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);


        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Calendar
        className={reactClassName}
        style={reactStyle}
        cellRender={cellRender}
        /** @deprecated Please use fullCellRender instead. */
        // dateFullCellRender = { dateFullCellRender }
        fullCellRender={fullCellRender}
        defaultValue={defaultValue}
        disabledDate={disabledDate}
        fullscreen={fullscreen}
        showWeek={showWeek}
        headerRender={headerRender}
        //  locale={locale}
        mode={mode}
        validRange={validRange}
        value={value}
        // reactNode
        // event
        onChange={onChange}
        onPanelChange={onPanelChange}
        onSelect={onSelect}></Calendar>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-calendar', AntdCalendarElement);
