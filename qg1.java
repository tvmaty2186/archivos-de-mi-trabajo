package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qg1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t01 b;

    public /* synthetic */ qg1(t01 t01Var, int i2) {
        this.a = i2;
        this.b = t01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        t01 t01Var = this.b;
        switch (i2) {
            case 0:
                ((ng1) t01Var.e).invoke(new IOException("downloadUrl is empty"));
                break;
            default:
                ((ed0) t01Var.b).a = null;
                ((ng1) t01Var.e).invoke(new IOException("disk cache is null"));
                break;
        }
    }
}
