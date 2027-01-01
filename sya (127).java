package com.bytedance.adsdk.zb.sya;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private final float dj;
    private Typeface lud;
    private final String sya;
    private final String ycx;
    private final String zb;

    public sya(String str, String str2, String str3, float f) {
        this.ycx = str;
        this.zb = str2;
        this.sya = str3;
        this.dj = f;
    }

    public Typeface dj() {
        return this.lud;
    }

    public String sya() {
        return this.sya;
    }

    public String ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    public void ycx(Typeface typeface) {
        this.lud = typeface;
    }
}
