package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class cf6 implements xo1 {
    public final /* synthetic */ u13 a;
    public final /* synthetic */ ew5 b;
    public final /* synthetic */ xd6 c;
    public final /* synthetic */ IOException d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ cf6(u13 u13Var, ew5 ew5Var, xd6 xd6Var, IOException iOException, boolean z) {
        this.a = u13Var;
        this.b = ew5Var;
        this.c = xd6Var;
        this.d = iOException;
        this.e = z;
    }

    @Override // defpackage.xo1
    public final void accept(Object obj) {
        kf6 kf6Var = (kf6) obj;
        u13 u13Var = this.a;
        kf6Var.c(u13Var.a, u13Var.b, this.b, this.c, this.d, this.e);
    }
}
