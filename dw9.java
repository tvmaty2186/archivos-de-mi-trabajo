package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.floatview.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class dw9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ dw9(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ((Animator) obj).getClass();
                if (cVar.j != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - cVar.j;
                    zy5 zy5Var = zy5.a;
                    Lazy lazy = q.a;
                    long j = q.f;
                    StringBuilder sbR = ij6.r(jCurrentTimeMillis, "doOnPause(),offsetTime-->", ", acc==>");
                    sbR.append(j);
                    zy5Var.f("StatisticsTask", sbR.toString());
                    cVar.b(jCurrentTimeMillis);
                    cVar.j = 0L;
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = cVar.m;
                if (zBooleanValue) {
                    if (test3WatchTaskFloatChildView != null) {
                        test3WatchTaskFloatChildView.m(false);
                    }
                } else if (test3WatchTaskFloatChildView != null) {
                    test3WatchTaskFloatChildView.m(true);
                }
                break;
        }
        return Unit.a;
    }
}
