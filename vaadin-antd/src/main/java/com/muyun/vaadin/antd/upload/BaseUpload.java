package com.muyun.vaadin.antd.upload;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.upload.enums.UploadListType;
import com.muyun.vaadin.antd.upload.event.*;
import com.muyun.vaadin.antd.upload.props.UploadFile;
import com.vaadin.flow.component.ComponentEventListener;

import java.util.List;
import java.util.Map;

import static com.muyun.vaadin.antd.common.Constants.*;

/**
 * Upload
 *
 * @author muyun
 **/
public class BaseUpload<T extends BaseUpload<T>>
        extends BaseAntdComponent<T> implements HasChildren<T> {

    private static final String STATE_FILE_LIST = "fileList";


    public BaseUpload() {
        // 注册状态监听器
        addStateChangeListener(STATE_FILE_LIST, Object.class, p -> {
        });
    }


    /**
     * 接受上传的文件类型，详见 input accept Attribute
     **/
    public String getAccept() {
        return getState("accept", String.class);
    }

    /**
     * 接受上传的文件类型，详见 input accept Attribute
     *
     * @param accept 默认值：-
     **/
    public T setAccept(String accept) {
        setState("accept", accept);
        return (T) this;
    }


    /**
     * 上传的地址
     **/
    public String getAction() {
        return getState("action", String.class);
    }

    /**
     * 上传的地址
     *
     * @param action 默认值：-
     **/
    public T setAction(String action) {
        setState("action", action);
        return (T) this;
    }


    /**
     * 上传文件之前的钩子，参数为上传的文件，若返回 false 则停止上传。支持返回一个 Promise 对象，Promise 对象 reject 时则停止上传，resolve 时开始上传（ resolve 传入 File 或 Blob 对象则上传 resolve 传入对象）；也可以返回 Upload.LIST_IGNORE，此时列表中将不展示此文件。 注意：IE9 不支持该方法
     **/
    public Boolean getBeforeUpload() {
        return getState("beforeUpload", Boolean.class);
    }

    /**
     * 上传文件之前的钩子，参数为上传的文件，若返回 false 则停止上传。支持返回一个 Promise 对象，Promise 对象 reject 时则停止上传，resolve 时开始上传（ resolve 传入 File 或 Blob 对象则上传 resolve 传入对象）；也可以返回 Upload.LIST_IGNORE，此时列表中将不展示此文件。 注意：IE9 不支持该方法
     *
     * @param beforeUpload 默认值：-
     **/
    public T setBeforeUpload(Boolean beforeUpload) {
        setState("beforeUpload", beforeUpload);
        return (T) this;
    }


    /**
     * 通过覆盖默认的上传行为，可以自定义自己的上传实现
     **/
    public String getCustomRequest() {
        return getState("customRequest", String.class);
    }

    /**
     * 通过覆盖默认的上传行为，可以自定义自己的上传实现
     *
     * @param customRequest 默认值：-
     **/
    public T setCustomRequest(String customRequest) {
        setState("customRequest", customRequest);
        return (T) this;
    }


    /**
     * 上传所需额外参数或返回上传额外参数的方法
     **/
    public String getData() {
        return getState("data", String.class);
    }

    /**
     * 上传所需额外参数或返回上传额外参数的方法
     *
     * @param data 默认值：-
     **/
    public T setData(String data) {
        setState("data", data);
        return (T) this;
    }


    /**
     * 默认已经上传的文件列表
     **/
    public String getDefaultFileList() {
        return getState("defaultFileList", String.class);
    }

    /**
     * 默认已经上传的文件列表
     *
     * @param defaultFileList 默认值：-
     **/
    public T setDefaultFileList(String defaultFileList) {
        setState("defaultFileList", defaultFileList);
        return (T) this;
    }


    /**
     * 支持上传文件夹（caniuse）
     **/
    public Boolean getDirectory() {
        return getState("directory", Boolean.class);
    }

    /**
     * 支持上传文件夹（caniuse）
     *
     * @param directory 默认值：false
     **/
    public T setDirectory(Boolean directory) {
        setState("directory", directory);
        return (T) this;
    }


    /**
     * 是否禁用
     **/
    public Boolean getDisabled() {
        return getState(STATE_DISABLED, Boolean.class);
    }

    /**
     * 是否禁用
     *
     * @param disabled 默认值：false
     **/
    public T setDisabled(Boolean disabled) {
        setState(STATE_DISABLED, disabled);
        return (T) this;
    }


    /**
     * 已经上传的文件列表（受控），使用此参数时，如果遇到 onChange 只调用一次的问题，请参考 #2423
     **/
    public List<UploadFile> getFileList() {
        return getState(STATE_FILE_LIST, new TypeReference<List<UploadFile>>() {
        });
    }

    /**
     * 已经上传的文件列表（受控），使用此参数时，如果遇到 onChange 只调用一次的问题，请参考 #2423
     *
     * @param fileList 默认值：-
     **/
    public T setFileList(List<UploadFile> fileList) {
        setState(STATE_FILE_LIST, fileList);
        return (T) this;
    }


    /**
     * 设置上传的请求头部，IE10 以上有效
     **/
    public String getHeaders() {
        return getState("headers", String.class);
    }

    /**
     * 设置上传的请求头部，IE10 以上有效
     *
     * @param headers 默认值：-
     **/
    public T setHeaders(Map<String, String> headers) {
        setState("headers", headers);
        return (T) this;
    }


    /**
     * 自定义显示 icon
     **/
    public String getIconRender() {
        return getState("iconRender", String.class);
    }

    /**
     * 自定义显示 icon
     *
     * @param iconRender 默认值：-
     **/
    public T setIconRender(String iconRender) {
        setState("iconRender", iconRender);
        return (T) this;
    }


    /**
     * 自定义缩略图是否使用 <img /> 标签进行显示
     **/
    public Boolean getIsImageUrl() {
        return getState("isImageUrl", Boolean.class);
    }

    /**
     * 自定义缩略图是否使用 <img /> 标签进行显示
     *
     * @param isImageUrl 默认值：(内部实现)
     **/
    public T setIsImageUrl(Boolean isImageUrl) {
        setState("isImageUrl", isImageUrl);
        return (T) this;
    }


    /**
     * 自定义上传列表项
     **/
    public String getItemRender() {
        return getState("itemRender", String.class);
    }

    /**
     * 自定义上传列表项
     *
     * @param itemRender 默认值：-
     **/
    public T setItemRender(String itemRender) {
        setState("itemRender", itemRender);
        return (T) this;
    }


    /**
     * 上传列表的内建样式，支持四种基本样式 text, picture, picture-card 和 picture-circle
     **/
    public UploadListType getListType() {
        return getState("listType", UploadListType.class);
    }

    /**
     * 上传列表的内建样式，支持四种基本样式 text, picture, picture-card 和 picture-circle
     *
     * @param listType 默认值：text
     **/
    public T setListType(UploadListType listType) {
        setState("listType", listType);
        return (T) this;
    }


    /**
     * 限制上传数量。当为 1 时，始终用最新上传的文件代替当前文件
     **/
    public Double getMaxCount() {
        return getState("maxCount", Double.class);
    }

    /**
     * 限制上传数量。当为 1 时，始终用最新上传的文件代替当前文件
     *
     * @param maxCount 默认值：-
     **/
    public T setMaxCount(Number maxCount) {
        setState("maxCount", maxCount);
        return (T) this;
    }


    /**
     * 上传请求的 http method
     **/
    public String getMethod() {
        return getState("method", String.class);
    }

    /**
     * 上传请求的 http method
     *
     * @param method 默认值：post
     **/
    public T setMethod(String method) {
        setState("method", method);
        return (T) this;
    }


    /**
     * 是否支持多选文件，ie10+ 支持。开启后按住 ctrl 可选择多个文件
     **/
    public Boolean getMultiple() {
        return getState(STATE_MULTIPLE, Boolean.class);
    }

    /**
     * 是否支持多选文件，ie10+ 支持。开启后按住 ctrl 可选择多个文件
     *
     * @param multiple 默认值：false
     **/
    public T setMultiple(Boolean multiple) {
        setState(STATE_MULTIPLE, multiple);
        return (T) this;
    }


    /**
     * 发到后台的文件参数名
     **/
    public String getName() {
        return getState(STATE_NAME, String.class);
    }

    /**
     * 发到后台的文件参数名
     *
     * @param name 默认值：file
     **/
    public T setName(String name) {
        setState(STATE_NAME, name);
        return (T) this;
    }


    /**
     * 点击打开文件对话框
     **/
    public Boolean getOpenFileDialogOnClick() {
        return getState("openFileDialogOnClick", Boolean.class);
    }

    /**
     * 点击打开文件对话框
     *
     * @param openFileDialogOnClick 默认值：true
     **/
    public T setOpenFileDialogOnClick(Boolean openFileDialogOnClick) {
        setState("openFileDialogOnClick", openFileDialogOnClick);
        return (T) this;
    }


    /**
     * 是否支持粘贴文件
     **/
    public Boolean getPastable() {
        return getState("pastable", Boolean.class);
    }

    /**
     * 是否支持粘贴文件
     *
     * @param pastable 默认值：false
     **/
    public T setPastable(Boolean pastable) {
        setState("pastable", pastable);
        return (T) this;
    }


    /**
     * 自定义文件预览逻辑
     **/
    public String getPreviewFile() {
        return getState("previewFile", String.class);
    }

    /**
     * 自定义文件预览逻辑
     *
     * @param previewFile 默认值：-
     **/
    public T setPreviewFile(String previewFile) {
        setState("previewFile", previewFile);
        return (T) this;
    }


    /**
     * 自定义进度条样式
     **/
    public String getProgress() {
        return getState("progress", String.class);
    }

    /**
     * 自定义进度条样式
     *
     * @param progress 默认值：{ strokeWidth: 2, showInfo: false }
     **/
    public T setProgress(String progress) {
        setState("progress", progress);
        return (T) this;
    }


    /**
     * 是否展示文件列表, 可设为一个对象，用于单独设定 extra(5.20.0+), showPreviewIcon, showRemoveIcon, showDownloadIcon, removeIcon 和 downloadIcon
     **/
    public Boolean getShowUploadList() {
        return getState("showUploadList", Boolean.class);
    }

    /**
     * 是否展示文件列表, 可设为一个对象，用于单独设定 extra(5.20.0+), showPreviewIcon, showRemoveIcon, showDownloadIcon, removeIcon 和 downloadIcon
     *
     * @param showUploadList 默认值：true
     **/
    public T setShowUploadList(Boolean showUploadList) {
        setState("showUploadList", showUploadList);
        return (T) this;
    }


    /**
     * 上传请求时是否携带 cookie
     **/
    public Boolean getWithCredentials() {
        return getState("withCredentials", Boolean.class);
    }

    /**
     * 上传请求时是否携带 cookie
     *
     * @param withCredentials 默认值：false
     **/
    public T setWithCredentials(Boolean withCredentials) {
        setState("withCredentials", withCredentials);
        return (T) this;
    }


    // *****************************************************************************************************************
    // ********************************************** ReactNode 相关 ****************************************************
    // *****************************************************************************************************************

    // *****************************************************************************************************************
    // ********************************************** 事件相关 ***********************************************************
    // *****************************************************************************************************************

    /**
     * @param listener
     */
    public T addChangeListener(ComponentEventListener<UploadChangeEvent> listener) {
        super.addListener(UploadChangeEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addDropListener(ComponentEventListener<UploadDropEvent> listener) {
        super.addListener(UploadDropEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addDownloadListener(ComponentEventListener<UploadDownloadEvent> listener) {
        super.addListener(UploadDownloadEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addPreviewListener(ComponentEventListener<UploadPreviewEvent> listener) {
        super.addListener(UploadPreviewEvent.class, listener);
        return (T) this;
    }


    /**
     * @param listener
     */
    public T addRemoveListener(ComponentEventListener<UploadRemoveEvent> listener) {
        super.addListener(UploadRemoveEvent.class, listener);
        return (T) this;
    }


}