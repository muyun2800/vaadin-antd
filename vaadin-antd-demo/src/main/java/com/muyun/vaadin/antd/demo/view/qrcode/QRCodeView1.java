package com.muyun.vaadin.antd.demo.view.qrcode;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.qrcode.QRCode;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.space.enums.SpaceAlign;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/qrcode1")
@SuppressWarnings("java:S1199")
public class QRCodeView1 extends Space {


    public QRCodeView1() {
        QRCode qrCode = new QRCode()
                .setValue("ant design for vaadin");
        //
        add(qrCode);
        // Space容器
        setDirection(Direction.VERTICAL);
        setAlign(SpaceAlign.CENTER);
    }
}
