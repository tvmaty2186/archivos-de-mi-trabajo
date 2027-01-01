package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ms8 {
    public static final ms8 c = new ms8(0, false);
    public final int a;
    public final boolean b;

    public ms8(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ms8.class != obj.getClass()) {
            return false;
        }
        ms8 ms8Var = (ms8) obj;
        return this.a == ms8Var.a && this.b == ms8Var.b;
    }

    public final int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
