package com.muyun.vaadin.antd.upload.event;

import cn.hutool.json.JSONUtil;
import com.muyun.vaadin.antd.upload.props.UploadFile;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import elemental.json.impl.JreJsonArray;
import elemental.json.impl.JreJsonObject;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 *
 */
@DomEvent("uploadChange")
@Getter
@ToString
public class UploadChangeEvent extends ComponentEvent<Component> {


    private transient UploadFile uploadFile;

    private transient List<UploadFile> uploadFileList;

    public UploadChangeEvent(Component source, boolean fromClient,
                             @EventData("event.detail.file") JreJsonObject fileObject,
                             @EventData("event.detail.fileList") JreJsonArray fileListJsonArray
    ) {
        super(source, fromClient);
        //
        if (fileObject != null) {
            System.out.println("fileObject = " + fileObject);
            String fileJson = JsonUtil.stringify(fileObject);
            System.out.println("fileJson = " + fileJson);
            this.uploadFile = JSONUtil.toBean(fileJson, UploadFile.class);
        }
        //
        if (fileListJsonArray != null) {
            String fileListJson = JsonUtil.stringify(fileListJsonArray);
            this.uploadFileList = JSONUtil.toList(fileListJson, UploadFile.class);
        }
    }


}
