package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uxb {
    public final a0b a;

    public uxb(a0b a0bVar) {
        this.a = a0bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uxb) && this.a == ((uxb) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() + (Integer.hashCode(35) * 31);
    }

    public final String toString() {
        return "Config(minContentDimensionPx=35, samplingStrategy=" + this.a + ')';
    }
}
