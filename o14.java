package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o14 extends o04 {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ FrameLayout b;

    public o14(q14 q14Var, Fragment fragment, FrameLayout frameLayout) {
        this.a = fragment;
        this.b = frameLayout;
    }

    @Override // defpackage.o04
    public final void d(w wVar, Fragment fragment, View view) {
        if (fragment == this.a) {
            wVar.h0(this);
            q14.a(view, this.b);
        }
    }
}
