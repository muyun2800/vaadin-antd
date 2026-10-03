import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, TimePicker } from 'antd';
import dayjs from 'dayjs';
import zh_CN from 'antd/es/locale/zh_CN';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdTimePickerElement extends ReactAdapterElement {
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
        const daysValue = dayjs(value);
        // defaultValue
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        const daysDefaultValue = dayjs(defaultValue);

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
        const fireChangeEvent = hooks.useCustomEvent<any>('timePickerChange');
        const onChange = (date: any, dateString: any) => {
            //console.log('onChange:', date, dateString);
            setValue(date);
            fireChangeEvent({ date, dateString });
        };

        const fireOpenChangeEvent = hooks.useCustomEvent<any>('timePickerOpenChange');
        const onOpenChange = (e: any) => {
            fireOpenChangeEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        const globalLocale = useLocaleStore((state: any) => state.locale);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <TimePicker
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
        value={daysValue}
        defaultValue={daysDefaultValue}
        variant={variant}
        // reactNode
        prefix={prefix}
        suffixIcon={suffixIcon}
        // event
        onCalendarChange={onCalendarChange}
        onChange={onChange}
        onOpenChange={onOpenChange}></TimePicker>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-time-picker', AntdTimePickerElement);
