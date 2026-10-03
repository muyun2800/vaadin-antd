import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter';


/**
 * 提取公共属性
 * @param hooks
 * @returns
 */
function useCommonProps(hooks: RenderHooks) {
    const [style, setStyle] = hooks.useState<React.CSSProperties>('reactStyle');
    const [className, setClassName] = hooks.useState<string>('reactClassName');
    const [autoComplete, setAutoComplete] = hooks.useState<string>('autoComplete');
    const [placeholder, setPlaceholder] = hooks.useState<string>('placeholder');
    const [allowClear, setAllowClear] = hooks.useState<boolean>('allowClear');

    const [count, setCount] = hooks.useState<any>('count');
    const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
    const [readOnly, setReadOnly] = hooks.useState<boolean>('readOnly');
    //const [reactId, setReactId] = hooks.useState<string>('reactId');
    const [maxLength, setMaxLength] = hooks.useState<number>('maxLength');
    const [showCount, setShowCount] = hooks.useState<boolean>('showCount');
    const [status, setStatus] = hooks.useState<any>('status');

    const [size, setSize] = hooks.useState<any>('size');
    const [type, setType] = hooks.useState<string>('type');
    const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
    const [value, setValue] = hooks.useState<string>('value');
    const [variant, setVariant] = hooks.useState<any>('variant');


    // event
    // onChange
    const fireChangeEvent = hooks.useCustomEvent<any>('inputChange');
    const onChange = (e: any) => {
        const newValue = e.target.value;
        setValue(newValue);
        fireChangeEvent({ value: newValue });
    };
    // onPressEnter
    const firePressEnterEvent = hooks.useCustomEvent<any>('inputPressEnter');
    const onPressEnter = (e: any) => {
        firePressEnterEvent({});
    };
    // onClear
    const fireClearEvent = hooks.useCustomEvent<any>('inputClear');
    const onClear = () => {
        fireClearEvent({});
    };


    return {
        commonGetters: {
            style,
            className,
            autoComplete,
            placeholder,
            allowClear,
            count,
            disabled,
            readOnly,
            maxLength,
            showCount,
            status,
            size,
            type,
            defaultValue,
            value,
            variant,
            // event
            onChange,
            onPressEnter,
            onClear
        },
        commonSetters: {
            setStyle,
            setClassName,
            setAutoComplete,
            setPlaceholder,
            setAllowClear,
            setCount,
            setDisabled,
            setReadOnly,
            setMaxLength,
            setShowCount,
            setStatus,
            setSize,
            setType,
            setValue,
            setDefaultValue,
            setVariant


        }
    }
}


export default useCommonProps;



