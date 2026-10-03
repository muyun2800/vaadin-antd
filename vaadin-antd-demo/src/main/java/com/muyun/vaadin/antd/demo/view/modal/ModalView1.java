package com.muyun.vaadin.antd.demo.view.modal;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.modal.Modal;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * ModalView1
 *
 * @author muyun
 **/
@Route("demo/modal1")
@Slf4j
public class ModalView1 extends Div {
    Modal modal;

    public ModalView1() {
        modal = new Modal()
                .setTitle("Basic Modal")
                .add(new Paragraph("Some contents 1..."),
                        new Paragraph("Some contents 2..."),
                        new Paragraph("Some contents 3..."))
                .addCancelListener(e -> {
                    log.info("CancelEvent = " + e);
                    modal.setOpen(false);
                })
                .addOkListener(e -> {
                    log.info("OkEvent = " + e);
                    modal.setOpen(false);
                })
                .addAfterCloseListener(e -> {
                    log.info("AfterCloseEvent = " + e);
                })
                .addAfterOpenChangeListener(e -> {
                    log.info("AfterOpenChangeEvent = " + e);
                });

        //
        Button button1 = new Button("Open Modal")
                .addClickListener(e -> {
                    modal.setOpen(true);
                });
        //
        add(modal, button1);

    }
}
