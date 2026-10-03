import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ColProps, ConfigProvider, Form } from 'antd';
import { Rule } from 'antd/es/form';

import { useThemeStore } from '../common/store/theme-store';

class AntdFormItemElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [colon, setColon] = hooks.useState<boolean>('colon');
        const [dependencies, setDependencies] = hooks.useState<any>('dependencies');
        // const [getValueFromEvent, setGetValueFromEvent] = hooks.useState<string>('getValueFromEvent');
        //  const [getValueProps, setGetValueProps] = hooks.useState<string>('getValueProps');
        const [hasFeedback, setHasFeedback] = hooks.useState<boolean>('hasFeedback');
        const [hidden, setHidden] = hooks.useState<boolean>('hidden');
        const [htmlFor, setHtmlFor] = hooks.useState<string>('htmlFor');
        const [initialValue, setInitialValue] = hooks.useState<string>('initialValue');
        const [labelAlign, setLabelAlign] = hooks.useState<any>('labelAlign');
        const [labelCol, setLabelCol] = hooks.useState<ColProps>('labelCol');
        const [messageVariables, setMessageVariables] = hooks.useState<string>('messageVariables');
        const [name, setName] = hooks.useState<string>('name');
        const [normalize, setNormalize] = hooks.useState<string>('normalize');
        const [noStyle, setNoStyle] = hooks.useState<boolean>('noStyle');
        const [preserve, setPreserve] = hooks.useState<boolean>('preserve');
        const [required, setRequired] = hooks.useState<boolean>('required');
        const [rules, setRules] = hooks.useState<Rule[]>('rules');
        const [shouldUpdate, setShouldUpdate] = hooks.useState<boolean>('shouldUpdate');
        const [trigger, setTrigger] = hooks.useState<string>('trigger');
        const [validateFirst, setValidateFirst] = hooks.useState<boolean>('validateFirst');
        const [validateDebounce, setValidateDebounce] = hooks.useState<number>('validateDebounce');
        const [validateStatus, setValidateStatus] = hooks.useState<any>('validateStatus');
        const [validateTrigger, setValidateTrigger] = hooks.useState<string>('validateTrigger');
        const [valuePropName, setValuePropName] = hooks.useState<string>('valuePropName');
        const [wrapperCol, setWrapperCol] = hooks.useState<ColProps>('wrapperCol');
        const [layout, setLayout] = hooks.useState<any>('layout');
        // 内容包装器
        const itemContentWrapper = hooks.useContent('itemContentWrapper');
        //console.log("itemContentWrapper", itemContentWrapper)
        // extra
        const [hasExtra, setHasExtra] = hooks.useState<boolean>('hasExtra');
        const extraWrapper = hooks.useContent('extraWrapper');
        const extra = hasExtra == true ? extraWrapper : null;
        // help
        //  const [hasHelp, setHasHelp] = hooks.useState<boolean>('hasHelp');
        //  const helpWrapper = hooks.useContent('helpWrapper');
        //const help = hasHelp == true ? helpWrapper : null;

        // label
        // let label = null;
        // const [hasLabel, setHasLabel] = hooks.useState<boolean>('hasLabel');
        // if (hasLabel == true) {
        //   label = hooks.useContent('labelWrapper');
        // }
        const [label, setLabel] = hooks.useState<string>('label');
        const [help, setHelp] = hooks.useState<string>('help');

        // tooltip
        const [hasTooltip, setHasTooltip] = hooks.useState<boolean>('hasTooltip');
        const tooltipWrapper = hooks.useContent('tooltipWrapper');
        const tooltip = hasTooltip == true ? tooltipWrapper : null;

        // event

        //console.log('layout:', layout);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Form.Item
        className={reactClassName}
        style={reactStyle}
        label={label}
        name={name}
        rules={rules}
        colon={colon}
        dependencies={dependencies}
        //getValueFromEvent={getValueFromEvent}
        // getValueProps={getValueProps}

        hidden={hidden}
        htmlFor={htmlFor}
        initialValue={initialValue}
        labelAlign={labelAlign}
        labelCol={labelCol}
        //  messageVariables={messageVariables}
        //  normalize={normalize}
        //   noStyle={noStyle}
        preserve={preserve}
        required={required}
        shouldUpdate={shouldUpdate}
        trigger={trigger}
        validateFirst={validateFirst}
        validateDebounce={validateDebounce}
        validateTrigger={validateTrigger}
        valuePropName={valuePropName}
        wrapperCol={wrapperCol}
        layout={layout}
        // reactNode
        extra={extra}
        hasFeedback={true}
        validateStatus={validateStatus}
        help={help}
        tooltip={tooltip}
        // event
        >
        {itemContentWrapper}
        </Form.Item>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-form-item', AntdFormItemElement);
