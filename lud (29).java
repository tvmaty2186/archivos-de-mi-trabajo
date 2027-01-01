package com.bytedance.sdk.openadsdk.dj.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class lud implements com.bytedance.sdk.component.lt.ycx.lud.dj {
    private final com.bytedance.sdk.component.ul.zb ycx;

    public lud(com.bytedance.sdk.component.ul.zb zbVar) {
        this.ycx = zbVar;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud.dj
    public String sya() {
        com.bytedance.sdk.component.ul.zb zbVar = this.ycx;
        return zbVar != null ? zbVar.zb() : "";
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud.dj
    public boolean ycx() {
        com.bytedance.sdk.component.ul.zb zbVar = this.ycx;
        if (zbVar != null) {
            return zbVar.lt();
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud.dj
    public int zb() {
        com.bytedance.sdk.component.ul.zb zbVar = this.ycx;
        if (zbVar != null) {
            return zbVar.ycx();
        }
        return -1;
    }
}
