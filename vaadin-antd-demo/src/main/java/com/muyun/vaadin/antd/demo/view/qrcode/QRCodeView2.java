package com.muyun.vaadin.antd.demo.view.qrcode;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.qrcode.QRCode;
import com.muyun.vaadin.antd.qrcode.enums.QRCodeErrorLevel;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.space.enums.SpaceAlign;
import com.vaadin.flow.router.Route;

/**
 * 带 Icon 的二维码。
 *
 * @author muyun
 */
@Route("demo/qrcode2")
@SuppressWarnings("java:S1199")
public class QRCodeView2 extends Space {

    public QRCodeView2() {
        QRCode qrCode = new QRCode()
                .setErrorLevel(QRCodeErrorLevel.H)
                .setValue("ant design for vaadin")
                .setIcon("https://gw.alipayobjects.com/zos/rmsportal/KDpgvguMpGfqaHPjicRK.svg");
        //
        add(qrCode);
        // Space容器
        setDirection(Direction.VERTICAL);
        setAlign(SpaceAlign.CENTER);
    }
}
