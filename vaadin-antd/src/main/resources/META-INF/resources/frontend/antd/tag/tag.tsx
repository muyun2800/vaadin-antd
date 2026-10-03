import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Tag } from 'antd';
import { pick } from 'lodash-es';
import { useThemeStore } from '../common/store/theme-store';

class AntdTagElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [color, setColor] = hooks.useState<string>('color');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [text, setText] = hooks.useState<string>('text');

        // closeIcon
        let closeIcon = null;
        const [defaultCloseIconEnabled, setDefaultCloseIconEnabled] = hooks.useState<boolean>('defaultCloseIconEnabled');
        const [hasCloseIcon, setHasCloseIcon] = hooks.useState<boolean>('hasCloseIcon');
        if (defaultCloseIconEnabled == true) {
            closeIcon = defaultCloseIconEnabled;
        } else {
            closeIcon = hasCloseIcon == true ? hooks.useContent('closeIconWrapper') : null;
        }

        // icon
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const icon = hasIcon == true ? hooks.useContent('iconWrapper') : null;

        // event
        const fireCloseEvent = hooks.useCustomEvent<any>('tagClose');
        const onClose = (e: any) => {
            //console.log('mouse event', e);
            const mouseEventArgs = pick(e, [
                'screenX',
                'screenY',
                'clientX',
                'clientY',
                'clickCount',
                'button',
                'ctrlKey',
                'shiftKey',
                'altKey',
                'metaKey',
                'buttons',
                'movementX',
                'movementY',
                'pageX',
                'pageY',
            ]);
            fireCloseEvent({ mouseEventArgs: mouseEventArgs });
        };

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Tag
        className={reactClassName}
        style={reactStyle}
        color={color}
        bordered={bordered}
        // reactNode
        closeIcon={closeIcon}
        icon={icon}
        // event
        onClose={onClose}>
        {text}
        </Tag>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-tag', AntdTagElement);
