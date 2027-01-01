package com.bytedance.sdk.openadsdk.core.xkz.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends sya implements Comparable<zb> {
    private final float ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private final String ycx;
        private final float zb;
        private sya.EnumC0125sya sya = sya.EnumC0125sya.TRACKING_URL;
        private boolean dj = false;

        public ycx(String str, float f) {
            this.ycx = str;
            this.zb = f;
        }

        public zb ycx() {
            return new zb(this.zb, this.ycx, this.sya, Boolean.valueOf(this.dj));
        }
    }

    private zb(float f, String str, sya.EnumC0125sya enumC0125sya, Boolean bool) {
        super(str, enumC0125sya, bool);
        this.ycx = f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xkz.zb.sya
    public void n_() {
        super.n_();
    }

    public String toString() {
        return super.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public int compareTo(zb zbVar) {
        if (zbVar == null) {
            return 1;
        }
        float f = this.ycx;
        float f2 = zbVar.ycx;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }

    public boolean ycx(float f) {
        return this.ycx <= f && !dj();
    }
}
