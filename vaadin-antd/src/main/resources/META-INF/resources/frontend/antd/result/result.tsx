import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Result } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdResultElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [status, setStatus] = hooks.useState<any>('status');
        // extra
        const [hasExtra, setHasExtra] = hooks.useState<boolean>('hasExtra');
        const extra = hasExtra == true ? hooks.useContent('extraWrapper') : null;

        // subTitle
        const [hasSubTitle, setHasSubTitle] = hooks.useState<boolean>('hasSubTitle');
        const subTitle = hasSubTitle == true ? hooks.useContent('subTitleWrapper') : null;
        // title
        const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
        const title = hasTitle == true ? hooks.useContent('titleWrapper') : null;
        // icon
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const icon = hasIcon == true ? hooks.useContent('iconWrapper') : undefined;

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Result
        className={reactClassName}
        style={reactStyle}
        status={status}
        // reactNode
        extra={extra}
        subTitle={subTitle}
        title={title}
        icon={icon}
        // event
        ></Result>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-result', AntdResultElement);
