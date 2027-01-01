package com.bytedance.adsdk.zb.dj;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum sya {
    JSON(".json"),
    ZIP(".zip");

    public final String sya;

    sya(String str) {
        this.sya = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.sya;
    }

    public String ycx() {
        return ".temp" + this.sya;
    }
}
