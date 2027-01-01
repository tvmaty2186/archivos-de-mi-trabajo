package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class isb extends r34 {
    public final /* synthetic */ int m;
    public final /* synthetic */ ksb n;

    public /* synthetic */ isb(ksb ksbVar, int i2) {
        this.m = i2;
        this.n = ksbVar;
    }

    @Override // defpackage.jdb
    public final void c() {
        View view;
        int i2 = this.m;
        ksb ksbVar = this.n;
        switch (i2) {
            case 0:
                if (ksbVar.p && (view = ksbVar.f3524h) != null) {
                    view.setTranslationY(0.0f);
                    ksbVar.e.setTranslationY(0.0f);
                }
                ksbVar.e.setVisibility(8);
                ksbVar.e.setTransitioning(false);
                ksbVar.t = null;
                pz pzVar = ksbVar.l;
                if (pzVar != null) {
                    pzVar.f(ksbVar.k);
                    ksbVar.k = null;
                    ksbVar.l = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = ksbVar.d;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = d7b.a;
                    p6b.c(actionBarOverlayLayout);
                }
                break;
            default:
                ksbVar.t = null;
                ksbVar.e.requestLayout();
                break;
        }
    }
}
