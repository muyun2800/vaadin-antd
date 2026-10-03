import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Empty } from 'antd';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdEmptyElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        //  const [ imageStyle, setImageStyle] = hooks.useState<React.CSSProperties>('imageStyle');

        // description
        // const [hasDescription, setHasDescription] = hooks.useState<boolean>('hasDescription');
        let description;
        const [descriptionStatus] = hooks.useState<number>('descriptionStatus');
        if (descriptionStatus == 0) {
            description = undefined;
        } else if (descriptionStatus == 1) {
            description = null;
        } else if (descriptionStatus == 2) {
            description = hooks.useContent('descriptionWrapper');
        }

        // const description = (hasDescription == true ? hooks.useContent('descriptionWrapper') : undefined);

        // image
        const [hasImage, setHasImage] = hooks.useState<boolean>('hasImage');
        const image = hasImage == true ? hooks.useContent('imageWrapper') : undefined;

        // event

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Empty
        className={reactClassName}
        style={reactStyle}
        /** @deprecated Please use `styles={{ image: {} }}` instead */
        // imageStyle = { imageStyle }
        // reactNode
        description={description}
        image={image}
        // event
        ></Empty>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-empty', AntdEmptyElement);
