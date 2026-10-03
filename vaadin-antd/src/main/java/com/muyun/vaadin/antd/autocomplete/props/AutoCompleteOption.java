package com.muyun.vaadin.antd.autocomplete.props;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;


/**
 * TransferItem
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AutoCompleteOption<T> {

    String label;

    T value;

    List<AutoCompleteOption<T>> children;

//    public AutoCompleteOption() {
//    }

//    public AutoCompleteOption(String label, String value) {
//        this.label = label;
//        this.value = value;
//    }
//
//    public AutoCompleteOption(String labelValue) {
//        this.label = labelValue;
//        this.value = labelValue;
//    }

    /**
     * @param value
     * @param label
     * @param <T>
     * @return
     */
    public static <T> AutoCompleteOption<T> of(T value, String label) {
        return new AutoCompleteOption<T>().setLabel(label).setValue(value);
    }

}