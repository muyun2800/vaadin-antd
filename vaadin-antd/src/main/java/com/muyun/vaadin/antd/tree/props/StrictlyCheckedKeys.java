package com.muyun.vaadin.antd.tree.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;


/**
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StrictlyCheckedKeys<T> {


    List<T> checked;

    List<T> halfChecked;


}