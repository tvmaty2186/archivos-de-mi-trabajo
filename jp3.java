package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jp3 implements xp1 {
    public final boolean equals(Object obj) {
        Object objValueOf = Float.valueOf(1.0f);
        if (this == obj) {
            return true;
        }
        return (obj instanceof jp3) && objValueOf.equals(objValueOf);
    }

    @Override // defpackage.xp1
    public final long g(long j, long j2) {
        return bxb.a(1.0f, 1.0f);
    }

    public final int hashCode() {
        return Float.hashCode(1.0f);
    }

    public final String toString() {
        return "FixedScale(value=1.0)";
    }
}
