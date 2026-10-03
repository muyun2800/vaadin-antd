import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Card, ConfigProvider } from 'antd';

import { useThemeStore } from '../common/store/theme-store';

class AntdCardMetaElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');
        const [avatar, setAvatar] = hooks.useState<string>('avatar');

        const [description, setDescription] = hooks.useState<string>('description');

        const [title, setTitle] = hooks.useState<string>('title');
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <Card.Meta
        className={reactClassName}
        style={reactStyle}
        avatar={avatar}
        description={description}
        title={title}></Card.Meta>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-card-meta', AntdCardMetaElement);
