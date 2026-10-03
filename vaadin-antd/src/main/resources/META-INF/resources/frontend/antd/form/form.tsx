import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ColProps, ConfigProvider, Form } from 'antd';
import { Store } from 'antd/es/form/interface';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdFormElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [colon, setColon] = hooks.useState<boolean>('colon');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [component, setComponent] = hooks.useState<string>('component');
        const [fields, setFields] = hooks.useState<any>('fields');
        // const [ form, setForm] = hooks.useState<string>('form');
        const [feedbackIcons, setFeedbackIcons] = hooks.useState<any>('feedbackIcons');
        const [initialValues, setInitialValues] = hooks.useState<Store>('initialValues');
        const [labelAlign, setLabelAlign] = hooks.useState<any>('labelAlign');
        const [labelWrap, setLabelWrap] = hooks.useState<boolean>('labelWrap');
        const [labelCol, setLabelCol] = hooks.useState<ColProps>('labelCol');
        const [wrapperCol, setWrapperCol] = hooks.useState<ColProps>('wrapperCol');
        const [layout, setLayout] = hooks.useState<any>('layout');
        const [name, setName] = hooks.useState<string>('name');
        const [preserve, setPreserve] = hooks.useState<boolean>('preserve');
        const [requiredMark, setRequiredMark] = hooks.useState<boolean>('requiredMark');
        const [scrollToFirstError, setScrollToFirstError] = hooks.useState<boolean>('scrollToFirstError');
        const [size, setSize] = hooks.useState<any>('size');
        const [validateMessages, setValidateMessages] = hooks.useState<any>('validateMessages');
        const [validateTrigger, setValidateTrigger] = hooks.useState<string>('validateTrigger');
        const [variant, setVariant] = hooks.useState<any>('variant');

        const [clearOnDestroy, setClearOnDestroy] = hooks.useState<boolean>('clearOnDestroy');
        const [autoComplete, setAutoComplete] = hooks.useState<string>('autoComplete');

        // 内容包装器
        const formContentWrapper = hooks.useContent('formContentWrapper');

        // event
        const fireFieldsChangeEvent = hooks.useCustomEvent<any>('formFieldsChange');
        const fireValuesChangeEvent = hooks.useCustomEvent<any>('formValuesChange');

        //
        const fireFinishEvent = hooks.useCustomEvent<any>('formFinish');
        const onFinish = (values: any) => {
            //console.log('Success:', values);
            //setValue(value);
            fireFinishEvent({ values });
        };
        //
        const fireFinishFailedEvent = hooks.useCustomEvent<any>('formFinishFailed');
        const onFinishFailed = (errorInfo: any) => {
            // console.log('Failed:', errorInfo);
            //setValue(value);
            fireFinishFailedEvent({ errorInfo });
        };

        // const [form] = Form.useForm();

        // console.log("labelCol:", labelCol);
        //console.log('layout:', layout);

        // let item1 = <Form.Item></Form.Item>
        // item1.name = 'xx';

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Form
        className={reactClassName}
        style={reactStyle}
        name={name}
        labelCol={labelCol}
        wrapperCol={wrapperCol}
        colon={colon}
        disabled={disabled}
        component={component}
        fields={fields}
        // form={form}
        feedbackIcons={feedbackIcons}
        initialValues={initialValues}
        labelAlign={labelAlign}
        labelWrap={labelWrap}
        layout={layout}
        preserve={preserve}
        requiredMark={requiredMark}
        scrollToFirstError={scrollToFirstError}
        size={size}
        validateMessages={validateMessages}
        validateTrigger={validateTrigger}
        variant={variant}
        clearOnDestroy={clearOnDestroy}
        autoComplete={autoComplete}
        // event
        onFinish={onFinish}
        onFinishFailed={onFinishFailed}
        // onValuesChange={(e) => fireValuesChangeEvent()}
        // onFieldsChange={(e) => fireFieldsChangeEvent()}
        >
        <div>{formContentWrapper}</div>
        </Form></ConfigProvider>
        );
    }
}

customElements.define('antd-form', AntdFormElement);
