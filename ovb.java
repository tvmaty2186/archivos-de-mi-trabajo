package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ovb {
    public final aa4 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    static {
        vy5.e("WorkTimer");
    }

    public ovb(aa4 aa4Var) {
        this.a = aa4Var;
    }

    public final void a(tub tubVar) {
        synchronized (this.d) {
            try {
                if (((nvb) this.b.remove(tubVar)) != null) {
                    vy5 vy5VarC = vy5.c();
                    Objects.toString(tubVar);
                    vy5VarC.getClass();
                    this.c.remove(tubVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
