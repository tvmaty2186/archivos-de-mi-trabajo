package defpackage;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jz8 implements hx4 {
    public final fv9 a;

    public jz8(zr6 zr6Var, boolean z) {
        this.a = new fv9(zr6Var, z);
    }

    public abstract void e(f68 f68Var, ws1 ws1Var);

    public final void f(ep5 ep5Var, float f, long j) {
        f01 f01Var = ep5Var.a;
        fv9 fv9Var = this.a;
        boolean z = fv9Var.a;
        float fW = Float.isNaN(f) ? e94.w(ep5Var, z, f01Var.c()) : ep5Var.G(f);
        float fFloatValue = ((Number) fv9Var.c.d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jA = kd1.a(j, fFloatValue);
            if (!z) {
                in7.f0(ep5Var, jA, fW, 0L, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                return;
            }
            float fD = mm9.d(f01Var.c());
            float fB = mm9.b(f01Var.c());
            pz pzVar = f01Var.b;
            long jA0 = pzVar.a0();
            pzVar.Y().o();
            ((pz) ((ab6) pzVar.a).b).Y().b(0.0f, 0.0f, fD, fB, 1);
            in7.f0(ep5Var, jA, fW, 0L, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
            pzVar.Y().m();
            pzVar.o0(jA0);
        }
    }

    public abstract void g(f68 f68Var);
}
