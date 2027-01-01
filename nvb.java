package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nvb implements Runnable {
    public final ovb a;
    public final tub b;

    public nvb(ovb ovbVar, tub tubVar) {
        this.a = ovbVar;
        this.b = tubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.d) {
            try {
                if (((nvb) this.a.b.remove(this.b)) != null) {
                    vc2 vc2Var = (vc2) this.a.c.remove(this.b);
                    if (vc2Var != null) {
                        tub tubVar = this.b;
                        vy5 vy5VarC = vy5.c();
                        Objects.toString(tubVar);
                        vy5VarC.getClass();
                        vc2Var.f4375h.execute(new uc2(vc2Var, 0));
                    }
                } else {
                    vy5 vy5VarC2 = vy5.c();
                    Objects.toString(this.b);
                    vy5VarC2.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
