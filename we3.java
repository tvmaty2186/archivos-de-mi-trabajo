package defpackage;

import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class we3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExitRecommendV3Dialog b;

    public /* synthetic */ we3(ExitRecommendV3Dialog exitRecommendV3Dialog, int i2) {
        this.a = i2;
        this.b = exitRecommendV3Dialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ro5 ro5Var;
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2;
        RecyclerViewAtViewPager2 recyclerViewAtViewPager3;
        int i2 = this.a;
        ExitRecommendV3Dialog exitRecommendV3Dialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                try {
                    exitRecommendV3Dialog.m(true);
                    ro5 ro5Var2 = (ro5) exitRecommendV3Dialog.c;
                    if (ro5Var2 != null) {
                        ro5Var2.d.post(new ld2(12, ro5Var2, exitRecommendV3Dialog));
                    }
                    int i3 = exitRecommendV3Dialog.r;
                    ro5 ro5Var3 = (ro5) exitRecommendV3Dialog.c;
                    if (ro5Var3 != null && (recyclerViewAtViewPager3 = ro5Var3.u) != null) {
                        q adapter = recyclerViewAtViewPager3.getAdapter();
                        recyclerViewAtViewPager3.getRecycledViewPool().a();
                        recyclerViewAtViewPager3.setAdapter(null);
                        recyclerViewAtViewPager3.setAdapter(adapter);
                    }
                    if (i3 >= 0 && (ro5Var = (ro5) exitRecommendV3Dialog.c) != null && (recyclerViewAtViewPager2 = ro5Var.u) != null) {
                        recyclerViewAtViewPager2.post(new s20(exitRecommendV3Dialog, i3, 7));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                if (((Integer) obj).intValue() == exitRecommendV3Dialog.r) {
                    exitRecommendV3Dialog.B("book_click");
                }
                break;
        }
        return Unit.a;
    }
}
