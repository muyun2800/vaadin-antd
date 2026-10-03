import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ConfigProvider, Upload } from 'antd';
import useCommonProps from './upload-props';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdUploadElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const { commonGetters, commonSetters } = useCommonProps(hooks);
        const { contentWrapper, reactClassName, reactStyle, ...restProps } = commonGetters;
        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <Upload
        className={reactClassName}
        style={reactStyle}
        // 公共的属性
    {...restProps}>
{contentWrapper}
</Upload>
</ConfigProvider>
);
}
}

customElements.define('antd-upload', AntdUploadElement);
