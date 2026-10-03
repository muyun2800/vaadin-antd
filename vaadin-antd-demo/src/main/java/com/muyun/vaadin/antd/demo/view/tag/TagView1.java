package com.muyun.vaadin.antd.demo.view.tag;

import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.tag.Tag;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 基本标签的用法，可以通过设置 closeIcon 变为可关闭标签并自定义关闭按钮，设置为 true 时将使用默认关闭按钮。可关闭标签具有 onClose 事件。
 *
 * @author muyun
 */
@Route("demo/tag1")
public class TagView1 extends Div {

    public TagView1() {
        Tag tag1 = new Tag("Tag 1");
        //
        Tag tag2 = new Tag("Default Close Icon")
                .setDefaultCloseIconEnabled(true);
        //
        Tag tag3 = new Tag("自定义关闭按钮")
                .setCloseIcon(Icon.of("CloseCircleOutlined"));
        //
        add(tag1, tag2, tag3);
    }
}
