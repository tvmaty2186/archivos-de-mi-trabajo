package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj extends sya implements com.bytedance.adsdk.ugeno.lud.ycx.dj {
    private com.bytedance.adsdk.ugeno.lud.ycx.sya ea;

    public dj(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        com.bytedance.adsdk.ugeno.lud.ycx.ycx ycxVarNji = this.zb.nji();
        if (ycxVarNji == null) {
            return false;
        }
        com.bytedance.adsdk.ugeno.lud.ycx.sya syaVarYcx = ycxVarNji.ycx(this.lt);
        this.ea = syaVarYcx;
        if (syaVarYcx != null) {
            syaVarYcx.ycx(this);
            return false;
        }
        ycxVarNji.ycx(this.lt, new com.bytedance.adsdk.ugeno.lud.ycx.zb());
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.lud.ycx.dj
    public void ycx(String str) {
        this.ycx.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
    }
}
