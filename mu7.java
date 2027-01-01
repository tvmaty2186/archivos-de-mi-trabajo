package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mu7 {
    public final yp3 a;

    public mu7(yp3 yp3Var) {
        this.a = yp3Var;
    }

    public final boolean a(int... iArr) {
        for (int i2 : iArr) {
            if (this.a.a.get(i2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mu7) {
            return this.a.equals(((mu7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
