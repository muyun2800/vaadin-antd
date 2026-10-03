package com.muyun.vaadin.antd.form.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * FormCol
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FormCol {

    Integer span;


    Integer offset;

    public FormCol() {
    }

    public FormCol(int span) {
        this.span = span;
    }

}