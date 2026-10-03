import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Checkbox, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCheckboxGroupElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [defaultValue, setDefaultValue] = hooks.useState<any>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [name, setName] = hooks.useState<string>('name');
        const [options, setOptions] = hooks.useState<any>('options');
        const [value, setValue] = hooks.useState<any>('value');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('checkboxGroupChange');
        const onChange = (checkedList: any) => {
            setValue(checkedList);
            fireChangeEvent({ checkedList });
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Checkbox.Group
        className={reactClassName}
        style={reactStyle}
        defaultValue={defaultValue}
        disabled={disabled}
        name={name}
        options={options}
        value={value}
        // reactNode
        // event
        onChange={onChange}></Checkbox.Group>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-checkbox-group', AntdCheckboxGroupElement);
