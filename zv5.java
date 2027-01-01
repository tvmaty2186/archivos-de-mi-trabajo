package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zv5 implements bw5 {
    public final zt0 a;

    public zv5(zt0 zt0Var) {
        this.a = zt0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zv5) && this.a.equals(((zv5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "LocalHit(chosen=" + this.a + ", asyncTarget=null)";
    }
}
