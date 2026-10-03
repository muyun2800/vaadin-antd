package com.muyun.vaadin.antd.demo.view.upload;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.upload.Upload;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/upload1")
@SuppressWarnings("java:S1199")
@Slf4j
public class UploadView1 extends Div {

    public UploadView1() {

        Upload upload = new Upload()
                .setName("file")
                .setAction("/api/upload")
                .setHeaders(Map.of("authorization", "Bearer sk-xxx"))

                //  .setPreviewFile(true)
                .add(new Button("点击上传文件", Icon.of("UploadOutlined")))
                .addChangeListener(event -> log.info("ChangeEvent:" + event));
        //
        Button button = new Button("获取值")
                .addClickListener(event -> {
                    log.info(" getFileList(): {}", upload.getFileList());
                });
        //
        add(upload, button);
    }
}
