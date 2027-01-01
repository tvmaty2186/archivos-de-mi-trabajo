package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class hb2 implements k48 {
    public final /* synthetic */ cc2 a;
    public final /* synthetic */ pb2 b;

    public /* synthetic */ hb2(cc2 cc2Var, pb2 pb2Var) {
        this.a = cc2Var;
        this.b = pb2Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0061 A[FALL_THROUGH] */
    @Override // defpackage.k48
    public final boolean apply(Object obj) {
        tb2 tb2Var;
        tb2 tb2Var2;
        b bVar = (b) obj;
        cc2 cc2Var = this.a;
        cc2Var.getClass();
        if (this.b.y) {
            int i2 = bVar.D;
            if (i2 != -1 && i2 > 2) {
                String str = bVar.n;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (jya.a >= 32 && (tb2Var2 = cc2Var.g) != null && tb2Var2.c) {
                            }
                        default:
                            if (jya.a >= 32) {
                                break;
                            }
                            return false;
                    }
                } else if (jya.a >= 32 || (tb2Var = cc2Var.g) == null || !tb2Var.c || !tb2Var.d() || !cc2Var.g.e() || !cc2Var.g.b(cc2Var.f425h, bVar)) {
                    return false;
                }
            }
        }
        return true;
    }
}
