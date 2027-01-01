package com.bytedance.sdk.component.zb.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ry {
    public String dj;
    public ycx lt;
    public byte[] lud;
    public jw sya;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public ry(jw jwVar, String str, ycx ycxVar) {
        this.sya = jwVar;
        this.dj = str;
        this.lt = ycxVar;
    }

    public static ry ycx(jw jwVar, String str) {
        return new ry(jwVar, str, ycx.STRING_TYPE);
    }

    public static ry ycx(jw jwVar, byte[] bArr) {
        return new ry(jwVar, bArr, ycx.BYTE_ARRAY_TYPE);
    }

    public ry() {
    }

    public ry(jw jwVar, byte[] bArr, ycx ycxVar) {
        this.sya = jwVar;
        this.lud = bArr;
        this.lt = ycxVar;
    }
}
