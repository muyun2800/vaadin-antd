package com.muyun.vaadin.antd.demo.view.typography;

import com.muyun.vaadin.antd.typography.Title;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * 展示不同级别的标题。
 *
 * @author muyun
 */
@Route("demo/typography2")
public class TypographyView2Title extends Div {
    public TypographyView2Title() {
        Title title1 = new Title("h1. Ant Design");
        //
        Title title2 = new Title("h2. Ant Design", 2);
        //
        Title title3 = new Title("h3. Ant Design", 3);
        //
        Title title4 = new Title("h4. Ant Design", 4);
        //
        Title title5 = new Title("h5. Ant Design", 5);

        add(title1, title2, title3, title4, title5);

    }
}
