package com.muyun.vaadin.antd.upload;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * UploadDragger
 *
 * @author muyun
 **/
@JsModule("./antd/upload/upload-dragger.tsx")
@Tag("antd-upload-dragger")
public class UploadDragger extends BaseUpload<UploadDragger> {


    public UploadDragger() {
        super();
    }


    /**
     * @param height
     * @return
     */
    public UploadDragger setHeight(String height) {
        setState("height", height);
        return this;
    }


    /**
     *
     **/
    public String getHeight() {
        return getState("height", String.class);
    }


}