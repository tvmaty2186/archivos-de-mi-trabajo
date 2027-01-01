package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xh6 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ yh6 a;

    public xh6(yh6 yh6Var) {
        this.a = yh6Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
