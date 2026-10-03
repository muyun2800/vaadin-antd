import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Radio, RadioChangeEvent } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdRadioGroupElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [buttonStyle, setButtonStyle] = hooks.useState<any>('buttonStyle');
        const [defaultValue, setDefaultValue] = hooks.useState<any>('defaultValue');
        const [value, setValue] = hooks.useState<any>('value');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [name, setName] = hooks.useState<string>('name');
        const [options, setOptions] = hooks.useState<any>('options');
        const [optionType, setOptionType] = hooks.useState<any>('optionType');
        const [size, setSize] = hooks.useState<any>('size');
        const [block, setBlock] = hooks.useState<boolean>('block');
        // event

        //
        const firePressEnterEvent = hooks.useCustomEvent<any>('radioChange');
        const onChange = (e: RadioChangeEvent) => {
            //  console.log("e.target", e.target);
            // console.log("e", e);
            setValue(e.target.value);
            firePressEnterEvent({ value: e.target.value, checked: e.target.checked });
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Radio.Group
        className={reactClassName}
        style={reactStyle}
        buttonStyle={buttonStyle}
        defaultValue={defaultValue}
        disabled={disabled}
        name={name}
        options={options}
        optionType={optionType}
        size={size}
        value={value}
        block={block}
        //
        onChange={onChange}></Radio.Group>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-radio-group', AntdRadioGroupElement);
