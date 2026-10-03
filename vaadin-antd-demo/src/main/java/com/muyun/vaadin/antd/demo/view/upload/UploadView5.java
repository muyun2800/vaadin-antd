package com.muyun.vaadin.antd.demo.view.upload;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.upload.UploadDragger;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/upload5")
@SuppressWarnings("java:S1199")
@Slf4j
public class UploadView5 extends Div {

    public UploadView5() {
        UploadDragger uploadDragger = new UploadDragger()
                .setName("file")
                .setAction("/api/upload")
                .setHeaders(Map.of("authorization", "Bearer sk-xxx"))
                //  .setPreviewFile(true)
                .add(createChildren())
                .addChangeListener(event -> log.info("ChangeEvent:" + event));
        //
        Button button = new Button("获取值")
                .addClickListener(event -> {
                    log.info(" getFileList(): {}", uploadDragger.getFileList());
                });
        //
        add(uploadDragger, button);
    }


    /**
     * @return
     */
    private List<Component> createChildren() {
        //
        Paragraph p1 = new Paragraph();
        p1.addClassName("ant-upload-drag-icon");
        p1.add(Icon.of(IconName.INBOX_OUTLINED));
        //
        Paragraph p2 = new Paragraph();
        p2.addClassName("ant-upload-text");
        p2.add("单击或拖动文件到此区域进行上传");
        //
        Paragraph p3 = new Paragraph();
        p3.addClassName("ant-upload-hint");
        p3.add("支持单次或批量上传");
        //
        return List.of(p1, p2, p3);
    }
}
