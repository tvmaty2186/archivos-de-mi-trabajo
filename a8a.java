package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a8a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ar1 b;
    public final /* synthetic */ b8a c;
    public final /* synthetic */ ph6 d;

    public /* synthetic */ a8a(ar1 ar1Var, b8a b8aVar, ph6 ph6Var, int i2) {
        this.a = i2;
        this.b = ar1Var;
        this.c = b8aVar;
        this.d = ph6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ph6 ph6Var = this.d;
        b8a b8aVar = this.c;
        ar1 ar1Var = this.b;
        switch (i2) {
            case 0:
                try {
                    b8a b8aVar2 = (b8a) ar1Var.a(b8aVar);
                    if (b8aVar2 == null) {
                        ph6Var.m(null);
                    } else {
                        z7a z7aVar = new z7a(ph6Var, 1);
                        b8a b8aVar3 = b8a.g;
                        b8aVar2.a(z7aVar, jr0.f3418h);
                    }
                } catch (CancellationException unused) {
                    ph6Var.k();
                    return;
                } catch (Exception e) {
                    ph6Var.l(e);
                    return;
                }
                break;
            default:
                try {
                    ph6Var.m(ar1Var.a(b8aVar));
                } catch (CancellationException unused2) {
                    ph6Var.k();
                    return;
                } catch (Exception e2) {
                    ph6Var.l(e2);
                    return;
                }
                break;
        }
    }
}
