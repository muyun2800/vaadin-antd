package com.muyun.vaadin.antd.demo.view.tag;

import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.tag.Tag;
import com.vaadin.flow.router.Route;

/**
 * 添加图标
 *
 * @author muyun
 */
@Route("demo/tag3")
public class TagView3Icon extends Flex {

    public TagView3Icon() {
        Tag tag1 = new Tag("success", "success")
                .setIcon(Icon.of("CheckCircleOutlined"));
        Tag tag2 = new Tag("processing", "processing")
                .setIcon(Icon.of("SyncOutlined")
                             .setSpin(true));
        Tag tag3 = new Tag("error", "error")
                .setIcon(Icon.of("CloseCircleOutlined"));
        Tag tag4 = new Tag("default", "default")
                .setIcon(Icon.of("ExclamationCircleOutlined"));
        Tag tag5 = new Tag("warning", "warning")
                .setIcon(Icon.of("ClockCircleOutlined"));
        //
        add(tag1, tag2, tag3, tag4, tag5);
        // Flex容器
        setGap("4px 0");
    }
}
