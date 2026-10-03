import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Checkbox, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCheckboxElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        const [checked, setChecked] = hooks.useState<boolean>('checked');
        const [defaultChecked, setDefaultChecked] = hooks.useState<boolean>('defaultChecked');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [indeterminate, setIndeterminate] = hooks.useState<boolean>('indeterminate');
        const [text, setText] = hooks.useState<boolean>('text');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('checkboxChange');
        const onChange = (e: any) => {
            setChecked(e.target.checked);
            fireChangeEvent({ checked: e.target.checked });
        };

        // const fireBlurEvent = hooks.useCustomEvent<any>('blur');
        // const fireFocusEvent = hooks.useCustomEvent<any>('focus');
        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Checkbox
        className={reactClassName}
        style={reactStyle}
        autoFocus={autoFocus}
        checked={checked}
        defaultChecked={defaultChecked}
        disabled={disabled}
        indeterminate={indeterminate}
        // reactNode
        // event
        onChange={onChange}
        // onBlur={(e) => fireBlurEvent()}
        //  onFocus={(e) => fireFocusEvent()}
        >
        {text}
        </Checkbox>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-checkbox', AntdCheckboxElement);
