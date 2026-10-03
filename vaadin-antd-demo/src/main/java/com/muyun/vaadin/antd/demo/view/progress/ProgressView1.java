package com.muyun.vaadin.antd.demo.view.progress;

import com.muyun.vaadin.antd.progress.Progress;
import com.muyun.vaadin.antd.progress.enums.ProgressStatus;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 标准的进度条。
 *
 * @author muyun
 */
@Route("demo/progress1")
public class ProgressView1 extends Div {

    public ProgressView1() {
        Progress progress1 = new Progress()
                .setPercent(30);
        //
        Progress progress2 = new Progress()
                .setPercent(50)
                .setStatus(ProgressStatus.ACTIVE);
        //
        Progress progress3 = new Progress()
                .setPercent(70)
                .setStatus(ProgressStatus.EXCEPTION);
        //
        Progress progress4 = new Progress()
                .setPercent(100);
        //
        Progress progress5 = new Progress()
                .setPercent(50)
                .setShowInfo(false);
        //
        add(progress1, progress2, progress3, progress4, progress5);
    }
}
