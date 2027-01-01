package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zh7 extends jx6 {
    public final o09 e;
    public final cm f;

    public zh7(o09 o09Var) {
        cm cmVar;
        this.e = o09Var;
        long j = o09Var.f3772h;
        long j2 = o09Var.e;
        long j3 = o09Var.f;
        float fB = gs1.b(j);
        long j4 = o09Var.g;
        boolean z = false;
        boolean z2 = fB == gs1.b(j4) && gs1.b(j4) == gs1.b(j3) && gs1.b(j3) == gs1.b(j2);
        if (gs1.c(j) == gs1.c(j4) && gs1.c(j4) == gs1.c(j3) && gs1.c(j3) == gs1.c(j2)) {
            z = true;
        }
        if (z2 && z) {
            cmVar = null;
        } else {
            cm cmVarA = lb0.a();
            cmVarA.a(o09Var);
            cmVar = cmVarA;
        }
        this.f = cmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zh7) {
            return this.e.equals(((zh7) obj).e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
