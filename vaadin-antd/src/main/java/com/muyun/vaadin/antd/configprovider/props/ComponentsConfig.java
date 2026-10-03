package com.muyun.vaadin.antd.configprovider.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashMap;

/**
 * ComponentsConfig
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ComponentsConfig extends HashMap<String, HashMap<String, Object>> {


    public static final String BUTTON = "Button";
    public static final String ALGORITHM = "algorithm";


    @Override
    public HashMap<String, Object> put(String key, HashMap<String, Object> value) {
        return super.put(key, value);
    }


}