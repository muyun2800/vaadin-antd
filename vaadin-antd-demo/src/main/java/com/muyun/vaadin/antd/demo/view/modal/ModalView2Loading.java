package com.muyun.vaadin.antd.demo.view.modal;

import cn.hutool.core.thread.ThreadUtil;
import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.common.event.MouseClickEvent;
import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;

/**
 * 设置对话框加载状态。
 *
 * @author muyun
 **/
@Route("demo/modal2")
public class ModalView2Loading extends Div {
    Modal modal;

    public ModalView2Loading() {
        modal = new Modal()
                .setTitle("Loading  Modal")
                .setLoading(true)
                .add(new Paragraph("Some contents 1..."),
                        new Paragraph("Some contents 2..."),
                        new Paragraph("Some contents 3..."));
        //
        Button button1 = new Button("Open Modal")
                .addClickListener(this::handleClickEvent1);
        //
        add(modal, button1);

    }

    void handleClickEvent1(MouseClickEvent event) {
        modal.setOpen(true);
        UI ui = UI.getCurrent();
        ThreadUtil.execAsync(() -> {
            ThreadUtil.sleep(3000);
            ui.access(() -> {
                modal.setLoading(false);
            });
        });
    }
}
