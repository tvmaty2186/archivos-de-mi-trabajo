package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ns8 {
    public static final ns8 b = new ns8(false);
    public final boolean a;

    public ns8(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ns8.class == obj.getClass() && this.a == ((ns8) obj).a;
    }

    public final int hashCode() {
        return !this.a ? 1 : 0;
    }
}
