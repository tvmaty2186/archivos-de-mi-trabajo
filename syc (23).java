package com.bytedance.adsdk.zb.sya.zb;

import android.graphics.Path;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class syc implements sya {
    private final com.bytedance.adsdk.zb.sya.ycx.ycx dj;
    private final boolean lt;
    private final com.bytedance.adsdk.zb.sya.ycx.dj lud;
    private final String sya;
    private final boolean ycx;
    private final Path.FillType zb;

    public syc(String str, boolean z, Path.FillType fillType, com.bytedance.adsdk.zb.sya.ycx.ycx ycxVar, com.bytedance.adsdk.zb.sya.ycx.dj djVar, boolean z2) {
        this.sya = str;
        this.ycx = z;
        this.zb = fillType;
        this.dj = ycxVar;
        this.lud = djVar;
        this.lt = z2;
    }

    public Path.FillType dj() {
        return this.zb;
    }

    public boolean lud() {
        return this.lt;
    }

    public com.bytedance.adsdk.zb.sya.ycx.dj sya() {
        return this.lud;
    }

    public String toString() {
        return v10.k(new StringBuilder("ShapeFill{color=, fillEnabled="), this.ycx, '}');
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new com.bytedance.adsdk.zb.ycx.ycx.ul(jwVar, ycxVar, this);
    }

    public com.bytedance.adsdk.zb.sya.ycx.ycx zb() {
        return this.dj;
    }

    public String ycx() {
        return this.sya;
    }
}
