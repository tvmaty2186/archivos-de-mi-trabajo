package com.bytedance.adsdk.zb.sya.zb;

import com.bytedance.adsdk.zb.ycx.ycx.thx;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class uh implements sya {
    private final com.bytedance.adsdk.zb.sya.ycx.zb dj;
    private final boolean lt;
    private final com.bytedance.adsdk.zb.sya.ycx.zb lud;
    private final com.bytedance.adsdk.zb.sya.ycx.zb sya;
    private final String ycx;
    private final ycx zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static ycx ycx(int i2) {
            if (i2 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i2 == 2) {
                return INDIVIDUALLY;
            }
            zg0.p("Unknown trim path type ".concat(String.valueOf(i2)));
            return null;
        }
    }

    public uh(String str, ycx ycxVar, com.bytedance.adsdk.zb.sya.ycx.zb zbVar, com.bytedance.adsdk.zb.sya.ycx.zb zbVar2, com.bytedance.adsdk.zb.sya.ycx.zb zbVar3, boolean z) {
        this.ycx = str;
        this.zb = ycxVar;
        this.sya = zbVar;
        this.dj = zbVar2;
        this.lud = zbVar3;
        this.lt = z;
    }

    public com.bytedance.adsdk.zb.sya.ycx.zb dj() {
        return this.sya;
    }

    public boolean lt() {
        return this.lt;
    }

    public com.bytedance.adsdk.zb.sya.ycx.zb lud() {
        return this.lud;
    }

    public com.bytedance.adsdk.zb.sya.ycx.zb sya() {
        return this.dj;
    }

    public String toString() {
        return "Trim Path: {start: " + this.sya + ", end: " + this.dj + ", offset: " + this.lud + "}";
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new thx(ycxVar, this);
    }

    public ycx zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }
}
