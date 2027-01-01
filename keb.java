package defpackage;

import android.os.Looper;
import android.view.View;
import androidx.lifecycle.LifecycleObserver;
import coil.request.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class keb implements View.OnAttachStateChangeListener {
    public v57 a;
    public yt9 b;
    public a c;
    public boolean d;

    public final synchronized v57 a() {
        v57 v57Var = this.a;
        if (v57Var != null && Intrinsics.b(Looper.myLooper(), Looper.getMainLooper()) && this.d) {
            this.d = false;
            return v57Var;
        }
        yt9 yt9Var = this.b;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.b = null;
        v57 v57Var2 = new v57(17);
        this.a = v57Var2;
        return v57Var2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        a aVar = this.c;
        if (aVar == null) {
            return;
        }
        this.d = true;
        aVar.a.b(aVar.b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a aVar = this.c;
        if (aVar != null) {
            qr5 qr5Var = aVar.d;
            aVar.e.h(null);
            qu4 qu4Var = aVar.c;
            if (qu4Var instanceof LifecycleObserver) {
                qr5Var.c(qu4Var);
            }
            qr5Var.c(aVar);
        }
    }
}
