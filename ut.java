package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ut extends r34 {
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;

    public /* synthetic */ ut(Object obj, int i2) {
        this.m = i2;
        this.n = obj;
    }

    @Override // defpackage.r34, defpackage.jdb
    public void a() {
        int i2 = this.m;
        Object obj = this.n;
        switch (i2) {
            case 0:
                ((du) ((c6) obj).b).v.setVisibility(0);
                break;
            case 1:
                du duVar = (du) obj;
                duVar.v.setVisibility(0);
                if (duVar.v.getParent() instanceof View) {
                    View view = (View) duVar.v.getParent();
                    WeakHashMap weakHashMap = d7b.a;
                    p6b.c(view);
                }
                break;
        }
    }

    @Override // defpackage.jdb
    public final void c() {
        int i2 = this.m;
        Object obj = this.n;
        switch (i2) {
            case 0:
                du duVar = (du) ((c6) obj).b;
                duVar.v.setAlpha(1.0f);
                duVar.y.d(null);
                duVar.y = null;
                break;
            case 1:
                du duVar2 = (du) obj;
                duVar2.v.setAlpha(1.0f);
                duVar2.y.d(null);
                duVar2.y = null;
                break;
            default:
                du duVar3 = (du) ((pz) obj).b;
                duVar3.v.setVisibility(8);
                PopupWindow popupWindow = duVar3.w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (duVar3.v.getParent() instanceof View) {
                    View view = (View) duVar3.v.getParent();
                    WeakHashMap weakHashMap = d7b.a;
                    p6b.c(view);
                }
                duVar3.v.e();
                duVar3.y.d(null);
                duVar3.y = null;
                ViewGroup viewGroup = duVar3.A;
                WeakHashMap weakHashMap2 = d7b.a;
                p6b.c(viewGroup);
                break;
        }
    }
}
