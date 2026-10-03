import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Segmented } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdSegmentedElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [block, setBlock] = hooks.useState<boolean>('block');
        const [defaultValue, setDefaultValue] = hooks.useState<number>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [options, setOptions] = hooks.useState<string[] | number[]>('options');
        const [size, setSize] = hooks.useState<any>('size');
        const [vertical, setVertical] = hooks.useState<boolean>('vertical');
        const [value, setValue] = hooks.useState<number>('value');
        const [shape, setShape] = hooks.useState<any>('shape');
        const [name, setName] = hooks.useState<string>('name');

        // event
        const fireChangeEvent = hooks.useCustomEvent<any>('segmentedChange');
        const onChange = (value: any) => {
            fireChangeEvent({ value });
            setValue(value);
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Segmented
        className={reactClassName}
        style={reactStyle}
        block={block}
        defaultValue={defaultValue}
        disabled={disabled}
        options={options}
        size={size}
        vertical={vertical}
        value={value}
        shape={shape}
        name={name}
        // reactNode
        // event
        onChange={onChange}></Segmented>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-segmented', AntdSegmentedElement);
