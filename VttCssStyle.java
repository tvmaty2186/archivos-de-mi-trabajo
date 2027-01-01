package com.cicada.player.utils.webVtt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttCssStyle {
    public static final int DEFAULT_FONT_COLOR = -1;
    public static final String DEFAULT_FONT_NAME = "Arial";
    public static final int DEFAULT_FONT_SIZE_PX = 20;
    public static final int DEFAULT_LINE_COUNT = 18;
    public static final float DEFAULT_LINE_HEIGHT_VH = 0.0533f;
    public static final String DEFAULT_STYLE_ID = "default_style_Id";
    public static final String PSEUDO_CLASS_BOLD = "b";
    public static final String PSEUDO_CLASS_ITALIC = "i";
    public static final int STYLE_FULLY_SET = 65535;
    public static final int STYLE_HAS_BACKGROUND_ALPHA = 8192;
    public static final int STYLE_HAS_BACKGROUND_COLOR = 4096;
    public static final int STYLE_HAS_FONT_ALPHA = 8;
    public static final int STYLE_HAS_FONT_COLOR = 4;
    public static final int STYLE_HAS_FONT_NAME = 1;
    public static final int STYLE_HAS_FONT_SIZE = 2;
    public static final int STYLE_HAS_FONT_STYLE = 16;
    public static final int STYLE_HAS_FONT_WEIGHT = 32;
    public static final int STYLE_HAS_OUTLINE_ALPHA = 128;
    public static final int STYLE_HAS_OUTLINE_COLOR = 64;
    public static final int STYLE_HAS_OUTLINE_WIDTH = 256;
    public static final int STYLE_HAS_SHADOW_ALPHA = 1024;
    public static final int STYLE_HAS_SHADOW_COLOR = 512;
    public static final int STYLE_HAS_SHADOW_WIDTH = 2048;
    public static final int STYLE_HAS_WRAP_INFO = 16384;
    public static final int STYLE_NO_DEFAULTS = 0;
    public int backgroundAlpha;
    public int backgroundColor;
    public int fontAlpha;
    public int fontColor;
    public String fontName;
    public float fontSizeEm;
    public float fontSizePercent;
    public int fontSizePx;
    public boolean mBold;
    public boolean mItalic;
    public String moniFontName;
    public int outlineAlpha;
    public int outlineColor;
    public int outlineWidth;
    public String selectorPseudoElement;
    public String selectorTagName;
    public boolean selectorValid;
    public int shadowAlpha;
    public int shadowColor;
    public int shadowWidth;
    public String shadowsSpec;
    public int spacing;
    public String styleId;
    public int styleFlags = 0;
    public WrapStyle wrapInfo = WrapStyle.STYLE_WRAP_DEFAULT;
    public List<String> selectorClasses = new ArrayList();
    public Map<String, String> selectorAttributes = new HashMap();
    public List<String> selectorPseudoClasses = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class VttShadow {
        public int blurRadius;
        public int color;
        public int offsetX;
        public int offsetY;

        public VttShadow(int i2, int i3, int i4, int i5) {
            this.offsetX = i2;
            this.offsetY = i3;
            this.blurRadius = i4;
            this.color = i5;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum WrapStyle {
        STYLE_WRAP_DEFAULT(0),
        STYLE_WRAP_CHAR(1),
        STYLE_WRAP_NONE(2);

        private final int value;

        WrapStyle(int i2) {
            this.value = i2;
        }

        public static WrapStyle fromValue(int i2) {
            for (WrapStyle wrapStyle : values()) {
                if (wrapStyle.getValue() == i2) {
                    return wrapStyle;
                }
            }
            return STYLE_WRAP_DEFAULT;
        }

        public int getValue() {
            return this.value;
        }
    }

    public List<VttShadow> getShadows() {
        ArrayList arrayList = new ArrayList();
        String str = this.shadowsSpec;
        if (str != null && !str.isEmpty()) {
            for (String str2 : this.shadowsSpec.split(";")) {
                if (!str2.isEmpty()) {
                    String[] strArrSplit = str2.split(",");
                    if (strArrSplit.length >= 4) {
                        try {
                            arrayList.add(new VttShadow(Integer.parseInt(strArrSplit[0].trim()), Integer.parseInt(strArrSplit[1].trim()), Integer.parseInt(strArrSplit[2].trim()), (int) Long.parseLong(strArrSplit[3].trim())));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public String toString() {
        return "StyleID: " + this.styleId + ", FontName: " + this.fontName + ", MoniFontName: " + this.moniFontName + ", FontSizePercent: " + this.fontSizePercent + ", FontSizePx: " + this.fontSizePx + ", FontSizeEm: " + this.fontSizeEm + ", FontColor: #" + Integer.toHexString(this.fontColor) + ", FontAlpha: " + this.fontAlpha + ", Spacing: " + this.spacing + ", mItalic: " + this.mItalic + ", mBold: " + this.mBold + ", OutlineColor: #" + Integer.toHexString(this.outlineColor) + ", OutlineAlpha: " + this.outlineAlpha + ", OutlineWidth: " + this.outlineWidth + ", ShadowColor: #" + Integer.toHexString(this.shadowColor) + ", ShadowAlpha: " + this.shadowAlpha + ", ShadowWidth: " + this.shadowWidth + ", BackgroundColor: #" + Integer.toHexString(this.backgroundColor) + ", BackgroundAlpha: " + this.backgroundAlpha + ", WrapInfo: " + this.wrapInfo;
    }
}
