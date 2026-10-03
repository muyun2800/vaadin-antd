package com.muyun.vaadin.antd.demo.view.tabs;

import cn.hutool.core.util.RandomUtil;
import com.muyun.vaadin.antd.tabs.Tabs;
import com.muyun.vaadin.antd.tabs.enums.TabAction;
import com.muyun.vaadin.antd.tabs.enums.TabType;
import com.muyun.vaadin.antd.tabs.event.TabsEditEvent;
import com.muyun.vaadin.antd.tabs.props.TabItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import static com.muyun.vaadin.antd.demo.view.tabs.TabsUtils.getTabItems;

/**
 * 标签居中展示。
 *
 * @author muyun
 */
@Route("demo/tabs3")
@Slf4j
public class TabsView3Cose extends Div {
    Tabs tabs;

    public TabsView3Cose() {
        tabs = new Tabs()
                .setItems(getTabItems())
                .setActiveKey("2")
                .setType(TabType.EDITABLE_CARD)
                .addEditListener(this::handleEditEvent);
        add(tabs);
    }


    private void handleEditEvent(TabsEditEvent event) {
        log.info("EditEvent = " + event);
        // 添加tab
        if (event.getAction() == TabAction.ADD) {
            String key = RandomUtil.randomNumbers(4);
            TabItem tabItem1 = new TabItem(key, "Tab " + key);
            tabItem1.setChildren(new Div("Content of Tab " + key));
            tabs.addItem(tabItem1);
        }
        // 删除tab
        else if (event.getAction() == TabAction.REMOVE) {
            String targetKey = event.getTargetKey();
            tabs.removeItem(targetKey);
        }
    }

}
