package io.bidmachine.util.visibilitytracking;

import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.b46;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import io.bidmachine.util.e;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        c cVar = this.a;
        uq1 uq1Var = cVar.f3280i;
        WeakReference weakReference = cVar.j;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            e.i(view, cVar.d);
        }
        if (cVar.e.get() && !cVar.f.compareAndSet(false, true)) {
            return true;
        }
        kotlinx.coroutines.c.d(uq1Var.a);
        pa2 pa2Var = ow2.a;
        ki1.C(uq1Var, b46.a.e, null, new VisibilityTrackerImpl$processOnPreDraw$1(cVar, null), 2);
        return true;
    }
}
