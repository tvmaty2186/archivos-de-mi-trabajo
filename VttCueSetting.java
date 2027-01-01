package com.cicada.player.utils.webVtt;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttCueSetting {
    public WebVttAlign align;
    public WebVttAlign lineAlign;
    public WebVttAutoValue position;
    public WebVttAlign positionAlign;
    public WebVttAutoValue size;
    public boolean snapToLines;
    public boolean hasSettings = false;
    public String region = "";
    public WebVttVertical vertical = WebVttVertical.INVALID;
    public WebVttAutoValue line = new WebVttAutoValue();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum WebVttAlign {
        INVALID(-1),
        AUTO(0),
        LEFT(1),
        CENTER(2),
        RIGHT(3),
        START(4),
        END(5),
        TO_CENTER(6);

        private final int value;

        WebVttAlign(int i2) {
            this.value = i2;
        }

        public static WebVttAlign fromValue(int i2) {
            for (WebVttAlign webVttAlign : values()) {
                if (webVttAlign.getValue() == i2) {
                    return webVttAlign;
                }
            }
            return INVALID;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum WebVttCssFontStyle {
        INVALID(-1),
        NORMAL(0),
        ITALIC(1);

        private final int value;

        WebVttCssFontStyle(int i2) {
            this.value = i2;
        }

        public static WebVttCssFontStyle fromValue(int i2) {
            for (WebVttCssFontStyle webVttCssFontStyle : values()) {
                if (webVttCssFontStyle.getValue() == i2) {
                    return webVttCssFontStyle;
                }
            }
            return INVALID;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum WebVttCssFontWeight {
        INVALID(-1),
        NORMAL(0),
        BOLD(1);

        private final int value;

        WebVttCssFontWeight(int i2) {
            this.value = i2;
        }

        public static WebVttCssFontWeight fromValue(int i2) {
            for (WebVttCssFontWeight webVttCssFontWeight : values()) {
                if (webVttCssFontWeight.getValue() == i2) {
                    return webVttCssFontWeight;
                }
            }
            return INVALID;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum WebVttValueType {
        INVALID(-1),
        PERCENTAGE(0),
        PX(1),
        LINE_NUMBER(2);

        private final int value;

        WebVttValueType(int i2) {
            this.value = i2;
        }

        public static WebVttValueType fromValue(int i2) {
            for (WebVttValueType webVttValueType : values()) {
                if (webVttValueType.getValue() == i2) {
                    return webVttValueType;
                }
            }
            return INVALID;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum WebVttVertical {
        INVALID(-1),
        RL(0),
        LR(1);

        private final int value;

        WebVttVertical(int i2) {
            this.value = i2;
        }

        public static WebVttVertical fromValue(int i2) {
            for (WebVttVertical webVttVertical : values()) {
                if (webVttVertical.getValue() == i2) {
                    return webVttVertical;
                }
            }
            return INVALID;
        }

        public int getValue() {
            return this.value;
        }
    }

    public VttCueSetting() {
        WebVttAlign webVttAlign = WebVttAlign.INVALID;
        this.lineAlign = webVttAlign;
        this.position = new WebVttAutoValue();
        this.positionAlign = webVttAlign;
        this.size = new WebVttAutoValue();
        this.align = webVttAlign;
        this.snapToLines = false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CueSetting{hasSettings=");
        sb.append(this.hasSettings);
        sb.append(", region='");
        sb.append(this.region);
        sb.append("', vertical=");
        sb.append(this.vertical);
        sb.append(", line=");
        sb.append(this.line);
        sb.append(", lineAlign=");
        sb.append(this.lineAlign);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", positionAlign=");
        sb.append(this.positionAlign);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", align=");
        sb.append(this.align);
        sb.append(", snapToLines=");
        return v10.k(sb, this.snapToLines, '}');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class WebVttAutoValue {
        private WebVttValueType type;
        private float value;

        public WebVttAutoValue(float f, WebVttValueType webVttValueType) {
            this.value = 0.0f;
            WebVttValueType webVttValueType2 = WebVttValueType.INVALID;
            this.value = f;
            this.type = webVttValueType;
        }

        public WebVttValueType getType() {
            return this.type;
        }

        public float getValue() {
            return this.value;
        }

        public void setType(WebVttValueType webVttValueType) {
            this.type = webVttValueType;
        }

        public void setValue(float f) {
            this.value = f;
        }

        public String toString() {
            return this.value + " " + this.type;
        }

        public WebVttAutoValue() {
            this.value = 0.0f;
            this.type = WebVttValueType.INVALID;
        }
    }
}
