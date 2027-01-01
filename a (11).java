package coil.request;

import androidx.lifecycle.LifecycleObserver;
import coil.b;
import defpackage.b46;
import defpackage.ds5;
import defpackage.fa4;
import defpackage.i;
import defpackage.keb;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.qu4;
import defpackage.vt4;
import defpackage.xh5;
import defpackage.yt9;
import defpackage.zu8;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends zu8 {
    public final b a;
    public final vt4 b;
    public final qu4 c;
    public final qr5 d;
    public final xh5 e;

    public a(b bVar, vt4 vt4Var, qu4 qu4Var, qr5 qr5Var, xh5 xh5Var) {
        this.a = bVar;
        this.b = vt4Var;
        this.c = qu4Var;
        this.d = qr5Var;
        this.e = xh5Var;
    }

    @Override // defpackage.zu8
    public final void a() {
        qu4 qu4Var = this.c;
        if (qu4Var.b.isAttachedToWindow()) {
            return;
        }
        keb kebVarC = i.c(qu4Var.b);
        a aVar = kebVarC.c;
        if (aVar != null) {
            qr5 qr5Var = aVar.d;
            aVar.e.h(null);
            qu4 qu4Var2 = aVar.c;
            if (qu4Var2 instanceof LifecycleObserver) {
                qr5Var.c(qu4Var2);
            }
            qr5Var.c(aVar);
        }
        kebVarC.c = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // defpackage.zu8
    public final void c() {
        qr5 qr5Var = this.d;
        qr5Var.a(this);
        qu4 qu4Var = this.c;
        if (qu4Var instanceof LifecycleObserver) {
            qu4 qu4Var2 = qu4Var;
            qr5Var.c(qu4Var2);
            qr5Var.a(qu4Var2);
        }
        keb kebVarC = i.c(qu4Var.b);
        a aVar = kebVarC.c;
        if (aVar != null) {
            qr5 qr5Var2 = aVar.d;
            aVar.e.h(null);
            qu4 qu4Var3 = aVar.c;
            if (qu4Var3 instanceof LifecycleObserver) {
                qr5Var2.c(qu4Var3);
            }
            qr5Var2.c(aVar);
        }
        kebVarC.c = this;
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        keb kebVarC = i.c(this.c.b);
        synchronized (kebVarC) {
            try {
                yt9 yt9Var = kebVarC.b;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                fa4 fa4Var = fa4.a;
                pa2 pa2Var = ow2.a;
                kebVarC.b = ki1.C(fa4Var, b46.a.e, null, new ViewTargetRequestManager$dispose$1(kebVarC, null), 2);
                kebVarC.a = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
