import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Typography } from 'antd';
import { pickMouseEventArgs } from '../common/event-util';
const { Text } = Typography;
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntTextElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [code, setCode] = hooks.useState<any>('code');
        const [copyable, setCopyable] = hooks.useState<any>('copyable');
        const [deleted, setDeleted] = hooks.useState<boolean>('deleted');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [editable, setEditable] = hooks.useState<any>('editable');
        const [ellipsis, setEllipsis] = hooks.useState<any>('ellipsis');
        const [keyboard, setKeyboard] = hooks.useState<boolean>('keyboard');
        const [mark, setMark] = hooks.useState<boolean>('mark');
        //const [onClick, setOnClick] = hooks.useState<string>('onClick');
        const [strong, setStrong] = hooks.useState<boolean>('strong');
        const [italic, setItalic] = hooks.useState<boolean>('italic');
        const [type, setType] = hooks.useState<any>('type');
        const [underline, setUnderline] = hooks.useState<boolean>('underline');
        const [text, setText] = hooks.useState<string>('text');

        // 内容包装器
        // const contentWrapper = hooks.useContent('contentWrapper')

        // 事件
        const fireClickEvent = hooks.useCustomEvent<any>('mouseClick');
        const onClick = (e: any) => {
            fireClickEvent({ mouseEventArgs: pickMouseEventArgs(e) });
        };

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Text
        className={reactClassName}
        style={reactStyle}
        code={code}
        copyable={copyable}
        delete={deleted}
        disabled={disabled}
        editable={editable}
        ellipsis={ellipsis}
        keyboard={keyboard}
        mark={mark}
        onClick={onClick}
        strong={strong}
        italic={italic}
        type={type}
        underline={underline}>
        {text}
        </Text>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-text', AntTextElement);
