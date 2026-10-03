package com.muyun.vaadin.antd.demo.view.progress;

import com.muyun.vaadin.antd.progress.Progress;
import com.muyun.vaadin.antd.progress.enums.ProgressStatus;
import com.muyun.vaadin.antd.progress.enums.ProgressType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 圈形的进度。
 *
 * @author muyun
 */
@Route("demo/progress2")
public class ProgressView2Circle extends Div {

    public ProgressView2Circle() {
        Progress progress1 = new Progress()
                .setType(ProgressType.CIRCLE)
                .setPercent(75);
        //
        Progress progress2 = new Progress()
                .setType(ProgressType.CIRCLE)
                .setPercent(70)
                .setStatus(ProgressStatus.EXCEPTION);
        //
        Progress progress3 = new Progress()
                .setType(ProgressType.CIRCLE)
                .setPercent(100);
        //
        add(progress1, progress2, progress3);

    }
}
