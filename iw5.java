package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iw5 {
    public static final iw5 b = new iw5(true);
    public static final iw5 c = new iw5(false);
    public final boolean a;

    public iw5(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iw5) {
            return this.a == ((iw5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return v10.k(new StringBuilder("NotLoading(endOfPaginationReached="), this.a, ')');
    }
}
