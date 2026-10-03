package com.muyun.vaadin.antd.demo.view.popconfirm;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.enums.TriggerAction;
import com.muyun.vaadin.antd.popconfirm.Popconfirm;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 最简单的用法，支持确认标题和描述。
 *
 * @author muyun
 */
@Route("demo/popconfirm1")
@Slf4j
public class PopconfirmView1 extends Div {

    public PopconfirmView1() {
        Popconfirm popconfirm = new Popconfirm()
                .setTrigger(TriggerAction.CLICK)
                .setTitle("Delete the task")
                .setDescription("Are you sure t delete this task?")
                .setOkText("Yes")
                .setCancelText("No")
                .addCancelListener(event -> log.info("CancelEvent = " + event))
                .addConfirmListener(event -> log.info("ConfirmEvent = " + event))
                .addOpenChangeListener(event -> log.info("OpenChange = " + event))
                .addPopupClickListener(event -> log.info("PopupChange = " + event))
                .add(new Button("Delete"));
        //
        // Button button1 = new Button("Delete")
        //    .addClickListener(e -> popconfirm.setOpen(true));
        //
        add(popconfirm);
    }
}
