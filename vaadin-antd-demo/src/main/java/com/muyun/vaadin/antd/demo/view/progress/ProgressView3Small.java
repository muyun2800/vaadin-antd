package com.muyun.vaadin.antd.demo.view.progress;

import com.muyun.vaadin.antd.progress.Progress;
import com.muyun.vaadin.antd.progress.enums.ProgressSize;
import com.muyun.vaadin.antd.progress.enums.ProgressStatus;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 小型进度条 适合放在较狭窄的区域内。
 *
 * @author muyun
 */
@Route("demo/progress3")
public class ProgressView3Small extends Div {


    public ProgressView3Small() {
        //
        Progress progress1 = new Progress()
                .setPercent(30)
                .setSize(ProgressSize.SMALL);
        //
        Progress progress2 = new Progress()
                .setPercent(50)
                .setSize(ProgressSize.SMALL)
                .setStatus(ProgressStatus.ACTIVE);
        //
        Progress progress3 = new Progress()
                .setPercent(70)
                .setSize(ProgressSize.SMALL)
                .setStatus(ProgressStatus.EXCEPTION);
        //
        Progress progress4 = new Progress()
                .setPercent(100)
                .setSize(ProgressSize.SMALL);
        //
        add(progress1, progress2, progress3, progress4);
        // 容器样式
        getStyle().setWidth("180px");

    }
}
