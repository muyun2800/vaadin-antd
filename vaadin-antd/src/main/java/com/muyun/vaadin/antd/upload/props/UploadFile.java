package com.muyun.vaadin.antd.upload.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.avatar.enums.CrossOrigin;
import com.muyun.vaadin.antd.upload.enums.UploadFileStatus;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UploadFile {


    /**
     * CORS 属性设置
     * 默认值：-
     *
     * @since 4.20.0
     **/
    private CrossOrigin crossOrigin;


    /**
     * 文件名
     * 默认值：-
     *
     * @since -
     **/
    private String name;


    /**
     * 上传进度
     * 默认值：-
     *
     * @since -
     **/
    private Double percent;


    /**
     * 上传状态，不同状态展示颜色也会有所不同
     * 默认值：-
     *
     * @since -
     **/
    private UploadFileStatus status;


    /**
     * 缩略图地址
     * 默认值：-
     *
     * @since -
     **/
    private String thumbUrl;


    /**
     * 唯一标识符，不设置时会自动生成
     * 默认值：-
     *
     * @since -
     **/
    private String uid;


    /**
     * 下载地址
     * 默认值：-
     *
     * @since -
     **/
    private String url;


    private Long size;


    private String fileName;


    private Long lastModified;

    private LocalDateTime lastModifiedDate;

    private Object originFileObj;

    private String type;

    private Object xhr;

    private String preview;

    /**
     * 这个可能是String, 也可以是一个Map
     */
    private Object response;

    private Object error;

    private Object linkProps;


}