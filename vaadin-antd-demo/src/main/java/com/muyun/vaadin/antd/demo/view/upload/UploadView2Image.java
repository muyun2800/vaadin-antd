package com.muyun.vaadin.antd.demo.view.upload;

import cn.hutool.core.collection.CollUtil;
import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.upload.Upload;
import com.muyun.vaadin.antd.upload.enums.UploadListType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/upload2")
@SuppressWarnings("java:S1199")
@Slf4j
public class UploadView2Image extends Div {

    public UploadView2Image() {

        Button uploadButton = new Button("", ButtonType.LINK)
                .setIcon(Icon.of(IconName.PLUS_OUTLINED));

        Upload upload = new Upload()
                .setName("file")
                .setAction("/api/upload")
                .setAccept(".png,.jpg")
                .setListType(UploadListType.PICTURE_CARD)
                .setMaxCount(1)
                .setHeaders(Map.of("authorization", "Bearer sk-xxx"))
                .add(uploadButton)
                .addChangeListener(event -> {
                    log.info("ChangeEvent:" + event);
                });
        //
        Button button = new Button("获取值")
                .addClickListener(event -> {
                    if (CollUtil.isNotEmpty(upload.getFileList())) {
                        Map response = (Map) upload.getFileList().get(0).getResponse();
                        log.info("response file url = " + response.get("url"));
                    }
                });
        //
        add(upload, button);
    }
}
