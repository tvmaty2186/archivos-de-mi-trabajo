package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sl implements js7 {
    public final int a;

    public sl(int i2) {
        this.a = i2;
    }

    @Override // defpackage.js7
    public final pv3 a(pv3 pv3Var) {
        pv3Var.getClass();
        int i2 = this.a;
        return (i2 == 0 || i2 == Integer.MAX_VALUE) ? pv3Var : new pv3(jg8.d(pv3Var.a + i2, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sl) && this.a == ((sl) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return v10.g(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.a, ')');
    }
}
