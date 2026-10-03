package com.muyun.vaadin.antd.common.util;

import cn.hutool.core.thread.ThreadUtil;
import com.vaadin.flow.component.UI;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * VaadinUtils
 *
 * @author muyun
 **/
public class VaadinUtils {

    // 创建自定义线程池
    static ThreadPoolExecutor customExecutor = new ThreadPoolExecutor(
            20,                    // 核心线程数 = 20
            Integer.MAX_VALUE,                // 最大线程数（无上限）
            60L, TimeUnit.SECONDS,            // 空闲线程存活时间 60 秒
            new SynchronousQueue<>(),         // 不存储任务，直接交给线程执行
            ThreadUtil.newNamedThreadFactory("vaadin-antd-", false)
    );


    private VaadinUtils() {

    }

    public static void consoleLog(String message) {
        // 在Java中，可以使用UI.getCurrent().getPage().executeJs()方法来调用JavaScript代码，并传递参数。
        // 例如，要向控制台打印一个动态消息，可以使用以下代码：
        UI.getCurrent().getPage().executeJs("console.log($0)", message);
    }

    /**
     * @param url
     */
    public static void openNewPage(String url) {
        UI.getCurrent().getPage().open(url, "_blank");
    }


    /**
     * 延迟执行， 通过用于延迟修改界面内容
     *
     * @param delayMillis
     * @param runnable
     */
    public static void updateUiWithDelay(int delayMillis, Runnable runnable) {
        // 延迟设置内容。
        UI ui = UI.getCurrent();
        customExecutor.execute(() -> {
            ThreadUtil.sleep(delayMillis);
            ui.access(runnable::run);
        });
    }


}