package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class aaa {
    public static final aaa c = new aaa(ju1.A(0), ju1.A(0));
    public final long a;
    public final long b;

    public aaa(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aaa)) {
            return false;
        }
        aaa aaaVar = (aaa) obj;
        return cba.a(this.a, aaaVar.a) && cba.a(this.b, aaaVar.b);
    }

    public final int hashCode() {
        dba[] dbaVarArr = cba.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) cba.d(this.a)) + ", restLine=" + ((Object) cba.d(this.b)) + ')';
    }
}
