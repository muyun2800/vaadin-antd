import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Upload } from 'antd';
import useCommonProps from './upload-props';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdUploadDraggerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const { commonGetters, commonSetters } = useCommonProps(hooks);
        const { contentWrapper, reactClassName, reactStyle, ...restProps } = commonGetters;
        //
        const [height, setHeight] = hooks.useState<number>('height');

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Upload.Dragger
        className={reactClassName}
        style={reactStyle}
        height={height}
        // 公共的属性
    {...restProps}>
{contentWrapper}
</Upload.Dragger>
</ConfigProvider>
);
}
}

customElements.define('antd-upload-dragger', AntdUploadDraggerElement);
