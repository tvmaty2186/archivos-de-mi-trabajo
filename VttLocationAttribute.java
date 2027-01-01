package com.cicada.player.utils.webVtt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttLocationAttribute {
    public static int ALIGN_CENTER = 2;
    public static int ALIGN_END = 3;
    public static int ALIGN_START = 1;
    public static int ALIGN_TO_CENTER = 4;
    public int mAlignment;
    public double mAngle;
    public double mScaleX;
    public double mScaleY;
    public int marginL;
    public int marginR;
    public int marginV;
    public double posX;
    public double posY;
    public VttCueSetting.WebVttAlign align = VttCueSetting.WebVttAlign.INVALID;
    public VttCueSetting.WebVttAutoValue size = new VttCueSetting.WebVttAutoValue();

    public String toString() {
        return "VttLocationAttribute { posX: " + this.posX + ", posY: " + this.posY + ", mAlignment: " + this.mAlignment + ", align: " + this.align + ", marginL: " + this.marginL + ", marginR: " + this.marginR + ", marginV: " + this.marginV + ", mScaleX: " + this.mScaleX + ", mScaleY: " + this.mScaleY + ", mAngle: " + this.mAngle + ", size: " + this.size + " }";
    }
}
