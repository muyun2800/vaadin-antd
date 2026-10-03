package com.muyun.vaadin.antd.common;

import cn.hutool.core.text.CharSequenceUtil;
import com.muyun.vaadin.antd.common.enums.css.*;

import java.util.HashMap;
import java.util.List;

import static com.vaadin.flow.dom.ElementConstants.*;


/**
 * 对应react的 CSSProperties
 *
 * @author muyun
 **/
public class ReactStyle extends HashMap<String, Object> {


    /**
     * @param key   小写的 key，比如 background-color
     * @param value
     * @return
     */
    public static ReactStyle of(String key, Object value) {
        ReactStyle reactStyle = new ReactStyle();
        reactStyle.put(key, value);
        return reactStyle;
    }


    /**
     * todo 示例
     *
     * @param multipleLineStyle
     * @return
     */
    public static ReactStyle of(String multipleLineStyle) {
        // 移除 符号 <code> { } <code>
        String cssStr = multipleLineStyle.replace("{", "").replace("}", "");
        ReactStyle reactStyle = new ReactStyle();
        List<String> lines = CharSequenceUtil.splitTrim(cssStr, ";");
        for (String line : lines) {
            List<String> keyValue = CharSequenceUtil.splitTrim(line, ":");
            if (keyValue != null && keyValue.size() == 2) {
                reactStyle.put(keyValue.get(0), keyValue.get(1));
            }
        }
        return reactStyle;
    }

    /**
     * @param key
     * @param value
     * @return
     */
    public ReactStyle set(String key, Object value) {
        this.put(key, value);
        return this;
    }

    /**
     * @param key
     * @param value value to be associated with the specified key
     * @return
     */
    @Override
    public Object put(String key, Object value) {
        // 由于 tsx侧的 key是驼峰命名，所以这里需要做一下转换
        String newKey = CharSequenceUtil.toCamelCase(key, '-');
        return super.put(newKey, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setBackground(String value) {
        return set(STYLE_BACKGROUND, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBackgroundColor(String value) {
        return set(STYLE_BACKGROUND_COLOR, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBorder(String value) {
        return set(STYLE_BORDER, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBorderLeft(String value) {
        return set(STYLE_BORDER_LEFT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBorderRight(String value) {
        return set(STYLE_BORDER_RIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBorderTop(String value) {
        return set(STYLE_BORDER_TOP, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBorderBottom(String value) {
        return set(STYLE_BORDER_BOTTOM, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBorderRadius(String value) {
        return set(STYLE_BORDER_RADIUS, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setBoxSizing(BoxSizing value) {
        return set(STYLE_BOX_SIZING, value.getValue());
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBoxShadow(String value) {
        return set(STYLE_BOX_SHADOW, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setClear(Clear value) {
        return set(STYLE_CLEAR, value.getValue());
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setCursor(String value) {
        return set(STYLE_CURSOR, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setColor(String value) {
        return set(STYLE_COLOR, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setFloat(String value) {
        return set(STYLE_FLOAT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setFont(String value) {
        return set(STYLE_FONT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setHeight(String value) {
        return set(STYLE_HEIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMinHeight(String value) {
        return set(STYLE_MIN_HEIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMaxHeight(String value) {
        return set(STYLE_MAX_HEIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMargin(String value) {
        return set(STYLE_MARGIN, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMarginLeft(String value) {
        return set(STYLE_MARGIN_LEFT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMarginRight(String value) {
        return set(STYLE_MARGIN_RIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMarginTop(String value) {
        return set(STYLE_MARGIN_TOP, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMarginBottom(String value) {
        return set(STYLE_MARGIN_BOTTOM, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMarginInlineStart(String value) {
        return set(STYLE_MARGIN_INLINE_START, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMarginInlineEnd(String value) {
        return set(STYLE_MARGIN_INLINE_END, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setOutline(String value) {
        return set(STYLE_OUTLINE, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setOpacity(String value) {
        return set(STYLE_OPACITY, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setOverflow(Overflow value) {
        return set(STYLE_OVERFLOW, value.getValue());
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setPadding(String value) {
        return set(STYLE_PADDING, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setPaddingLeft(String value) {
        return set(STYLE_PADDING_LEFT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setPaddingRight(String value) {
        return set(STYLE_PADDING_RIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setPaddingTop(String value) {
        return set(STYLE_PADDING_TOP, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setPaddingBottom(String value) {
        return set(STYLE_PADDING_BOTTOM, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setPosition(Position value) {
        return set(STYLE_POSITION, value.getValue());
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setScale(String value) {
        return set(STYLE_SCALE, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setTextAlign(TextAlign value) {
        return set(STYLE_TEXT_ALIGN, value.getValue());
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setTextDecoration(String value) {
        return set(STYLE_TEXT_DECORATION, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setTransform(String value) {
        return set(STYLE_TRANSFORM, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setTransformOrigin(String value) {
        return set(STYLE_TRANSFORM_ORIGIN, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setTransition(String value) {
        return set(STYLE_TRANSITION, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setVisibility(Visibility value) {
        return set(STYLE_VISIBILITY, value.getValue());
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setWidth(String value) {
        return set(STYLE_WIDTH, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMinWidth(String value) {
        return set(STYLE_MIN_WIDTH, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setMaxWidth(String value) {
        return set(STYLE_MAX_WIDTH, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setWhiteSpace(WhiteSpace value) {
        return set(STYLE_WHITE_SPACE, value.getValue());
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setLeft(String value) {
        return set(STYLE_LEFT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setRight(String value) {
        return set(STYLE_RIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setTop(String value) {
        return set(STYLE_TOP, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setBottom(String value) {
        return set(STYLE_BOTTOM, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setZIndex(Integer value) {
        return set(STYLE_Z_INDEX, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setFontWeight(Integer value) {
        return set(STYLE_FONT_WEIGHT, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setFontWeight(FontWeight value) {
        return set(STYLE_FONT_WEIGHT, value.getValue());
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setFontSize(String value) {
        return set(STYLE_FONT_SIZE, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setLineHeight(String value) {
        return set(STYLE_LINE_HEIGHT, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setAlignItems(AlignItems value) {
        return set(STYLE_ALIGN_ITEMS, value.getValue());
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setAlignSelf(AlignSelf value) {
        return set(STYLE_ALIGN_SELF, value.getValue());
    }


//    /**
//     * @param value
//     * @return
//     */
//    public ReactStyle setDisplay(String value) {
//        return set("display", value);
//    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setDisplay(Display value) {
        return set("display", value.getValue());
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setFlexGrow(String value) {
        return set(STYLE_FLEX_GROW, value);
    }

    /**
     * @param value
     * @return
     */
    public ReactStyle setFlexShrink(String value) {
        return set(STYLE_FLEX_SHRINK, value);
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setJustifyContent(JustifyContent value) {
        return set(STYLE_JUSTIFY_CONTENT, value.getValue());
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setFlexDirection(FlexDirection value) {
        return set(STYLE_FLEX_DIRECTION, value.getValue());
    }


    /**
     * @param value
     * @return
     */
    public ReactStyle setFlexBasis(FlexBasis value) {
        return set(STYLE_FLEX_BASIS, value.getValue());
    }


}