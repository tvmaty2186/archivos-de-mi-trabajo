package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rj1 {
    public final Object a;
    public final oz0 b;
    public final u44 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ rj1(Object obj, oz0 oz0Var, u44 u44Var, Throwable th, int i2) {
        this(obj, (i2 & 2) != 0 ? null : oz0Var, (i2 & 4) != 0 ? null : u44Var, (Object) null, (i2 & 16) != 0 ? null : th);
    }

    public static rj1 a(rj1 rj1Var, oz0 oz0Var, Throwable th, int i2) {
        Object obj = rj1Var.a;
        if ((i2 & 2) != 0) {
            oz0Var = rj1Var.b;
        }
        oz0 oz0Var2 = oz0Var;
        u44 u44Var = rj1Var.c;
        Object obj2 = rj1Var.d;
        if ((i2 & 16) != 0) {
            th = rj1Var.e;
        }
        return new rj1(obj, oz0Var2, u44Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj1)) {
            return false;
        }
        rj1 rj1Var = (rj1) obj;
        return Intrinsics.b(this.a, rj1Var.a) && Intrinsics.b(this.b, rj1Var.b) && Intrinsics.b(this.c, rj1Var.c) && Intrinsics.b(this.d, rj1Var.d) && Intrinsics.b(this.e, rj1Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        oz0 oz0Var = this.b;
        int iHashCode2 = (iHashCode + (oz0Var == null ? 0 : oz0Var.hashCode())) * 31;
        u44 u44Var = this.c;
        int iHashCode3 = (iHashCode2 + (u44Var == null ? 0 : u44Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public rj1(Object obj, oz0 oz0Var, u44 u44Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = oz0Var;
        this.c = u44Var;
        this.d = obj2;
        this.e = th;
    }
}
