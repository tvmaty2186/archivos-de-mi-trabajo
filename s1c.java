package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s1c implements zzb {
    public final xzb a;

    public s1c(Context context) {
        xz1 xz1Var = new xz1(context, false);
        xzb xzbVarB = xzb.b(new ah6(xz1Var, xzb.b(sa2.f4107i), new a4a(xz1Var, r34.l)));
        this.a = xzb.b(new byb(xzbVarB, xzb.b(new s1c(xzbVarB))));
    }

    @Override // defpackage.i1c
    public /* bridge */ /* synthetic */ Object a() {
        return new r1c((n1c) this.a.a());
    }

    public s1c(xzb xzbVar) {
        this.a = xzbVar;
    }
}
