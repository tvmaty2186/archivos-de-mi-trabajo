package com.bytedance.adsdk.zb.sya;

import android.util.Pair;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul<T> {
    T ycx;
    T zb;

    private static boolean zb(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return zb(pair.first, this.ycx) && zb(pair.second, this.zb);
    }

    public int hashCode() {
        T t = this.ycx;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.zb;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.ycx);
        sb.append(" ");
        return v10.f(this.zb, "}", sb);
    }

    public void ycx(T t, T t2) {
        this.ycx = t;
        this.zb = t2;
    }
}
