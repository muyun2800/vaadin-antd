import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Rate } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdRateElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');
        const [allowHalf, setAllowHalf] = hooks.useState<boolean>('allowHalf');
        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');

        const [count, setCount] = hooks.useState<number>('count');
        const [defaultValue, setDefaultValue] = hooks.useState<number>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [keyboard, setKeyboard] = hooks.useState<boolean>('keyboard');

        const [tooltips, setTooltips] = hooks.useState<any>('tooltips');
        const [value, setValue] = hooks.useState<number>('value');

        // character
        const [hasCharacter, setHasCharacter] = hooks.useState<boolean>('hasCharacter');
        // const characterWrapper = hooks.useContent('characterWrapper');
        //  const character = hasCharacter == true ? characterWrapper : null;
        //  console.log("character:", character);

        // event
        const fireBlurEvent = hooks.useCustomEvent<any>('rateBlur');
        const fireFocusEvent = hooks.useCustomEvent<any>('rateFocus');
        //
        const fireChangeEvent = hooks.useCustomEvent<any>('rateChange');
        const onChange = (value: number) => {
            fireChangeEvent({ value: value });
            setValue(value);
        };
        //
        const fireHoverChangeEvent = hooks.useCustomEvent<any>('rateHoverChange');
        const onHoverChange = (value: number) => {
            fireHoverChangeEvent({ value: value });
        };
        const fireKeyDownEvent = hooks.useCustomEvent<any>('keyDown');
        //return <Rate />;
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Rate
        className={reactClassName}
        style={reactStyle}
        allowClear={allowClear}
        allowHalf={allowHalf}
        autoFocus={autoFocus}
        count={count}
        defaultValue={defaultValue}
        disabled={disabled}
        keyboard={keyboard}
        tooltips={tooltips}
        value={value}
        // reactNode
        // character={character}
        // event
        onBlur={() => fireBlurEvent({})}
        onFocus={() => fireFocusEvent({})}
        // 事件处理参数
        onChange={onChange}
        onHoverChange={onHoverChange}
        onKeyDown={(e) => fireKeyDownEvent({})}
        />
        </ConfigProvider>
        );

    }
}

customElements.define('antd-rate', AntdRateElement);
