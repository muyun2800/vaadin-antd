import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Typography } from 'antd';
import { pickMouseEventArgs } from '../common/event-util';
const { Paragraph } = Typography;
import { useThemeStore } from '../common/store/theme-store';



class AntParagraphElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [code, setCode] = hooks.useState<boolean>('code');
        const [copyable, setCopyable] = hooks.useState<any>('copyable');
        const [deleted, setDeleted] = hooks.useState<boolean>('deleted');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [editable, setEditable] = hooks.useState<any>('editable');
        const [ellipsis, setEllipsis] = hooks.useState<any>('ellipsis');
        const [mark, setMark] = hooks.useState<boolean>('mark');
        const [strong, setStrong] = hooks.useState<boolean>('strong');
        const [italic, setItalic] = hooks.useState<boolean>('italic');
        const [type, setType] = hooks.useState<any>('type');
        const [underline, setUnderline] = hooks.useState<boolean>('underline');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // 事件
        const fireClickEvent = hooks.useCustomEvent<any>('mouseClick');
        const onClick = (e: any) => {
            fireClickEvent({ mouseEventArgs: pickMouseEventArgs(e) });
        };
        const globalTheme = useThemeStore((state: any) => state.theme);



        return (
        <ConfigProvider  theme={globalTheme}>
        <Paragraph
        className={reactClassName}
        style={reactStyle}
        code={code}
        copyable={copyable}
        delete={deleted}
        disabled={disabled}
        editable={editable}
        ellipsis={ellipsis}
        mark={mark}
        onClick={onClick}
        strong={strong}
        italic={italic}
        type={type}
        underline={underline}>
        {contentWrapper}
        </Paragraph> </ConfigProvider>
        );
    }
}

customElements.define('antd-paragraph', AntParagraphElement);
