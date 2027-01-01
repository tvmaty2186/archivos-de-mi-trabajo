package com.bytedance.adsdk.ycx.zb.zb.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wie implements com.bytedance.adsdk.ycx.zb.zb.ycx {
    protected com.bytedance.adsdk.ycx.zb.dj.sya sya;
    protected com.bytedance.adsdk.ycx.zb.zb.ycx ycx;
    protected com.bytedance.adsdk.ycx.zb.zb.ycx zb;

    public wie(com.bytedance.adsdk.ycx.zb.dj.sya syaVar) {
        this.sya = syaVar;
    }

    public String toString() {
        return zb();
    }

    public void ycx(com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar) {
        this.ycx = ycxVar;
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public String zb() {
        return this.ycx.zb() + this.sya.ycx() + this.zb.zb();
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public com.bytedance.adsdk.ycx.zb.dj.lud ycx() {
        return com.bytedance.adsdk.ycx.zb.dj.lt.OPERATOR_RESULT;
    }

    public void zb(com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar) {
        this.zb = ycxVar;
    }
}
