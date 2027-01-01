package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.player.dialog.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class iv7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ a c;

    public /* synthetic */ iv7(View view, a aVar, int i2) {
        this.a = i2;
        this.b = view;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        a aVar = this.c;
        switch (i2) {
            case 0:
                if (!aVar.q()) {
                    a.b(aVar);
                    aVar.c.C.setVisibility(0);
                }
                break;
            case 1:
                if (!aVar.r()) {
                    aVar.g();
                    aVar.c.r.q.setVisibility(0);
                }
                break;
            case 2:
                if (!aVar.p()) {
                    aVar.e();
                    View view = aVar.r;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                } else {
                    View view2 = aVar.r;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                break;
            case 3:
                dy7 dy7Var = aVar.c;
                if (!aVar.q()) {
                    a.b(aVar);
                    dy7Var.C.setVisibility(0);
                } else {
                    dy7Var.C.setVisibility(0);
                }
                break;
            default:
                dy7 dy7Var2 = aVar.c;
                if (!aVar.r()) {
                    rv.S("PlayView", "[LevelTag] showNormalLevelTagWhenReady retry failed, fallback default layout");
                    aVar.g();
                    dy7Var2.r.q.setVisibility(0);
                } else {
                    dy7Var2.r.q.setVisibility(0);
                }
                break;
        }
    }
}
