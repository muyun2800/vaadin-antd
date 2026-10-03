package com.muyun.vaadin.antd.demo.view.skeleton;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.skeleton.Skeleton;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.Route;

/**
 * 包含子组件
 *
 * @author muyun
 */
@Route("demo/skeleton1")
@SuppressWarnings("java:S1199")
public class SkeletonView1 extends Div {

    public SkeletonView1() {
        Skeleton skeleton = new Skeleton()
                .setLoading(false)
                .add(new H4("Ant Design, a design language"),
                        new Paragraph("""
                                We supply a series of design principles, practical patterns and high quality design 
                                resources (Sketch and Axure), to help people create their product prototypes beautifully 
                                and efficiently.
                                """),
                        new Paragraph("""
                                We supply a series of design principles, practical patterns and high quality design 
                                resources (Sketch and Axure), to help people create their product prototypes beautifully 
                                and efficiently.""")
                );
        //
        Button butto1 = new Button("Active")
                .addClickListener(e -> skeleton.setLoading(true));
        Button button2 = new Button("inactive")
                .addClickListener(e -> skeleton.setLoading(false));
        //
        add(skeleton, butto1, button2);

    }
}
