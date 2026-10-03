import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, TimePicker } from 'antd';
import dayjs from 'dayjs';
import zh_CN from 'antd/es/locale/zh_CN';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdTimeRangePickerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [cellRender, setCellRender] = hooks.useState<any>('cellRender');
        const [changeOnScroll, setChangeOnScroll] = hooks.useState<boolean>('changeOnScroll');

        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [disabledTime, setDisabledTime] = hooks.useState<any>('disabledTime');
        const [format, setFormat] = hooks.useState<string>('format');
        const [getPopupContainer, setGetPopupContainer] = hooks.useState<any>('getPopupContainer');
        const [hideDisabledOptions, setHideDisabledOptions] = hooks.useState<boolean>('hideDisabledOptions');
        const [hourStep, setHourStep] = hooks.useState<any>('hourStep');
        const [inputReadOnly, setInputReadOnly] = hooks.useState<boolean>('inputReadOnly');
        const [minuteStep, setMinuteStep] = hooks.useState<any>('minuteStep');
        const [needConfirm, setNeedConfirm] = hooks.useState<boolean>('needConfirm');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [placeholder, setPlaceholder] = hooks.useState<any>('placeholder');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [popupClassName, setPopupClassName] = hooks.useState<string>('popupClassName');
        const [popupStyle, setPopupStyle] = hooks.useState<any>('popupStyle');
        const [renderExtraFooter, setRenderExtraFooter] = hooks.useState<any>('renderExtraFooter');
        const [secondStep, setSecondStep] = hooks.useState<any>('secondStep');
        const [showNow, setShowNow] = hooks.useState<boolean>('showNow');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');
        const [use12Hours, setUse12Hours] = hooks.useState<boolean>('use12Hours');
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

        const [variant, setVariant] = hooks.useState<any>('variant');

        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefix = hasPrefix == true ? hooks.useContent('prefixWrapper') : null;
        // suffixIcon
        const [hasSuffixIcon, setHasSuffixIcon] = hooks.useState<boolean>('hasSuffixIcon');
        const suffixIcon = hasSuffixIcon == true ? hooks.useContent('suffixIconWrapper') : null;

        // event
        const fireCalendarChangeEvent = hooks.useCustomEvent<any>('timePickerCalendarChange');
        const onCalendarChange = (e: any) => {
            fireCalendarChangeEvent({});
        };
        const fireChangeEvent = hooks.useCustomEvent<any>('timeRangePickerChange');
        const onChange = (dates: any, dateStrings: any) => {
            //console.log('onChange:', dates, dateStrings);
            setValue(dates);
            fireChangeEvent({ dates, dateStrings });
        };

        const fireOpenChangeEvent = hooks.useCustomEvent<any>('timeRangePickerOpenChange');
        const onOpenChange = (e: any) => {
            fireOpenChangeEvent({});
        };
        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <TimePicker.RangePicker
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        autoFocus={autoFocus}
        cellRender={cellRender}
        changeOnScroll={changeOnScroll}
        disabled={disabled}
        disabledTime={disabledTime}
        format={format}
        getPopupContainer={getPopupContainer}
        hideDisabledOptions={hideDisabledOptions}
        hourStep={hourStep}
        inputReadOnly={inputReadOnly}
        minuteStep={minuteStep}
        needConfirm={needConfirm}
        open={open}
        placeholder={placeholder}
        placement={placement}
        popupClassName={popupClassName}
        popupStyle={popupStyle}
        renderExtraFooter={renderExtraFooter}
        secondStep={secondStep}
        showNow={showNow}
        size={size}
        status={status}
        use12Hours={use12Hours}
        value={valueRange}
        defaultValue={defaultValueRange}
        variant={variant}
        // reactNode
        prefix={prefix}
        suffixIcon={suffixIcon}
        // event
        onCalendarChange={onCalendarChange}
        onChange={onChange}
        onOpenChange={onOpenChange}></TimePicker.RangePicker>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-time-range-picker', AntdTimeRangePickerElement);
