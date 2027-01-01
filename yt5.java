package defpackage;

import androidx.recyclerview.widget.q;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yt5 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t00 f4656i;

    public yt5(ju1 ju1Var) {
        xt5 xt5Var = new xt5(this);
        oz6 oz6Var = new oz6(this, 4);
        synchronized (c94.b) {
            try {
                if (c94.c == null) {
                    c94.c = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        t00 t00Var = new t00(oz6Var, new j8c(c94.c, ju1Var, false));
        this.f4656i = t00Var;
        t00Var.d.add(xt5Var);
    }

    public final Object a(int i2) {
        return this.f4656i.f.get(i2);
    }

    public final void b(List list, Runnable runnable) {
        this.f4656i.b(list, runnable);
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f4656i.f.size();
    }
}
