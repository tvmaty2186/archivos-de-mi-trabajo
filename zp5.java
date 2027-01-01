package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zp5 {
    public final String a;

    public zp5(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zp5) {
            return this.a.equals(((zp5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return dv9.l(new StringBuilder("StringHeaderFactory{value='"), this.a, "'}");
    }
}
