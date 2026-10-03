import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { createStyles } from 'antd-style';
import { pickMouseEventArgs } from '../common/event-util';
import { Button, ConfigProvider } from 'antd';

//import EnhancedButton from "./button-hoc.tsx";

import { useThemeStore } from '../common/store/theme-store';

// 添加css, 匹配 ant-btn-icon，当hasIcon为false时，
const useStyles = createStyles(({ css }) => ({
    hideIcon: css`
    .ant-btn-icon {
      display: none !important;
    }
  `,
}));

class AntdButtonElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [autoInsertSpace, setAutoInsertSpace] = hooks.useState<boolean>('autoInsertSpace');
        const [block, setBlock] = hooks.useState<boolean>('block');
        //  const [classNames, setClassNames] = hooks.useState<string>('classNames');
        // const [styles, setStyles] = hooks.useState<string>('styles');
        const [color, setColor] = hooks.useState<any>('color');
        const [danger, setDanger] = hooks.useState<boolean>('danger');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [hidden, setHidden] = hooks.useState<boolean>('hidden');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [href, setHref] = hooks.useState<string>('href');
        const [target, setTarget] = hooks.useState<string>('target');
        const [htmlType, setHtmlType] = hooks.useState<any>('htmlType');
        const [loading, setLoading] = hooks.useState<any>('loading');
        const [shape, setShape] = hooks.useState<any>('shape');
        const [size, setSize] = hooks.useState<any>('size');
        const [type, setType] = hooks.useState<any>('type');
        const [variant, setVariant] = hooks.useState<any>('variant');
        const [text, setText] = hooks.useState<string>('text');
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        // icon相关
        const [iconPosition, setIconPosition] = hooks.useState<any>('iconPosition');
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const iconWrapper = hooks.useContent('iconWrapper');
        // 事件
        const fireClickEvent = hooks.useCustomEvent<any>('mouseClick');
        const onClick = (e: any) => {
            fireClickEvent({ mouseEventArgs: pickMouseEventArgs(e) });
        };

        const { styles } = useStyles();
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Button
        className={!hasIcon ? styles.hideIcon : ''}
        // className={reactClassName}
        autoInsertSpace={autoInsertSpace}
        block={block}
        // classNames={classNames}
        // styles={styles}
        color={color}
        danger={danger}
        disabled={disabled}
        hidden={hidden}
        ghost={ghost}
        href={href}
        target={target}
        htmlType={htmlType}
        loading={loading}
        shape={shape}
        size={size}
        type={type}
        variant={variant}
        icon={iconWrapper}
        iconPosition={iconPosition}
        //

        style={reactStyle}
        //
        onClick={onClick}
        //
        // onClick={ () => console.log('clicked')}
        // onMouseEnter={(e) => {
        //   console.log('button enter');
        //   const mouseenter2 = new CustomEvent('mouseenter2', {
        //     detail: { message: 'Hello, World!' },
        //     bubbles: true,
        //     cancelable: true
        //   });
        //    e.currentTarget.dispatchEvent(mouseenter2);
        // }}

        // onMouseLeave={(e) => {
        //   console.log('button leave');
        //    const mouseleave2 = new CustomEvent('mouseleave2', {
        //     detail: { message: 'Hello, World!' },
        //     bubbles: true,
        //     cancelable: true
        //   });
        //    e.currentTarget.dispatchEvent(mouseleave2);
        // }}
        //  onFocus={ () => console.log('focus')}
        >
        {text}
        </Button>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-button', AntdButtonElement);
