package com.muyun.vaadin.antd.grid.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * Gutter
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RowGutter {


    int xs;

    int sm;

    int md;

    int lg;

    public RowGutter() {

    }


    public RowGutter(int xs, int sm, int md, int lg) {
        this.xs = xs;
        this.sm = sm;
        this.md = md;
        this.lg = lg;
    }

}