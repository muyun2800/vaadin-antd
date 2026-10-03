package com.muyun.vaadin.antd.demo.view.typography;

import com.muyun.vaadin.antd.typography.Paragraph;
import com.muyun.vaadin.antd.typography.Text;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

/**
 * 展示不同级别的标题。
 *
 * @author muyun
 */
@Route("demo/typography4")
@Slf4j
public class TypographyView4Paragraph extends Div {
    public TypographyView4Paragraph() {

        Paragraph p1 = new Paragraph()
                .add("In the process of internal desktop applications development, many different design specs and\n" +
                     "      implementations would be involved, which might cause designers and developers difficulties and\n" +
                     "      duplication and reduce the efficiency of development.")
                .add("After massive project practice and summaries, Ant Design, a design language for background\n" +
                     "      applications, is refined by Ant UED Team, which aims to uniform the user experiences and\n" +
                     "      optimize the design in terms of flexibility, efficiency, and consistency. ")


                .addClickListener(event -> {
                    log.info("event = " + event);
                });

        Paragraph p2 = new Paragraph()
                .add(new Text().setText("In the process of internal desktop applications development, many different design specs and\n" +
                                        "      implementations would be involved, which might cause designers and developers difficulties and\n" +
                                        "      duplication and reduce the efficiency of development.").setStrong(true));

        add(p1, p2);

    }
}
