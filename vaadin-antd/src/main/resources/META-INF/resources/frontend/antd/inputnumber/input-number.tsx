import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, InputNumber } from 'antd';
import { pickKeyboardEventArgs } from '../common/event-util';
import parseToFunction from '../common/babel-util';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdInputNumberElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [changeOnBlur, setChangeOnBlur] = hooks.useState<boolean>('changeOnBlur');
        const [changeOnWheel, setChangeOnWheel] = hooks.useState<boolean>('changeOnWheel');
        const [controls, setControls] = hooks.useState<boolean>('controls');
        const [decimalSeparator, setDecimalSeparator] = hooks.useState<string>('decimalSeparator');
        const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
        const [defaultValue, setDefaultValue] = hooks.useState<number>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');

        const [keyboard, setKeyboard] = hooks.useState<boolean>('keyboard');
        const [max, setMax] = hooks.useState<number>('max');
        const [min, setMin] = hooks.useState<number>('min');
        const [precision, setPrecision] = hooks.useState<number>('precision');
        const [readOnly, setReadOnly] = hooks.useState<boolean>('readOnly');
        const [status, setStatus] = hooks.useState<any>('status');
        const [size, setSize] = hooks.useState<any>('size');
        const [step, setStep] = hooks.useState<number>('step');
        const [stringMode, setStringMode] = hooks.useState<boolean>('stringMode');
        const [value, setValue] = hooks.useState<number>('value');
        const [variant, setVariant] = hooks.useState<any>('variant');

        // 内容包装器
        // addonBefore
        const [hasAddonBefore, setHasAddonBefore] = hooks.useState<boolean>('hasAddonBefore');
        const addonBeforeWrapper = hooks.useContent2('addonBeforeWrapper', hasAddonBefore);
        // addonAfter
        const [hasAddonAfter, setHasAddonAfter] = hooks.useState<boolean>('hasAddonAfter');
        const addonAfterWrapper = hooks.useContent2('addonAfterWrapper', hasAddonAfter);
        // prefix
        const [hasPrefix, setHasPrefix] = hooks.useState<boolean>('hasPrefix');
        const prefixWrapper = hooks.useContent2('prefixWrapper', hasPrefix);
        // suffix
        // const [hasSuffix, setHasSuffix] = hooks.useState<boolean>('hasSuffix');
        const suffixWrapper = hooks.useContent('suffixWrapper');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('inputNumberChange');
        const onChange = (value: any) => {
            fireChangeEvent({ value });
            setValue(value);
        };
        //
        const fireStepEvent = hooks.useCustomEvent<any>('inputNumberStep');
        const onStep = (value: any, info: any) => {
            fireStepEvent({ value: value, offset: info.offset, type: info.type });
        };
        //
        const firePressEnterEvent = hooks.useCustomEvent<any>('inputNumberPressEnter');
        const onPressEnter = (e: any) => {
            firePressEnterEvent({ keyboardEventArgs: pickKeyboardEventArgs(e) });
        };

        const [formatterScript, setFormatterScript] = hooks.useState<any>('formatterScript');
        const [parserScript, setParserScript] = hooks.useState<any>('parserScript');

        //  formatter
        let formatter = undefined;
        if (formatterScript) {
            const formatterFunc = parseToFunction(formatterScript);
            // console.log('formatterFunc parse to func, ok', formatterFunc);
            formatter = formatterFunc;
        }

        //  parser
        let parser = undefined;
        if (parserScript) {
            const parserFunc = parseToFunction(parserScript);
            // console.log('formatterFunc parse to func, ok', formatterFunc);
            parser = parserFunc;
        }

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <InputNumber
        className={reactClassName}
        style={reactStyle}
        autoFocus={autoFocus}
        changeOnBlur={changeOnBlur}
        changeOnWheel={changeOnWheel}
        controls={controls}
        decimalSeparator={decimalSeparator}
        placeholder={placeholder}
        defaultValue={defaultValue}
        disabled={disabled}
        keyboard={keyboard}
        max={max}
        min={min}
        precision={precision}
        readOnly={readOnly}
        status={status}
        size={size}
        step={step}
        stringMode={stringMode}
        value={value}
        variant={variant}
        formatter={formatter}
        parser={parser}
        // reactNode
        addonBefore={addonBeforeWrapper}
        addonAfter={addonAfterWrapper}
        prefix={prefixWrapper}
        suffix={suffixWrapper}
        // event
        onChange={onChange}
        onPressEnter={onPressEnter}
        onStep={onStep}></InputNumber>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-input-number', AntdInputNumberElement);
