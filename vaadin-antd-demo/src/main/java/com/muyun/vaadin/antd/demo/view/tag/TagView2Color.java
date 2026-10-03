package com.muyun.vaadin.antd.demo.view.tag;

import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.tag.Tag;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 我们添加了多种预设色彩的标签样式，用作不同场景使用。如果预设值不能满足你的需求，可以设置为具体的色值。
 *
 * @author muyun
 */
@Route("demo/tag2")
public class TagView2Color extends Div {

    public static final String GAP_1 = "4px 0";

    public TagView2Color() {
        Divider divider = new Divider("Presets");
        //
        Flex flex1 = new Flex();
        flex1.setGap(GAP_1);
        {
            Tag tag1 = new Tag("magenta", "magenta");
            Tag tag2 = new Tag("red", "red");
            Tag tag3 = new Tag("volcano", "volcano");
            Tag tag4 = new Tag("orange", "orange");
            Tag tag5 = new Tag("gold", "gold");
            Tag tag6 = new Tag("lime", "lime");
            Tag tag7 = new Tag("green", "green");
            Tag tag8 = new Tag("cyan", "cyan");
            Tag tag9 = new Tag("blue", "blue");
            Tag tag10 = new Tag("geekblue", "geekblue");
            Tag tag11 = new Tag("purple", "purple");
            flex1.add(tag1, tag2, tag3, tag4, tag5, tag6, tag7, tag8, tag9, tag10, tag11);
        }
        Divider divider2 = new Divider("Custom");
        //
        Flex flex2 = new Flex();
        flex2.setGap(GAP_1);
        {
            Tag tag1 = new Tag("#f50", "#f50");
            Tag tag2 = new Tag("#2db7f5", "#2db7f5");
            Tag tag3 = new Tag("#87d068", "#87d068");
            Tag tag4 = new Tag("#108ee9", "#108ee9");
            flex2.add(tag1, tag2, tag3, tag4);
        }
        Divider divider3 = new Divider("状态:success、 processing、error、default、warning");
        //
        Flex flex3 = new Flex();
        flex3.setGap(GAP_1);
        {
            Tag tag1 = new Tag("success", "success");
            Tag tag2 = new Tag("processing", "processing");
            Tag tag3 = new Tag("error", "error");
            Tag tag4 = new Tag("default", "default");
            Tag tag5 = new Tag("warning", "warning");
            flex3.add(tag1, tag2, tag3, tag4, tag5);
        }
        //
        add(divider, flex1, divider2, flex2, divider3, flex3);
    }
}
