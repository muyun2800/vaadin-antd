package com.muyun.vaadin.antd.layout.pro;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * FooterLink
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FooterLink {

    String title;

    String href;

    boolean blankTarget;


}