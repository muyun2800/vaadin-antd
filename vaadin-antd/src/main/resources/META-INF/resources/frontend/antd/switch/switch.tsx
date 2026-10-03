import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Switch } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSwitchElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [autoFocus, setAutoFocus] = hooks.useState<boolean>('autoFocus');
        // const [checked, setChecked] = hooks.useState<boolean>('checked');
        const [value, setValue] = hooks.useState<boolean>('value');

        //  const [defaultChecked, setDefaultChecked] = hooks.useState<boolean>('defaultChecked');
        //  const [defaultValue, setDefaultValue] = hooks.useState<boolean>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [size, setSize] = hooks.useState<any>('size');

        // checkedChildren
        const [hasCheckedChildren, setHasCheckedChildren] = hooks.useState<boolean>('hasCheckedChildren');
        const checkedChildren = hasCheckedChildren == true ? hooks.useContent('checkedChildrenWrapper') : null;
        // unCheckedChildren
        const [hasUnCheckedChildren, setHasUnCheckedChildren] = hooks.useState<boolean>('hasUnCheckedChildren');
        const unCheckedChildrenWrapper = hooks.useContent('unCheckedChildrenWrapper');
        const unCheckedChildren = hasUnCheckedChildren == true ? unCheckedChildrenWrapper : null;

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('switchChange');
        const onChange = (checked: boolean) => {
            setValue(checked);
            fireChangeEvent({ checked });
        };
        //
        const fireClickEvent = hooks.useCustomEvent<any>('switchClick');
        const onClick = (checked: boolean) => {
            fireClickEvent({ checked });
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Switch
        className={reactClassName}
        style={reactStyle}
        autoFocus={autoFocus}
        // defaultChecked={defaultChecked}
        //  defaultValue={defaultValue}
        disabled={disabled}
        loading={loading}
        size={size}
        // checked={checked}
        value={value}
        // reactNode
        checkedChildren={checkedChildren}
        unCheckedChildren={unCheckedChildren}
        // event
        onChange={onChange}
        onClick={onClick}></Switch>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-switch', AntdSwitchElement);
