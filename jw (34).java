package com.bytedance.sdk.component.zb.ycx;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jw {
    private String ycx;
    private String zb;

    private jw(String str) {
        this.ycx = str;
    }

    public Charset ycx(Charset charset) {
        try {
            String str = this.zb;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X4=", "duspnAKIcNeF", "WOYshxC5fQ==", 28);
            return charset;
        }
    }

    public String ycx() {
        return this.ycx;
    }

    public static jw ycx(String str) {
        return new jw(str);
    }
}
