package defpackage;

import com.applovin.impl.o4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ o4 b;

    public /* synthetic */ c6c(o4 o4Var, int i2) {
        this.a = i2;
        this.b = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        o4 o4Var = this.b;
        switch (i2) {
            case 0:
                o4Var.g();
                break;
            default:
                o4Var.f();
                break;
        }
    }
}
