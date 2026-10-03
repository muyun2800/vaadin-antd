package com.muyun.vaadin.antd.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * AlignType
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AlignType {

    /*
     * move point of source node to align with point of target node.
     * Such as ['tr','cc'], align top right point of source node with center point of target node.
     * Point can be 't'(top), 'b'(bottom), 'c'(center), 'l'(left), 'r'(right)
     * 示例: <code>new String[] {"tr", "cc"},或 new String[] {"tc", "bc"}<code>
     */
    List<Integer> points;


    /**
     * source node 指的是 弹出层？
     * offset source node by offset[0] in x and offset[1] in y.
     * If offset contains percentage string value, it is relative to sourceNode region.
     */
    List<Integer> offset;


    /**
     * target node本来指的是tooltips里面包含的子元素。在没有指定子元素的情况下，它的值为0,0
     * offset target node by offset[0] in x and offset[1] in y.
     * If targetOffset contains percentage string value, it is relative to targetNode region.
     */
    List<Integer> targetOffset;


    public AlignType(int targetOffsetX, int targetOffsetY) {
        this.targetOffset = List.of(targetOffsetX, targetOffsetY);
    }


}