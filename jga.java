package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jga implements Comparable {
    public static final jga a = new jga();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((jga) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof jga);
    }

    public final int hashCode() {
        return 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceId{traceId=");
        char[] cArr = new char[32];
        pk0.b(cArr, 0);
        pk0.b(cArr, 16);
        return dv9.l(sb, new String(cArr), "}");
    }
}
