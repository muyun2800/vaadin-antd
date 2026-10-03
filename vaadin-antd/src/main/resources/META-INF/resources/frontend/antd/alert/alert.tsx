import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Alert, ConfigProvider } from 'antd';
import { useThemeStore } from '../common/store/theme-store';




class AntdAlertElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [afterClose, setAfterClose] = hooks.useState<any>('afterClose');
        const [banner, setBanner] = hooks.useState<boolean>('banner');
        const [closable, setClosable] = hooks.useState<boolean>('closable');
        const [showIcon, setShowIcon] = hooks.useState<boolean>('showIcon');
        const [type, setType] = hooks.useState<any>('type');

        // action
        const [hasAction, setHasAction] = hooks.useState<boolean>('hasAction');
        const action = hasAction == true ? hooks.useContent('actionWrapper') : null;
        // description
        const [hasDescription, setHasDescription] = hooks.useState<boolean>('hasDescription');
        const description = hasDescription == true ? hooks.useContent('descriptionWrapper') : null;
        // icon
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const iconWrapper = hooks.useContent('iconWrapper');
        const icon = hasIcon == true ? iconWrapper : null;
        // message
        const [hasMessage, setHasMessage] = hooks.useState<boolean>('hasMessage');
        const messageWrapper = hooks.useContent('messageWrapper');
        const message = hasMessage == true ? messageWrapper : null;

        // event
        const fireCloseEvent = hooks.useCustomEvent<any>('alertClose');
        const globalTheme = useThemeStore((state: any) => state.theme);




        return (
        <ConfigProvider  theme={globalTheme}>
        <Alert
        className={reactClassName}
        style={reactStyle}
        afterClose={afterClose}
        banner={banner}
        closable={closable}
        showIcon={showIcon}
        type={type}
        // reactNode
        action={action}
        description={description}
        icon={icon}
        message={message}
        // event
        onClose={(e) => fireCloseEvent({})}></Alert> </ConfigProvider>
        );
    }
}

customElements.define('antd-alert', AntdAlertElement);
