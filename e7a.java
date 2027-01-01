package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e7a {
    public final ArrayList a;
    public final float b;

    public e7a(ArrayList arrayList, float f) {
        this.a = arrayList;
        this.b = f;
    }

    public final boolean a() {
        if (this.a.isEmpty()) {
            return false;
        }
        float f = this.b;
        return f > 0.0f && Math.abs(f) <= Float.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7a)) {
            return false;
        }
        e7a e7aVar = (e7a) obj;
        return this.a.equals(e7aVar.a) && Float.compare(this.b, e7aVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RowLayout(tags=" + this.a + ", sequenceWidth=" + this.b + ")";
    }
}
