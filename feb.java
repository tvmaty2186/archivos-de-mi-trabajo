package defpackage;

import android.view.View;
import android.view.ViewStub;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class feb implements ViewStub.OnInflateListener {
    public final /* synthetic */ geb a;

    public feb(geb gebVar) {
        this.a = gebVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        geb gebVar = this.a;
        gebVar.d = view;
        ((w7b) gebVar.c).getClass();
        gebVar.b = z02.a.b(viewStub.getLayoutResource(), view);
        gebVar.a = null;
        ((w7b) gebVar.c).k();
        ((w7b) gebVar.c).d();
    }
}
