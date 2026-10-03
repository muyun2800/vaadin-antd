import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ConfigProvider, Divider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdDividerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [reactChildren, setReactChildren] = hooks.useState<string>('reactChildren');

        const [dashed, setDashed] = hooks.useState<boolean>('dashed');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [orientation, setOrientation] = hooks.useState<any>('orientation');
        const [orientationMargin, setOrientationMargin] = hooks.useState<string>('orientationMargin');
        const [plain, setPlain] = hooks.useState<boolean>('plain');
        const [type, setType] = hooks.useState<any>('type');
        // 文本内容
        const [text, setText] = hooks.useState<string>('text');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Divider
        className={reactClassName}
        style={reactStyle}
        // children={reactChildren}

        dashed={dashed}
        variant={variant}
        orientation={orientation}
        orientationMargin={orientationMargin}
        plain={plain}
        type={type}>
        {text}
        </Divider>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-divider', AntdDividerElement);
