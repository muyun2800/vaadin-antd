package com.muyun.vaadin.antd.upload.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 上传状态, 不同状态展示颜色也会有所不同
 *
 * @author muyun
 **/
public enum UploadFileStatus implements IEnum<String> {

    /**
     * 错误状态
     */
    ERROR("error"),

    /**
     * 完成状态
     */
    DONE("done"),

    /**
     * 上传中状态
     */
    UPLOADING("uploading"),

    /**
     * 已移除状态
     */
    REMOVED("removed");


    private final String value;

    UploadFileStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static UploadFileStatus fromValue(String value) {
        return IEnum.fromValue(value, UploadFileStatus.class);
    }

}