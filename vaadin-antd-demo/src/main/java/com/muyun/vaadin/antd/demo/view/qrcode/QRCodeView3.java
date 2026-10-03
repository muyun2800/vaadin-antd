package com.muyun.vaadin.antd.demo.view.qrcode;

import cn.hutool.core.util.IdUtil;
import com.muyun.vaadin.antd.flex.Flex;
import com.muyun.vaadin.antd.qrcode.QRCode;
import com.muyun.vaadin.antd.qrcode.enums.QRCodeStatus;
import com.muyun.vaadin.antd.qrcode.event.QRCodeRefreshEvent;
import com.vaadin.flow.router.Route;

/**
 * 可以通过 status 的值控制二维码的状态，提供了 active、expired、loading、scanned 四个值。
 *
 * @author muyun
 */
@Route("demo/qrcode3")
@SuppressWarnings("java:S1199")
public class QRCodeView3 extends Flex {
    QRCode qrCode2;

    public QRCodeView3() {
        QRCode qrCode1 = new QRCode()
                .setValue("ant design for vaadin 1")
                .setStatus(QRCodeStatus.LOADING);
        //
        qrCode2 = new QRCode()
                .setValue("ant design for vaadin 2")
                .setStatus(QRCodeStatus.EXPIRED)
                .addRefreshListener(this::handleRefreshEvent1);
        //
        QRCode qrCode3 = new QRCode()
                .setValue("ant design for vaadin 3")
                .setStatus(QRCodeStatus.SCANNED);
        //
        add(qrCode1, qrCode2, qrCode3);
        // Flex容器
        setGap("middle");
        setWrap(true);
    }

    void handleRefreshEvent1(QRCodeRefreshEvent event) {
        // 设置新值
        String newValue = IdUtil.fastSimpleUUID();
        qrCode2.setValue(newValue);
        qrCode2.setStatus(QRCodeStatus.ACTIVE);
    }
}
