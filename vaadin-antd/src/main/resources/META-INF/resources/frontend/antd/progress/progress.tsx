import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Progress } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdProgressElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [format, setFormat] = hooks.useState<any>('format');
        const [percent, setPercent] = hooks.useState<number>('percent');
        const [showInfo, setShowInfo] = hooks.useState<boolean>('showInfo');
        const [status, setStatus] = hooks.useState<any>('status');
        const [strokeColor, setStrokeColor] = hooks.useState<string>('strokeColor');
        const [strokeLinecap, setStrokeLinecap] = hooks.useState<any>('strokeLinecap');
        const [success, setSuccess] = hooks.useState<any>('success');
        const [trailColor, setTrailColor] = hooks.useState<string>('trailColor');
        const [type, setType] = hooks.useState<any>('type');
        const [size, setSize] = hooks.useState<any>('size');
        const [steps, setSteps] = hooks.useState<number>('steps');
        const [rounding, setRounding] = hooks.useState<any>('rounding');
        const [percentPosition, setPercentPosition] = hooks.useState<any>('percentPosition');
        const [strokeWidth, setStrokeWidth] = hooks.useState<number>('strokeWidth');
        const [gapDegree, setGapDegree] = hooks.useState<number>('gapDegree');
        const [gapPosition, setGapPosition] = hooks.useState<any>('gapPosition');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Progress
        className={reactClassName}
        style={reactStyle}
        format={format}
        percent={percent}
        showInfo={showInfo}
        status={status}
        strokeColor={strokeColor}
        strokeLinecap={strokeLinecap}
        success={success}
        trailColor={trailColor}
        type={type}
        size={size}
        steps={steps}
        rounding={rounding}
        percentPosition={percentPosition}
        strokeWidth={strokeWidth}
        gapDegree={gapDegree}
        gapPosition={gapPosition}
        // reactNode
        // event
        ></Progress>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-progress', AntdProgressElement);
