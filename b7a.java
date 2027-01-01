package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b7a {
    public final String a;
    public String b;

    public b7a(String str) {
        this.a = str;
    }

    public final String toString() {
        if (this.b == null) {
            this.b = this.a + " @" + Integer.toHexString(hashCode());
        }
        return this.b;
    }
}
