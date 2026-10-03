package com.muyun.vaadin.antd.demo.view.tag;

import com.muyun.vaadin.antd.tag.Tag;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * @author muyun
 */
@Route("demo/tag4")
@Slf4j
public class TagView4Event extends Div {

    public TagView4Event() {
        Tag tag1 = new Tag("自定义关闭按钮")
                .setDefaultCloseIconEnabled(true)
                .addCloseListener(event -> {
                    log.info("event = " + event);
                });
        //
        add(tag1);
    }
}
