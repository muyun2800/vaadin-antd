import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ColorPicker, ConfigProvider } from 'antd';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdColorPickerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [arrow, setArrow] = hooks.useState<boolean>('arrow');
        const [reactChildren, setReactChildren] = hooks.useState<string>('reactChildren');
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        const [defaultFormat, setDefaultFormat] = hooks.useState<any>('defaultFormat');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [disabledAlpha, setDisabledAlpha] = hooks.useState<boolean>('disabledAlpha');
        const [disabledFormat, setDisabledFormat] = hooks.useState<boolean>('disabledFormat');
        const [destroyOnHidden, setDestroyOnHidden] = hooks.useState<boolean>('destroyOnHidden');
        const [format, setFormat] = hooks.useState<any>('format');
        const [mode, setMode] = hooks.useState<any>('mode');
        const [open, setOpen] = hooks.useState<boolean>('open');
        const [presets, setPresets] = hooks.useState<any>('presets');
        const [placement, setPlacement] = hooks.useState<any>('placement');
        const [panelRender, setPanelRender] = hooks.useState<any>('panelRender');
        const [showText, setShowText] = hooks.useState<boolean>('showText');
        const [size, setSize] = hooks.useState<any>('size');
        const [trigger, setTrigger] = hooks.useState<any>('trigger');
        const [value, setValue] = hooks.useState<string>('value');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('colorPickerChange');
        const onChange = (value: any, css: string) => {
            fireChangeEvent({ rgb: value.toRgb(), css: css });
            //setValue(css);
            setValue(value.toHexString());
        };
        const fireChangeCompleteEvent = hooks.useCustomEvent<any>('colorPickerChangeComplete');
        const onChangeComplete = (value: any) => {
            fireChangeCompleteEvent({ rgb: value.toRgb() });
        };
        const fireFormatChangeEvent = hooks.useCustomEvent<any>('colorPickerFormatChange');
        const onFormatChange = (e: any) => {
            fireFormatChangeEvent({});
        };
        const fireOpenChangeEvent = hooks.useCustomEvent<any>('colorPickerOpenChange');
        const onOpenChange = (e: any) => {
            fireOpenChangeEvent({});
        };
        const fireClearEvent = hooks.useCustomEvent<any>('colorPickerClear');
        const onClear = () => {
            fireClearEvent({});
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <ColorPicker
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        arrow={arrow}
        children={reactChildren}
        defaultValue={defaultValue}
        defaultFormat={defaultFormat}
        disabled={disabled}
        disabledAlpha={disabledAlpha}
        disabledFormat={disabledFormat}
        //destroyOnHidden={destroyOnHidden}
        format={format}
        mode={mode}
        open={open}
        presets={presets}
        placement={placement}
        panelRender={panelRender}
        showText={showText}
        size={size}
        trigger={trigger}
        value={value}
        // reactNode
        // event
        onChange={onChange}
        onChangeComplete={onChangeComplete}
        onFormatChange={onFormatChange}
        onOpenChange={onOpenChange}
        onClear={onClear}></ColorPicker>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-color-picker', AntdColorPickerElement);
