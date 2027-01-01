package com.bytedance.adsdk.zb.ycx.ycx;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class thx implements sya, com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx {
    private final com.bytedance.adsdk.zb.sya.zb.uh.ycx dj;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> lt;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> lud;
    private final List<com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx> sya = new ArrayList();
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ul;
    private final String ycx;
    private final boolean zb;

    public thx(com.bytedance.adsdk.zb.sya.sya.ycx ycxVar, com.bytedance.adsdk.zb.sya.zb.uh uhVar) {
        this.ycx = uhVar.ycx();
        this.zb = uhVar.lt();
        this.dj = uhVar.zb();
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx = uhVar.dj().ycx();
        this.lud = ycxVarYcx;
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx2 = uhVar.sya().ycx();
        this.lt = ycxVarYcx2;
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx3 = uhVar.lud().ycx();
        this.ul = ycxVarYcx3;
        ycxVar.ycx(ycxVarYcx);
        ycxVar.ycx(ycxVarYcx2);
        ycxVar.ycx(ycxVarYcx3);
        ycxVarYcx.ycx(this);
        ycxVarYcx2.ycx(this);
        ycxVarYcx3.ycx(this);
    }

    public com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> dj() {
        return this.lt;
    }

    public boolean lt() {
        return this.zb;
    }

    public com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> lud() {
        return this.ul;
    }

    public com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> sya() {
        return this.lud;
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx
    public void ycx() {
        for (int i2 = 0; i2 < this.sya.size(); i2++) {
            this.sya.get(i2).ycx();
        }
    }

    public com.bytedance.adsdk.zb.sya.zb.uh.ycx zb() {
        return this.dj;
    }

    @Override // com.bytedance.adsdk.zb.ycx.ycx.sya
    public void ycx(List<sya> list, List<sya> list2) {
    }

    public void ycx(com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx interfaceC0061ycx) {
        this.sya.add(interfaceC0061ycx);
    }
}
