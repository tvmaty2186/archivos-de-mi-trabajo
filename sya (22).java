package com.bytedance.sdk.openadsdk.component.lud;

import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private com.bytedance.sdk.openadsdk.core.model.ycx dj;
    private String lt;
    private int lud;
    private tn sya;
    private boolean ul;
    private int ycx;
    private int zb;

    public sya(int i2, int i3, tn tnVar, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.ycx = i2;
        this.zb = i3;
        this.sya = tnVar;
        this.dj = ycxVar;
    }

    public tn dj() {
        return this.sya;
    }

    public String lt() {
        return this.lt;
    }

    public int lud() {
        return this.lud;
    }

    public int sya() {
        return this.zb;
    }

    public com.bytedance.sdk.openadsdk.core.model.ycx ycx() {
        return this.dj;
    }

    public int zb() {
        return this.ycx;
    }

    public void ycx(boolean z) {
        this.ul = z;
    }

    public sya(int i2, int i3, int i4, String str) {
        this.ycx = i2;
        this.zb = i3;
        this.lud = i4;
        this.lt = str;
    }
}
