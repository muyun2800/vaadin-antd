import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, DatePicker } from 'antd';
import dayjs from 'dayjs';
import zh_CN from 'antd/es/locale/zh_CN';
import { useLocaleStore } from '../common/store/locale-store';

import { useThemeStore } from '../common/store/theme-store';

class AntdDateRangePickerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');

        const [dateRender, setDateRender] = hooks.useState<string>('dateRender');
        const [cellRender, setCellRender] = hooks.useState<any>('cellRender');
        const [components, setComponents] = hooks.useState<any>('components');
        const [defaultOpen, setDefaultOpen] = hooks.useState<boolean>('defaultOpen');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [disabledDate, setDisabledDate] = hooks.useState<any>('disabledDate');
        const [format, setFormat] = hooks.useState<string>('format');
        const [order, setOrder] = hooks.useState<boolean>('order');
        const [preserveInvalidOnBlur, setPreserveInvalidOnBlur] = hooks.useState<boolean>('preserveInvalidOnBlur');
        const [popupClassName, setPopupClassName] = hooks.useState<string>('popupClassName');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [inputReadOnly, setInputReadOnly] = hooks.useState<boolean>('inputReadOnly');
        const [locale, setLocale] = hooks.useState<any>('locale');
        const [minDate, setMinDate] = hooks.useState<any>('minDate');
        const [maxDate, setMaxDate] = hooks.useState<any>('maxDate');
        const [mode, setMode] = hooks.useState<any>('mode');
        const [needConfirm, setNeedConfirm] = hooks.useState<boolean>('needConfirm');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [panelRender, setPanelRender] = hooks.useState<any>('panelRender');
        const [picker, setPicker] = hooks.useState<any>('picker');
        const [placeholder, setPlaceholder] = hooks.useState<[string, string]>('placeholder');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [popupStyle, setPopupStyle] = hooks.useState<React.CSSProperties>('popupStyle');
        const [presets, setPresets] = hooks.useState<any>('presets');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');

        const [variant, setVariant] = hooks.useState<any>('variant');
        const [defaultPickerValue, setDefaultPickerValue] = hooks.useState<any>('defaultPickerValue');

        const [disabledTime, setDisabledTime] = hooks.useState<any>('disabledTime');
        //const [ format, setFormat] = hooks.useState<string>('format');
        const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
        const [pickerValue, setPickerValue] = hooks.useState<any>('pickerValue');
        const [renderExtraFooter, setRenderExtraFooter] = hooks.useState<any>('renderExtraFooter');
        const [showNow, setShowNow] = hooks.useState<boolean>('showNow');
        const [showTime, setShowTime] = hooks.useState<boolean>('showTime');
        // const [ showTime.defaultValue, setShowTime.defaultValue] = hooks.useState<string>('showTime.defaultValue');
        const [showWeek, setShowWeek] = hooks.useState<boolean>('showWeek');

        // value
        const [value, setValue] = hooks.useState<string>('value');
        let valueRange: any = undefined;
        if (value) {
            valueRange = [dayjs(value[0]), dayjs(value[1])];
        }
        // defaultValue
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        let defaultValueRange: any = undefined;
        if (defaultValueRange) {
            defaultValueRange = [dayjs(defaultValue[0]), dayjs(defaultValue[1])];
        }

        // nextIcon
        const [hasNextIcon, setHasNextIcon] = hooks.useState<boolean>('hasNextIcon');
        const nextIcon = hasNextIcon == true ? hooks.useContent('nextIconWrapper') : null;
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefixWrapper = hooks.useContent('prefixWrapper');
        const prefix = hasPrefix == true ? prefixWrapper : null;
        // prevIcon
        const [hasPrevIcon, setHasPrevIcon] = hooks.useState<boolean>('hasPrevIcon');
        const prevIconWrapper = hooks.useContent('prevIconWrapper');
        const prevIcon = hasPrevIcon == true ? prevIconWrapper : null;
        // suffixIcon
        const [hasSuffixIcon, setHasSuffixIcon] = hooks.useState<boolean>('hasSuffixIcon');
        const suffixIconWrapper = hooks.useContent('suffixIconWrapper');
        const suffixIcon = hasSuffixIcon == true ? suffixIconWrapper : null;
        // superNextIcon
        const [hasSuperNextIcon, setHasSuperNextIcon] = hooks.useState<boolean>('hasSuperNextIcon');
        const superNextIconWrapper = hooks.useContent('superNextIconWrapper');
        const superNextIcon = hasSuperNextIcon == true ? superNextIconWrapper : null;
        // superPrevIcon
        const [hasSuperPrevIcon, setHasSuperPrevIcon] = hooks.useState<boolean>('hasSuperPrevIcon');
        const superPrevIconWrapper = hooks.useContent('superPrevIconWrapper');
        const superPrevIcon = hasSuperPrevIcon == true ? superPrevIconWrapper : null;

        // event
        // const fireOpenChangeEvent = hooks.useCustomEvent<any>('openChange');
        // const firePanelChangeEvent = hooks.useCustomEvent<any>('panelChange');

        // const fireOkEvent = hooks.useCustomEvent<any>('ok');
        const fireChangeEvent = hooks.useCustomEvent<any>('dateRangePickerChange');
        const onChange = (dates: any, dateStrings: any) => {
            //console.log('onChange:', dates, dateStrings);
            setValue(dates);
            fireChangeEvent({ dates, dateStrings });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <DatePicker.RangePicker
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoFocus={autoFocus}
        // dateRender = { dateRender }
        cellRender={cellRender}
        components={components}
        defaultOpen={defaultOpen}
        disabled={disabled}
        disabledDate={disabledDate}
        format={format}
        order={order}
        preserveInvalidOnBlur={preserveInvalidOnBlur}
        popupClassName={popupClassName}
        getPopupContainer={getPopupContainer}
        inputReadOnly={inputReadOnly}
        locale={locale}
        minDate={minDate}
        maxDate={maxDate}
        mode={mode}
        needConfirm={needConfirm}
        open={open}
        panelRender={panelRender}
        picker={picker}
        placeholder={placeholder}
        placement={placement}
        popupStyle={popupStyle}
        presets={presets}
        size={size}
        status={status}
        variant={variant}
        defaultPickerValue={defaultPickerValue}
        defaultValue={defaultValueRange}
        disabledTime={disabledTime}
        multiple={multiple}
        pickerValue={pickerValue}
        renderExtraFooter={renderExtraFooter}
        showNow={showNow}
        showTime={showTime}
        showWeek={showWeek}
        value={valueRange}
        // reactNode
        nextIcon={nextIcon}
        prefix={prefix}
        prevIcon={prevIcon}
        suffixIcon={suffixIcon}
        superNextIcon={superNextIcon}
        superPrevIcon={superPrevIcon}
        // event
        // onOpenChange={(e) => fireOpenChangeEvent()}
        // onPanelChange={(e) => firePanelChangeEvent()}
        // onOk={(e) => fireOkEvent()}
        onChange={onChange}></DatePicker.RangePicker>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-date-range-picker', AntdDateRangePickerElement);
