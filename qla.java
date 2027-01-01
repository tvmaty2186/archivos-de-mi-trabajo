package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qla implements bo3 {
    public final int a;
    public final b53 b;

    public qla(int i2, b53 b53Var) {
        this.a = i2;
        this.b = b53Var;
    }

    @Override // defpackage.eo
    public final d1b a(ah6 ah6Var) {
        ah6Var.getClass();
        return new m10(this.a, this.b, 19);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qla)) {
            return false;
        }
        qla qlaVar = (qla) obj;
        return qlaVar.a == this.a && Intrinsics.b(qlaVar.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a * 31)) * 31;
    }

    public qla(int i2, b53 b53Var, int i3) {
        this.a = i2;
        this.b = b53Var;
    }
}
