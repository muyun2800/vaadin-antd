package com.muyun.vaadin.antd.demo.view.button;

import cn.hutool.core.thread.ThreadUtil;
import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.common.event.MouseClickEvent;
import com.muyun.vaadin.antd.icon.Icon;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import static com.muyun.vaadin.antd.icon.enums.IconName.POWEROFF_OUTLINED;

/**
 * 添加 loading 属性即可让按钮处于加载状态，loading.icon 可以自定义加载图标
 *
 * @author muyun
 */
@Route("demo/button6")
public class ButtonView6Loading extends Div {

    private static final String LOADING_TEXT = "loading";
    Button btn3;

    public ButtonView6Loading() {
        Button btn1 = new Button(LOADING_TEXT)
                .setType(ButtonType.PRIMARY)
                .setIcon(Icon.of(POWEROFF_OUTLINED))
                .setLoading(true);
        //
        Button btn2 = new Button()
                .setText(LOADING_TEXT)
                .setIcon(Icon.of(POWEROFF_OUTLINED).setSpin(true));
        //
        btn3 = new Button()
                .setIcon(Icon.of(POWEROFF_OUTLINED))
                .setText("Click me")
                .addClickListener(this::handleClickEvent);
        //
        add(btn1, btn2, btn3);
    }

    private void handleClickEvent(MouseClickEvent event) {
        btn3.setLoading(true);
        btn3.setText(LOADING_TEXT);
        UI ui = UI.getCurrent();
        ThreadUtil.execAsync(() -> {
            ThreadUtil.sleep(3000);
            // 这个要在springboot应用下，且 在入口程序添加 @Push 注解，否则无效
            ui.access(() -> {
                btn3.setLoading(false);
                btn3.setText("Done");

            });
        });
    }
}
