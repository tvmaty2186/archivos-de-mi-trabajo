package com.bytedance.adsdk.zb;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ok<V> {
    private final V ycx;
    private final Throwable zb;

    public ok(V v) {
        this.ycx = v;
        this.zb = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok)) {
            return false;
        }
        ok okVar = (ok) obj;
        if (ycx() != null && ycx().equals(okVar.ycx())) {
            return true;
        }
        if (zb() == null || okVar.zb() == null) {
            return false;
        }
        return zb().toString().equals(zb().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{ycx(), zb()});
    }

    public V ycx() {
        return this.ycx;
    }

    public Throwable zb() {
        return this.zb;
    }

    public ok(Throwable th) {
        this.zb = th;
        this.ycx = null;
    }
}
