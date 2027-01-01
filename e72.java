package defpackage;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e72 implements hx4 {
    public final av9 a;
    public final av9 b;
    public final av9 c;

    public e72(zr6 zr6Var, zr6 zr6Var2, zr6 zr6Var3) {
        zr6Var.getClass();
        zr6Var2.getClass();
        zr6Var3.getClass();
        this.a = zr6Var;
        this.b = zr6Var2;
        this.c = zr6Var3;
    }

    @Override // defpackage.hx4
    public final void b(ep5 ep5Var) {
        ep5Var.a();
        f01 f01Var = ep5Var.a;
        if (((Boolean) this.a.getValue()).booleanValue()) {
            h03.k(ep5Var, kd1.a(kd1.b, 0.3f), f01Var.c(), 0.0f, null, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        } else if (((Boolean) this.b.getValue()).booleanValue() || ((Boolean) this.c.getValue()).booleanValue()) {
            h03.k(ep5Var, kd1.a(kd1.b, 0.1f), f01Var.c(), 0.0f, null, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        }
    }
}
