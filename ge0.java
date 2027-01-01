package defpackage;

import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.view.floatview.BaseFloatView;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ge0 implements e92 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ge0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        bt1 bt1Var;
        int i2 = this.a;
        Object obj = this.b;
        ds5Var.getClass();
        switch (i2) {
            case 0:
                ((BaseFloatView) obj).l();
                break;
            case 1:
                yu2 yu2Var = (yu2) obj;
                yu2Var.j.clear();
                yu2Var.l.clear();
                if (yu2Var.k) {
                    Lazy lazy = bia.b;
                    bh7.u().e(yu2Var.m);
                    yu2Var.k = false;
                }
                break;
            default:
                VoteCountDownText voteCountDownText = (VoteCountDownText) obj;
                if (voteCountDownText.f1932h != null) {
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        bt1Var = (bt1) js1.g(1000, ab6Var.B());
                    } else {
                        bt1Var = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var);
                    }
                    dt1 dt1Var = voteCountDownText.f1932h;
                    dt1Var.getClass();
                    bt1Var.d(dt1Var);
                }
                break;
        }
    }
}
