package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d64 {
    public final String a;
    public final float b;
    public final float c;
    public final HashMap d;

    public d64(String str, float f, float f2, HashMap map) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d64.class == obj.getClass()) {
            d64 d64Var = (d64) obj;
            if (this.a.equals(d64Var.a) && Float.compare(d64Var.b, this.b) == 0 && Float.compare(d64Var.c, this.c) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.c) + ((Float.floatToIntBits(this.b) + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "adUnitId - " + this.a + ", score - " + this.b + ", price - " + this.c;
    }
}
