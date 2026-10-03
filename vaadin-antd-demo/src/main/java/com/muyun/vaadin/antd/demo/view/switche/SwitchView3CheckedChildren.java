package com.muyun.vaadin.antd.demo.view.switche;

import com.muyun.vaadin.antd.common.enums.Direction;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.switche.Switch;
import com.vaadin.flow.router.Route;

/**
 * 带有文字和图标。
 *
 * @author muyun
 */
@Route("demo/switch3")
public class SwitchView3CheckedChildren extends Space {

    public SwitchView3CheckedChildren() {
        Switch switch1 = new Switch()
                .setCheckedChildren("开启")
                .setUnCheckedChildren("关闭");
        //
        Switch switch2 = new Switch()
                .setCheckedChildren("1")
                .setUnCheckedChildren("0");
        //
        Switch switch3 = new Switch()
                .setCheckedChildren(new Icon("CheckOutlined"))
                .setUnCheckedChildren(new Icon("CloseOutlined"));
        //
        add(switch1, switch2, switch3);
        // Space容器
        setDirection(Direction.VERTICAL);
    }
}
