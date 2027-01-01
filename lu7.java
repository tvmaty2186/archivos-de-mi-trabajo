package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lu7 {
    public final zp3 a;

    public lu7(zp3 zp3Var) {
        this.a = zp3Var;
    }

    public final boolean a(int i2) {
        return this.a.a.get(i2);
    }

    public final boolean b(int... iArr) {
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
        if (obj instanceof lu7) {
            return this.a.equals(((lu7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
