package defpackage;

import android.view.View;
import android.widget.RelativeLayout;
import com.newleaf.app.android.victor.player.dialog.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hv7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ hv7(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                boolean zR = aVar.r();
                dy7 dy7Var = aVar.c;
                if (!zR) {
                    rv.S("PlayView", "[LevelTag] showNormalLevelTagWhenReady first anchor failed, wait preDraw retry");
                    RelativeLayout relativeLayout = dy7Var.s;
                    relativeLayout.getClass();
                    gf7.a(relativeLayout, new iv7(relativeLayout, aVar, 4));
                } else {
                    dy7Var.r.q.setVisibility(0);
                }
                break;
            case 1:
                if (!aVar.p()) {
                    RelativeLayout relativeLayout2 = aVar.c.s;
                    relativeLayout2.getClass();
                    gf7.a(relativeLayout2, new iv7(relativeLayout2, aVar, 2));
                } else {
                    View view = aVar.r;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }
                break;
            case 2:
                if (!aVar.r()) {
                    RelativeLayout relativeLayout3 = aVar.c.s;
                    relativeLayout3.getClass();
                    gf7.a(relativeLayout3, new iv7(relativeLayout3, aVar, 1));
                }
                break;
            case 3:
                boolean zQ = aVar.q();
                dy7 dy7Var2 = aVar.c;
                if (!zQ) {
                    RelativeLayout relativeLayout4 = dy7Var2.s;
                    relativeLayout4.getClass();
                    gf7.a(relativeLayout4, new iv7(relativeLayout4, aVar, 3));
                } else {
                    dy7Var2.C.setVisibility(0);
                }
                break;
            default:
                if (!aVar.q()) {
                    RelativeLayout relativeLayout5 = aVar.c.s;
                    relativeLayout5.getClass();
                    gf7.a(relativeLayout5, new iv7(relativeLayout5, aVar, 0));
                }
                break;
        }
    }
}
