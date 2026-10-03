package com.muyun.vaadin.antd.demo.view.qrcode;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.qrcode.QRCode;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.space.enums.SpaceAlign;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/qrcode4")
@SuppressWarnings("java:S1199")
public class QRCodeView4 extends Space {


    public QRCodeView4() {
        QRCode qrCode = new QRCode()
                .setValue("ant design for vaadin")
                .setColor("#a3be8c")
                .setBgColor("#e5e9f0");
        //
        add(qrCode);
        // Space容器
        setDirection(Direction.VERTICAL);
        setAlign(SpaceAlign.CENTER);
    }
}
