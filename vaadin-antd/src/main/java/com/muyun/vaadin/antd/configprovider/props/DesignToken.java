package com.muyun.vaadin.antd.configprovider.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * AliasToken
 *
 * @author muyun
 **/
@Data
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DesignToken {


    // ****************************************** SeedToken 相关 ********************************************************

    /**
     * 品牌主色
     * 品牌色是体现产品特性和传播理念最直观的视觉元素之一。
     * 在你完成品牌主色的选取之后，我们会自动帮你生成一套完整的色板，并赋予它们有效的设计语义
     */
    private String colorPrimary;

    /**
     * 成功色
     * 用于表示操作成功的 Token 序列，如 Result、Progress 等组件会使用该组梯度变量。
     */
    private String colorSuccess;

    /**
     * 警戒色
     * 用于表示操作警告的 Token 序列，如 Notification、 Alert等警告类组件或 Input 输入类等组件会使用该组梯度变量。
     */
    private String colorWarning;

    /**
     * 错误色
     * 用于表示操作失败的 Token 序列，如失败按钮、错误状态提示（Result）组件等。
     */
    private String colorError;

    /**
     * 信息色
     * 用于表示操作信息的 Token 序列，如 Alert 、Tag、 Progress 等组件都有用到该组梯度变量。
     */
    private String colorInfo;

    /**
     * 基础文本色
     * 用于派生文本色梯度的基础变量，v5 中我们添加了一层文本色的派生算法可以产出梯度明确的文本色的梯度变量。
     * 但请不要在代码中直接使用该 Seed Token ！
     */
    private String colorTextBase;

    /**
     * 基础背景色
     * 用于派生背景色梯度的基础变量，v5 中我们添加了一层背景色的派生算法可以产出梯度明确的背景色的梯度变量。
     * 但请不要在代码中直接使用该 Seed Token ！
     */
    private String colorBgBase;

    /**
     * 超链接颜色
     * 控制超链接的颜色。
     */
    private String colorLink;

    /**
     * 字体
     * Ant Design 的字体家族中优先使用系统默认的界面字体，同时提供了一套利于屏显的备用字体库，
     * 来维护在不同平台以及浏览器的显示下，字体始终保持良好的易读性和可读性，体现了友好、稳定和专业的特性。
     */
    private String fontFamily;

    /**
     * 代码字体
     * 代码字体，用于 Typography 内的 code、pre 和 kbd 类型的元素
     */
    private String fontFamilyCode;

    /**
     * 默认字号
     * 设计系统中使用最广泛的字体大小，文本梯度也将基于该字号进行派生。
     * 默认值: 14
     */
    private Integer fontSize;

    /**
     * 基础线宽
     * 用于控制组件边框、分割线等的宽度
     */
    private Integer lineWidth;

    /**
     * 线条样式
     * 用于控制组件边框、分割线等的样式，默认是实线
     */
    private String lineType;

    /**
     * 基础圆角
     * 基础组件的圆角大小，例如按钮、输入框、卡片等
     */
    private Integer borderRadius;

    /**
     * 尺寸变化单位
     * 用于控制组件尺寸的变化单位，在 Ant Design 中我们的基础单位为 4 ，便于更加细致地控制尺寸梯度
     * 默认值: 4
     */
    private Integer sizeUnit;

    /**
     * 尺寸步长
     * 用于控制组件尺寸的基础步长，尺寸步长结合尺寸变化单位，就可以派生各种尺寸梯度。
     * 通过调整步长即可得到不同的布局模式，例如 V5 紧凑模式下的尺寸步长为 2
     * 默认值: 4
     */
    private Integer sizeStep;

    /**
     * 组件箭头尺寸
     * 组件箭头的尺寸
     */
    private Integer sizePopupArrow;

    /**
     * 基础高度
     * Ant Design 中按钮和输入框等基础控件的高度
     * 默认值: 32
     */
    private Integer controlHeight;

    /**
     * 基础 zIndex
     * 所有组件的基础 Z 轴值，用于一些悬浮类的组件的可以基于该值 Z 轴控制层级，例如 BackTop、 Affix 等
     * 默认值: 0
     */
    private Integer zIndexBase;

    /**
     * 浮层基础 zIndex
     * 浮层类组件的基础 Z 轴值，用于一些悬浮类的组件的可以基于该值 Z 轴控制层级，例如 FloatButton、 Affix、Modal 等
     * 默认值: 1000
     */
    private Integer zIndexPopupBase;

    /**
     * 图片不透明度
     * 控制图片不透明度
     */
    private Double opacityImage;

    /**
     * 动画时长变化单位
     * 用于控制动画时长的变化单位
     * 默认值: 100ms (数值上为100)
     */
    private Integer motionUnit;

    /**
     * 动画基础时长
     */
    private Integer motionBase;

    /**
     * 预设动效曲率
     */
    private String motionEaseOutCirc;

    /**
     * 预设动效曲率
     */
    private String motionEaseInOutCirc;

    /**
     * 预设动效曲率
     */
    private String motionEaseInOut;

    /**
     * 预设动效曲率
     */
    private String motionEaseOutBack;

    /**
     * 预设动效曲率
     */
    private String motionEaseInBack;

    /**
     * 预设动效曲率
     */
    private String motionEaseInQuint;

    /**
     * 预设动效曲率
     */
    private String motionEaseOutQuint;

    /**
     * 预设动效曲率
     */
    private String motionEaseOut;

    /**
     * 线框风格
     * 用于将组件的视觉效果变为线框化，如果需要使用 V4 的效果，需要开启配置项
     * 默认值: false
     */
    private Boolean wireframe;

    /**
     * 动画风格
     * 用于配置动画效果，为 false 时则关闭动画
     * 默认值: true
     */
    private Boolean motion;


    // ****************************************** SizeMapToken 相关 *****************************************************


    /**
     * XXL
     * 默认值: 48
     */
    private Integer sizeXXL;

    /**
     * XL
     * 默认值: 32
     */
    private Integer sizeXL;

    /**
     * LG
     * 默认值: 24
     */
    private Integer sizeLG;

    /**
     * MD
     * 默认值: 20
     */
    private Integer sizeMD;

    /**
     * Same as size by default, but could be larger in compact mode
     * 未提供默认值
     */
    private Integer sizeMS;

    /**
     * 默认尺寸
     * 默认值: 16
     */
    private Integer size;

    /**
     * SM
     * 默认值: 12
     */
    private Integer sizeSM;

    /**
     * XS
     * 默认值: 8
     */
    private Integer sizeXS;

    /**
     * XXS
     * 默认值: 4
     */
    private Integer sizeXXS;

    // ****************************************** ControlHeightToken 相关 ***********************************************

    /**
     * 更小的组件高度 (XS)
     * 用于更小尺寸的控件，如多选下拉框内部选择项
     */
    private Integer controlHeightXS;

    /**
     * 较小的组件高度 (SM)
     * 用于较小尺寸的控件
     */
    private Integer controlHeightSM;

    /**
     * 较高的组件高度 (LG)
     * 用于较大尺寸的控件
     */
    private Integer controlHeightLG;


    // ******************************************** StyleMapToken 相关 **************************************************


    /**
     * 线宽（加粗）
     * 描边类组件的默认线宽，如 Button、Input、Select 等输入类控件。
     * 默认值: 1
     */
    private Integer lineWidthBold;

    /**
     * XS号圆角
     * XS号圆角，用于组件中的一些小圆角，如 Segmented、Arrow 等一些内部圆角的组件样式中。
     * 默认值: 2
     */
    private Integer borderRadiusXS;

    /**
     * SM号圆角
     * SM号圆角，用于组件小尺寸下的圆角，如 Button、Input、Select 等输入类控件在 small size 下的圆角。
     * 默认值: 4
     */
    private Integer borderRadiusSM;

    /**
     * LG号圆角
     * LG号圆角，用于组件中的一些大圆角，如 Card、Modal 等一些组件样式。
     * 默认值: 8
     */
    private Integer borderRadiusLG;

    /**
     * 外部圆角
     * 默认值: 4
     */
    private Integer borderRadiusOuter;


    // ******************************************** FontMapToken 相关 ***************************************************


    /**
     * 小号字体大小
     */
    private Integer fontSizeSM;


    /**
     * 大号字体大小
     */
    private Integer fontSizeLG;

    /**
     * 超大号字体大小
     */
    private Integer fontSizeXL;

    /**
     * 一级标题字号 (H1)
     * 默认值: 38
     */
    private Integer fontSizeHeading1;

    /**
     * 二级标题字号 (H2)
     * 默认值: 30
     */
    private Integer fontSizeHeading2;

    /**
     * 三级标题字号 (H3)
     * 默认值: 24
     */
    private Integer fontSizeHeading3;

    /**
     * 四级标题字号 (H4)
     * 默认值: 20
     */
    private Integer fontSizeHeading4;

    /**
     * 五级标题字号 (H5)
     * 默认值: 16
     */
    private Integer fontSizeHeading5;

    // ---- Line Height ----

    /**
     * 文本行高
     */
    private Double lineHeight;

    /**
     * 大型文本行高
     */
    private Double lineHeightLG;

    /**
     * 小型文本行高
     */
    private Double lineHeightSM;

    /**
     * 一级标题行高 (H1)
     * 默认值: 1.4
     */
    private Double lineHeightHeading1;

    /**
     * 二级标题行高 (H2)
     * 默认值: 1.35
     */
    private Double lineHeightHeading2;

    /**
     * 三级标题行高 (H3)
     * 默认值: 1.3
     */
    private Double lineHeightHeading3;

    /**
     * 四级标题行高 (H4)
     * 默认值: 1.25
     */
    private Double lineHeightHeading4;

    /**
     * 五级标题行高 (H5)
     * 默认值: 1.2
     */
    private Double lineHeightHeading5;


    // ******************************************** CommonMapToken 相关 *************************************************

    /**
     * 动效播放速度，快速。用于小型元素动画交互。
     * Motion speed, fast speed. Used for small element animation interaction.
     */
    private String motionDurationFast;

    /**
     * 动效播放速度，中速。用于中型元素动画交互。
     * Motion speed, medium speed. Used for medium element animation interaction.
     */
    private String motionDurationMid;

    /**
     * 动效播放速度，慢速。用于大型元素如面板动画交互。
     * Motion speed, slow speed. Used for large element animation interaction.
     */
    private String motionDurationSlow;


    // ******************************************** CommonMapToken 相关 *************************************************

    /**
     * 内容区域背景色（悬停）
     * 控制内容区域背景色在鼠标悬停时的样式。
     */
    private String colorFillContentHover;

    /**
     * 替代背景色
     * 控制元素替代背景色。
     */
    private String colorFillAlter;

    /**
     * 内容区域背景色
     * 控制内容区域的背景色。
     */
    private String colorFillContent;

    /**
     * 容器禁用态下的背景色
     * 控制容器在禁用状态下的背景色。
     */
    private String colorBgContainerDisabled;

    /**
     * 文本悬停态背景色
     * 控制文本在悬停状态下的背景色。
     */
    private String colorBgTextHover;

    /**
     * 文本激活态背景色
     * 控制文本在激活状态下的背景色。
     */
    private String colorBgTextActive;

    /**
     * 背景边框颜色
     * 控制元素背景边框的颜色。
     */
    private String colorBorderBg;

    /**
     * 分割线颜色
     * 用于作为分割线的颜色，此颜色和 colorBorderSecondary 的颜色一致，但是用的是透明色。
     */
    private String colorSplit;

    /**
     * 占位文本颜色
     * 控制占位文本的颜色。
     */
    private String colorTextPlaceholder;

    /**
     * 禁用字体颜色
     * 控制禁用状态下的字体颜色。
     */
    private String colorTextDisabled;

    /**
     * 标题字体颜色
     * 控制标题字体颜色。
     */
    private String colorTextHeading;

    /**
     * 文本标签字体颜色
     * 控制文本标签字体颜色。
     */
    private String colorTextLabel;

    /**
     * 文本描述字体颜色
     * 控制文本描述字体颜色。
     */
    private String colorTextDescription;

    /**
     * 固定文本高亮颜色
     * 控制带背景色的文本，例如 Primary Button 组件中的文本高亮颜色。
     */
    private String colorTextLightSolid;

    /**
     * 弱操作图标颜色
     * 控制弱操作图标的颜色，例如 allowClear 或 Alert 关闭按钮。
     */
    private String colorIcon;

    /**
     * 弱操作图标悬浮态颜色
     * 控制弱操作图标在悬浮状态下的颜色，例如 allowClear 或 Alert 关闭按钮。
     */
    private String colorIconHover;

    /**
     * 高亮颜色
     * 控制页面元素高亮时的颜色。
     */
    private String colorHighlight;

    /**
     * 输入组件的 Outline 颜色
     * 控制输入组件的外轮廓线颜色。
     */
    private String controlOutline;

    /**
     * 警告状态下的 Outline 颜色
     * 控制输入组件警告状态下的外轮廓线颜色。
     */
    private String colorWarningOutline;

    /**
     * 错误状态下的 Outline 颜色
     * 控制输入组件错误状态下的外轮廓线颜色。
     */
    private String colorErrorOutline;

    /**
     * 选择器、级联选择器等中的操作图标字体大小
     * 控制选择器、级联选择器等中的操作图标字体大小。正常情况下与 fontSizeSM 相同。
     */
    private Integer fontSizeIcon;

    /**
     * 标题类组件（如 h1、h2、h3）或选中项的字体粗细
     * 控制标题类组件（如 h1、h2、h3）或选中项的字体粗细。
     */
    private Integer fontWeightStrong;

    /**
     * 输入组件的外轮廓线宽度
     * 控制输入组件的外轮廓线宽度。
     */
    private Integer controlOutlineWidth;

    /**
     * 控制组件项在鼠标悬浮时的背景颜色
     * 控制组件项在鼠标悬浮时的背景颜色。
     */
    private String controlItemBgHover;

    /**
     * 控制组件项在激活状态下的背景颜色
     * 控制组件项在激活状态下的背景颜色。
     */
    private String controlItemBgActive;

    /**
     * 控制组件项在鼠标悬浮且激活状态下的背景颜色
     * 控制组件项在鼠标悬浮且激活状态下的背景颜色。
     */
    private String controlItemBgActiveHover;

    /**
     * 控制组件的交互大小
     * 控制组件的交互大小。
     */
    private Integer controlInteractiveSize;

    /**
     * 控制组件项在禁用状态下的激活背景颜色
     * 控制组件项在禁用状态下的激活背景颜色。
     */
    private String controlItemBgActiveDisabled;

    /**
     * 线条宽度(聚焦态)
     * 控制线条的宽度，当组件处于聚焦态时。
     */
    private Integer lineWidthFocus;

    /**
     * 极小内间距 (XXS)
     * 控制元素的极小内间距。
     */
    private Integer paddingXXS;

    /**
     * 特小内间距 (XS)
     * 控制元素的特小内间距。
     */
    private Integer paddingXS;

    /**
     * 小内间距 (SM)
     * 控制元素的小内间距。
     */
    private Integer paddingSM;

    /**
     * 内间距 (默认)
     * 控制元素的内间距。
     */
    private Integer padding;

    /**
     * 中等内间距 (MD)
     * 控制元素的中等内间距。
     */
    private Integer paddingMD;

    /**
     * 大内间距 (LG)
     * 控制元素的大内间距。
     */
    private Integer paddingLG;

    /**
     * 特大内间距 (XL)
     * 控制元素的特大内间距。
     */
    private Integer paddingXL;

    /**
     * 内容水平内间距（LG）
     * 控制内容元素水平内间距，适用于大屏幕设备。
     */
    private Integer paddingContentHorizontalLG;

    /**
     * 内容水平内间距（默认）
     * 控制内容元素水平内间距。
     */
    private Integer paddingContentHorizontal;

    /**
     * 内容水平内间距（SM）
     * 控制内容元素水平内间距，适用于小屏幕设备。
     */
    private Integer paddingContentHorizontalSM;

    /**
     * 内容垂直内间距（LG）
     * 控制内容元素垂直内间距，适用于大屏幕设备。
     */
    private Integer paddingContentVerticalLG;

    /**
     * 内容垂直内间距（默认）
     * 控制内容元素垂直内间距。
     */
    private Integer paddingContentVertical;

    /**
     * 内容垂直内间距（SM）
     * 控制内容元素垂直内间距，适用于小屏幕设备。
     */
    private Integer paddingContentVerticalSM;

    /**
     * 外边距 XXS
     * 控制元素外边距，最小尺寸。
     */
    private Integer marginXXS;

    /**
     * 外边距 XS
     * 控制元素外边距，小尺寸。
     */
    private Integer marginXS;

    /**
     * 外边距 SM
     * 控制元素外边距，中小尺寸。
     */
    private Integer marginSM;

    /**
     * 外边距（默认）
     * 控制元素外边距，中等尺寸。
     */
    private Integer margin;

    /**
     * 外边距 MD
     * 控制元素外边距，中大尺寸。
     */
    private Integer marginMD;

    /**
     * 外边距 LG
     * 控制元素外边距，大尺寸。
     */
    private Integer marginLG;

    /**
     * 外边距 XL
     * 控制元素外边距，超大尺寸。
     */
    private Integer marginXL;

    /**
     * 外边距 XXL
     * 控制元素外边距，最大尺寸。
     */
    private Integer marginXXL;

    /**
     * 加载状态透明度
     * 控制加载状态的透明度。
     */
    private Double opacityLoading;

    /**
     * 一级阴影
     * 控制元素阴影样式。
     */
    private String boxShadow;

    /**
     * 二级阴影
     * 控制元素二级阴影样式。
     */
    private String boxShadowSecondary;

    /**
     * 三级阴影
     * 控制元素三级盒子阴影样式。
     */
    private String boxShadowTertiary;

    /**
     * 链接文本装饰
     * 控制链接文本的装饰样式。
     */
    private String linkDecoration;

    /**
     * 链接鼠标悬浮时文本装饰
     * 控制链接鼠标悬浮时文本的装饰样式。
     */
    private String linkHoverDecoration;

    /**
     * 链接聚焦时文本装饰
     * 控制链接聚焦时文本的装饰样式。
     */
    private String linkFocusDecoration;

    /**
     * 控制水平内间距（默认）
     * 控制元素水平内间距。
     */
    private Integer controlPaddingHorizontal;

    /**
     * 控制中小尺寸水平内间距 (SM)
     * 控制元素中小尺寸水平内间距。
     */
    private Integer controlPaddingHorizontalSM;

    /**
     * 屏幕宽度（像素）- 超小屏幕 (XS)
     * 控制超小屏幕的屏幕宽度。
     */
    private Integer screenXS;

    /**
     * 屏幕宽度（像素）- 超小屏幕最小值
     * 控制超小屏幕的最小宽度。
     */
    private Integer screenXSMin;

    /**
     * 屏幕宽度（像素）- 超小屏幕最大值
     * 控制超小屏幕的最大宽度。
     */
    private Integer screenXSMax;

    /**
     * 屏幕宽度（像素）- 小屏幕 (SM)
     * 控制小屏幕的屏幕宽度。
     */
    private Integer screenSM;

    /**
     * 屏幕宽度（像素）- 小屏幕最小值
     * 控制小屏幕的最小宽度。
     */
    private Integer screenSMMin;

    /**
     * 屏幕宽度（像素）- 小屏幕最大值
     * 控制小屏幕的最大宽度。
     */
    private Integer screenSMMax;

    /**
     * 屏幕宽度（像素）- 中等屏幕 (MD)
     * 控制中等屏幕的屏幕宽度。
     */
    private Integer screenMD;

    /**
     * 屏幕宽度（像素）- 中等屏幕最小值
     * 控制中等屏幕的最小宽度。
     */
    private Integer screenMDMin;

    /**
     * 屏幕宽度（像素）- 中等屏幕最大值
     * 控制中等屏幕的最大宽度。
     */
    private Integer screenMDMax;

    /**
     * 屏幕宽度（像素）- 大屏幕 (LG)
     * 控制大屏幕的屏幕宽度。
     */
    private Integer screenLG;

    /**
     * 屏幕宽度（像素）- 大屏幕最小值
     * 控制大屏幕的最小宽度。
     */
    private Integer screenLGMin;

    /**
     * 屏幕宽度（像素）- 大屏幕最大值
     * 控制大屏幕的最大宽度。
     */
    private Integer screenLGMax;

    /**
     * 屏幕宽度（像素）- 超大屏幕 (XL)
     * 控制超大屏幕的屏幕宽度。
     */
    private Integer screenXL;

    /**
     * 屏幕宽度（像素）- 超大屏幕最小值
     * 控制超大屏幕的最小宽度。
     */
    private Integer screenXLMin;

    /**
     * 屏幕宽度（像素）- 超大屏幕最大值
     * 控制超大屏幕的最大宽度。
     */
    private Integer screenXLMax;

    /**
     * 屏幕宽度（像素）- 超超大屏幕 (XXL)
     * 控制超超大屏幕的屏幕宽度。
     */
    private Integer screenXXL;

    /**
     * 屏幕宽度（像素）- 超超大屏幕最小值
     * 控制超超大屏幕的最小宽度。
     */
    private Integer screenXXLMin;


}