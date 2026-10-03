package com.muyun.vaadin.antd.demo.view.progress;

import com.muyun.vaadin.antd.progress.Progress;
import com.muyun.vaadin.antd.progress.enums.ProgressType;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 通过设置 type=dashboard，可以很方便地实现仪表盘样式的进度条。若想要修改缺口的角度，可以设置 gapDegree 为你想要的值。。
 *
 * @author muyun
 */
@Route("demo/progress4")
public class ProgressView4Dashboard extends Div {

    public ProgressView4Dashboard() {
        Progress progress1 = new Progress()
                .setType(ProgressType.DASHBOARD)
                .setPercent(35);
        //
        Progress progress2 = new Progress()
                .setType(ProgressType.DASHBOARD)
                .setPercent(75)
                .setGapDegree(30);
        //
        add(progress1, progress2);
    }
}
