package com.muyun.vaadin.antd.demo.view.tour;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.button.enums.ButtonType;
import com.muyun.vaadin.antd.divider.Divider;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.space.Space;
import com.muyun.vaadin.antd.tour.Tour;
import com.muyun.vaadin.antd.tour.props.TourStep;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 使用 mask={false} 可以将引导变为非模态，同时为了强调引导本身，建议与 type="primary" 组合使用。
 *
 * @author muyun
 */
@Route("demo/tour2")
@SuppressWarnings("java:S1199")
@Slf4j
public class TourView2 extends Div {

    Tour tour;

    public TourView2() {
        Button button1 = new Button("Begin Tour")
                .addClickListener(e -> {
                    tour.setOpen(true);
                });
        //
        Space space = new Space();
        {
            Button button2 = new Button("Upload");
            button2.setId("ref1");
            //
            Button button3 = new Button("Save", ButtonType.PRIMARY);
            button3.setId("ref2");
            //
            Button button4 = new Button("Other", Icon.of("EllipsisOutlined"));
            button4.setId("ref3");
            //
            space.add(button2, button3, button4);
        }
        //
        tour = new Tour()
                .setSteps(createSteps())
                .setMask(false)
                .setType("primary")
                .addCloseListener(event -> {
                    log.info("closeEvent: " + event);
                })
                .addChangeListener(event -> {
                    log.info("changeEvent: " + event);
                })
                .addFinishListener(event -> {
                    log.info("finishEvent: " + event);
                });
        //
        add(button1, new Divider(), space, tour);
        // 容器样式
        getStyle().setMarginLeft("100px").setMarginTop("100px");
    }


    /**
     * @return
     */
    private List<TourStep> createSteps() {
        TourStep step1 = new TourStep("Upload File", "Put your files here.");
        step1.setCover("""
                <img alt="tour.png" src="https://user-images.githubusercontent.com/5378891/197385811-55df8480-7ff4-44bd-9d43-a7dade598d70.png"  />
                 """);
        step1.setTarget("ref1");
        //
        TourStep step2 = new TourStep("Save", "description: 'Save your changes.");
        step2.setTarget("ref2");
        //
        TourStep step3 = new TourStep("Other Actions", "Click to see other actions.");
        step3.setTarget("ref3");
        return List.of(step1, step2, step3);
    }


}
