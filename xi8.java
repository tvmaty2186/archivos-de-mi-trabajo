package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xi8 implements ar1, e54 {
    public final /* synthetic */ rz7 a;

    public xi8(rz7 rz7Var) {
        this.a = rz7Var;
    }

    @Override // defpackage.ar1
    public final /* synthetic */ Object a(b8a b8aVar) {
        return this.a.invoke(b8aVar);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ar1) && (obj instanceof e54)) {
            return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.e54
    public final x44 getFunctionDelegate() {
        return this.a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
