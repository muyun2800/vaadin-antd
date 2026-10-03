package com.muyun.vaadin.antd.menu.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * MenuDividerType
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DividerMenuItem extends MenuItem {
    String type = "divider";

    /**
     * 是否虚线
     */
    Boolean dashed;


}