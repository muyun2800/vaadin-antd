package com.muyun.vaadin.antd.demo.view.carousel;

import com.muyun.vaadin.antd.carousel.Carousel;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/carousel1")
@SuppressWarnings("java:S1199")
public class CarouselView1 extends Div {

    public CarouselView1() {
        Carousel carousel = new Carousel()
                .setAutoplay(true)
                .setArrows(true);
        {
            Div div1 = createDiv("1");
            Div div2 = createDiv("2");
            Div div3 = createDiv("3");
            Div div4 = createDiv("4");
            //
            carousel.add(div1, div2, div3, div4);
        }
        //
        add(carousel);
    }


    /**
     * @param text
     * @return
     */
    Div createDiv(String text) {
        Div div = new Div(text);
        div.getStyle().set("margin", "0")
           .set("height", "160px")
           .set("color", "#fff")
           .set("line-height", "160px")
           .set("text-align", "center")
           .set("background", "#364d79");
        return div;
    }

}
