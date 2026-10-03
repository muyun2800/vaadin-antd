package com.muyun.vaadin.antd.upload;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * Upload
 *
 * @author muyun
 **/
@JsModule("./antd/upload/upload.tsx")
@Tag("antd-upload")
public class Upload extends BaseUpload<Upload> {

    public Upload() {
        super();
    }

}