package com.muyun.vaadin.antd.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * TableScroll
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TableScroll {


    /**
     * number | true | string;
     */
    private Object x;


    /**
     * number | string;
     */
    private Object y;


    public TableScroll(Number y) {
        this.y = y;
    }

    public TableScroll() {
    }

}