import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter';


/**
 * 提取公共属性
 * @param hooks
 * @returns
 */
function useCommonProps(hooks: RenderHooks) {
    const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
    const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

    const [accept, setAccept] = hooks.useState<string>('accept');
    const [action, setAction] = hooks.useState<string>('action');
    // const [beforeUpload, setBeforeUpload] = hooks.useState<boolean>('beforeUpload');
    // const [customRequest, setCustomRequest] = hooks.useState<string>('customRequest');
    const [data, setData] = hooks.useState<any>('data');
    const [defaultFileList, setDefaultFileList] = hooks.useState<any>('defaultFileList');
    const [directory, setDirectory] = hooks.useState<boolean>('directory');
    const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
    const [fileList, setFileList] = hooks.useState<any>('fileList');
    const [headers, setHeaders] = hooks.useState<any>('headers');
    const [iconRender, setIconRender] = hooks.useState<any>('iconRender');
    const [isImageUrl, setIsImageUrl] = hooks.useState<any>('isImageUrl');
    // const [itemRender, setItemRender] = hooks.useState<any>('itemRender');
    const [listType, setListType] = hooks.useState<any>('listType');
    const [maxCount, setMaxCount] = hooks.useState<number>('maxCount');
    const [method, setMethod] = hooks.useState<any>('method');
    const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
    const [name, setName] = hooks.useState<string>('name');
    const [openFileDialogOnClick, setOpenFileDialogOnClick] = hooks.useState<boolean>('openFileDialogOnClick');
    const [pastable, setPastable] = hooks.useState<any>('pastable');
    // const [previewFile, setPreviewFile] = hooks.useState<string>('previewFile');
    const [progress, setProgress] = hooks.useState<any>('progress');
    const [showUploadList, setShowUploadList] = hooks.useState<any>('showUploadList');
    const [withCredentials, setWithCredentials] = hooks.useState<boolean>('withCredentials');
    // 内容包装器
    const contentWrapper = hooks.useContent('contentWrapper');

    // event
    const fireChangeEvent = hooks.useCustomEvent<any>('uploadChange');
    const onChange = (info: any) => {
        fireChangeEvent({ file: info.file, fileList: info.fileList });
        // console.log('onChange file:', info.file);
        // console.log('onChange fileList:', info.fileList);
        // console.log('onChange event:', info.event);
        setFileList(info.fileList);
    };
    const fireDropEvent = hooks.useCustomEvent<any>('uploadDrop');
    const onDrop = (e: any) => {
        fireDropEvent({});
    };
    const fireDownloadEvent = hooks.useCustomEvent<any>('uploadDownload');
    const onDownload = (e: any) => {
        fireDownloadEvent({});
    };
    const firePreviewEvent = hooks.useCustomEvent<any>('uploadPreview');
    const onPreview = (e: any) => {
        firePreviewEvent({});
    };
    const fireRemoveEvent = hooks.useCustomEvent<any>('uploadRemove  ');
    const onRemove = (e: any) => {
        fireRemoveEvent({});
    };


    return {
        commonGetters: {
            reactClassName,
            reactStyle,
            accept,
            action,
            data,
            defaultFileList,
            directory, disabled,
            fileList, headers,
            iconRender, isImageUrl,
            listType, maxCount, method,
            multiple,
            name,
            openFileDialogOnClick,
            pastable,
            progress,
            showUploadList,
            withCredentials,
            contentWrapper,
            onChange,
            onDrop,
            onDownload,
            onPreview,
            onRemove
        },
        commonSetters: {

        }
    }
}


export default useCommonProps;



