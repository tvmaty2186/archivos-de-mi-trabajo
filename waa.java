package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class waa {
    public final long a;
    public final long b;

    public waa(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof waa)) {
            return false;
        }
        waa waaVar = (waa) obj;
        return kd1.b(this.a, waaVar.a) && kd1.b(this.b, waaVar.b);
    }

    public final int hashCode() {
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) kd1.h(this.a)) + ", selectionBackgroundColor=" + ((Object) kd1.h(this.b)) + ')';
    }
}
