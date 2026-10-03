import { Button } from 'antd';

function withCustomRender(WrappedComponent: any) {
    // 返回的新组件接收原组件的所有 props
    return function EnhancedComponent(props: any) {
        const { loading, icon, ...restProps } = props;

        if (loading) {
        return (
        <>
        <WrappedComponent {...restProps} loading={true} />
    <div style={{ display: 'none' }}>{icon}</div>
    </>
    );
} else {
return (
<>
<WrappedComponent {...restProps} loading={false} icon={icon} />
<div style={{ display: 'none' }}>{icon}</div>
</>
);
}
};
}

// 使用 HOC 来增强 Button 组件
const EnhancedButton = withCustomRender(Button);

//export default withCustomRender;
export default EnhancedButton;
