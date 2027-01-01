package com.bytedance.sdk.component.lud.ycx;

import com.bytedance.sdk.component.lud.lud;
import com.bytedance.sdk.component.lud.xkz;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements lud {
    private xkz dj;
    private boolean sya;
    private String ycx;
    private boolean zb;

    public zb(String str, boolean z, boolean z2, xkz xkzVar) {
        this.ycx = str;
        this.zb = z;
        this.sya = z2;
        this.dj = xkzVar;
    }

    @Override // com.bytedance.sdk.component.lud.lud
    public boolean sya() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.component.lud.lud
    public String ycx() {
        return this.ycx;
    }

    @Override // com.bytedance.sdk.component.lud.lud
    public boolean zb() {
        return this.zb;
    }
}
