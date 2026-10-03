import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Badge, ConfigProvider } from 'antd';
import { isNumber } from 'lodash-es';
import { useThemeStore } from '../common/store/theme-store';

class AntdBadgeElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [color, setColor] = hooks.useState<string>('color');

        const [dot, setDot] = hooks.useState<boolean>('dot');
        const [offset, setOffset] = hooks.useState<any>('offset');
        const [overflowCount, setOverflowCount] = hooks.useState<number>('overflowCount');
        const [showZero, setShowZero] = hooks.useState<boolean>('showZero');
        const [size, setSize] = hooks.useState<any>('size');
        const [status, setStatus] = hooks.useState<any>('status');

        const [title, setTitle] = hooks.useState<string>('title');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // count
        let count;
        const [countNumber, setCountNumber] = hooks.useState<number>('countNumber');
        //console.log('countNumber:', countNumber);
        if (isNumber(countNumber)) {
            count = countNumber;
        } else {
            const [hasCount, setHasCount] = hooks.useState<boolean>('hasCount');
            count = hasCount == true ? hooks.useContent('countWrapper') : null;
        }

        // text
        const [hasText, setHasText] = hooks.useState<boolean>('hasText');
        const text = hasText == true ? hooks.useContent('textWrapper') : null;

        // event

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Badge
        className={reactClassName}
        style={reactStyle}
        color={color}
        dot={dot}
        offset={offset}
        overflowCount={overflowCount}
        showZero={showZero}
        size={size}
        status={status}
        title={title}
        // reactNode
        count={count}
        text={text}
        // event
        >
        {contentWrapper}
        </Badge>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-badge', AntdBadgeElement);
