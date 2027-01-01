package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s7a implements rn {
    public final d1b a;
    public final ah6 b;
    public final Object c;
    public final Object d;
    public final lo e;
    public final lo f;
    public final lo g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final lo f4099i;

    public s7a(eo eoVar, ah6 ah6Var, Object obj, Object obj2, lo loVar) {
        eoVar.getClass();
        ah6Var.getClass();
        d1b d1bVarA = eoVar.a(ah6Var);
        this.a = d1bVarA;
        this.b = ah6Var;
        this.c = obj;
        this.d = obj2;
        Function1 function1 = (Function1) ah6Var.b;
        lo loVar2 = (lo) function1.invoke(obj);
        this.e = loVar2;
        lo loVar3 = (lo) function1.invoke(obj2);
        this.f = loVar3;
        lo loVarJ = loVar != null ? sa2.j(loVar) : sa2.K((lo) function1.invoke(obj));
        this.g = loVarJ;
        this.f4098h = d1bVarA.A(loVar2, loVar3, loVarJ);
        this.f4099i = d1bVarA.g(loVar2, loVar3, loVarJ);
    }

    public final Object b(long j) {
        if (a(j)) {
            return this.d;
        }
        return ((Function1) this.b.c).invoke(this.a.o(j, this.e, this.f, this.g));
    }

    public final lo c(long j) {
        if (a(j)) {
            return this.f4099i;
        }
        return this.a.l(j, this.e, this.f, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TargetBasedAnimation: ");
        sb.append(this.c);
        sb.append(" -> ");
        sb.append(this.d);
        sb.append(",initial velocity: ");
        sb.append(this.g);
        sb.append(", duration: ");
        return jl5.g(this.f4098h / 1000000, " ms", sb);
    }
}
