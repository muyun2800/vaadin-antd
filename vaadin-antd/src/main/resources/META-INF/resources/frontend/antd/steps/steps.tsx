import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Steps, StepProps, ConfigProvider } from 'antd';
import * as AllIcons from '@ant-design/icons';
import { useThemeStore } from '../common/store/theme-store';

class AntdStepsElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [current, setCurrent] = hooks.useState<number>('current');
        const [direction, setDirection] = hooks.useState<any>('direction');
        const [initial, setInitial] = hooks.useState<number>('initial');
        const [labelPlacement, setLabelPlacement] = hooks.useState<any>('labelPlacement');
        const [percent, setPercent] = hooks.useState<number>('percent');
        const [progressDot, setProgressDot] = hooks.useState<boolean>('progressDot');
        const [responsive, setResponsive] = hooks.useState<boolean>('responsive');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');
        const [type, setType] = hooks.useState<any>('type');
        //  const [onChange, setOnChange] = hooks.useState<string>('onChange');
        const [items, setItems] = hooks.useState<any>('items');
        // 处理items中的图标
        for (let item of items) {
            // @ts-ignore
            const Icon = AllIcons[item.icon] as any;
            if (Icon == null || Icon == undefined) {
                item.icon = '';
            } else {
            // 创建icon实例
            item.icon = <Icon />;
        }
        // 删除无用的字段，防止渲染时无法识别而出错
        // delete item.iconName;
    }

    // 事件
    const fireChangeEvent = hooks.useCustomEvent<any>('stepsChange');
    const onChange = (current: number) => {
        fireChangeEvent({ current });
        setCurrent(current);
    };
    const globalTheme = useThemeStore((state: any) => state.theme);

    return (
    <ConfigProvider theme={globalTheme}>
    <Steps
    className={reactClassName}
    style={reactStyle}
    current={current}
    direction={direction}
    initial={initial}
    labelPlacement={labelPlacement}
    percent={percent}
    progressDot={progressDot}
    responsive={responsive}
    size={size}
    status={status}
    type={type}
    onChange={onChange}
    items={items}></Steps>
    </ConfigProvider>
    );
}
}

customElements.define('antd-steps', AntdStepsElement);
