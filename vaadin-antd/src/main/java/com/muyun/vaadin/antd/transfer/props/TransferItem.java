package com.muyun.vaadin.antd.transfer.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * TransferItem
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransferItem {

    String key;

    String title;

    String description;


    Boolean disabled;


    public TransferItem(String key, String title, String description) {
        this.key = key;
        this.title = title;
        this.description = String.valueOf(description);
    }

    public TransferItem(String key, String title) {
        this.key = key;
        this.title = title;
    }

    public TransferItem() {
    }
}