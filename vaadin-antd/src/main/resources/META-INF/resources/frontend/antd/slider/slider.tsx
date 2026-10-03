import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Slider } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSliderElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');

        const [defaultValue, setDefaultValue] = hooks.useState<number[]>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [keyboard, setKeyboard] = hooks.useState<boolean>('keyboard');
        const [dots, setDots] = hooks.useState<boolean>('dots');
        const [included, setIncluded] = hooks.useState<boolean>('included');
        const [marks, setMarks] = hooks.useState<any>('marks');
        const [max, setMax] = hooks.useState<number>('max');
        const [min, setMin] = hooks.useState<number>('min');
        const [range, setRange] = hooks.useState<any>('range');
        const [reverse, setReverse] = hooks.useState<boolean>('reverse');
        const [step, setStep] = hooks.useState<number>('step');

        const [tooltip, setTooltip] = hooks.useState<any>('tooltip');
        const [value, setValue] = hooks.useState<number[]>('value');
        const [vertical, setVertical] = hooks.useState<boolean>('vertical');

        // event
        const fireChangeCompleteEvent = hooks.useCustomEvent<any>('sliderChangeComplete');
        const onChangeComplete = (e: any) => {
            fireChangeCompleteEvent({});
        };
        const fireChangeEvent = hooks.useCustomEvent<any>('sliderChange');
        const onChange = (value: any) => {
            fireChangeEvent({ value });
            setValue(value);
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Slider
        className={reactClassName}
        style={reactStyle}
        autoFocus={autoFocus}
        defaultValue={defaultValue}
        disabled={disabled}
        keyboard={keyboard}
        dots={dots}
        included={included}
        marks={marks}
        max={max}
        min={min}
        range={range}
        reverse={reverse}
        step={step}
        tooltip={tooltip}
        value={value}
        vertical={vertical}
        // reactNode
        // event
        onChangeComplete={onChangeComplete}
        onChange={onChange}></Slider>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-slider', AntdSliderElement);
