package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements View.OnAttachStateChangeListener {
    public final /* synthetic */ y a;
    public final /* synthetic */ s b;

    public r(s sVar, y yVar) {
        this.b = sVar;
        this.a = yVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        y yVar = this.a;
        Fragment fragment = yVar.c;
        yVar.i();
        h.j((ViewGroup) fragment.mView.getParent(), this.b.a).i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
