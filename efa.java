package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class efa implements View.OnClickListener {
    public final n5 a;
    public final /* synthetic */ l b;

    public efa(l lVar) {
        this.b = lVar;
        Context context = lVar.a.getContext();
        CharSequence charSequence = lVar.f105h;
        n5 n5Var = new n5();
        n5Var.e = 4096;
        n5Var.g = 4096;
        n5Var.l = null;
        n5Var.m = null;
        n5Var.n = false;
        n5Var.o = false;
        n5Var.p = 16;
        n5Var.f3703i = context;
        n5Var.a = charSequence;
        this.a = n5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l lVar = this.b;
        Window.Callback callback = lVar.k;
        if (callback == null || !lVar.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.a);
    }
}
