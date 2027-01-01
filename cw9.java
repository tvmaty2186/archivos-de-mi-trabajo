package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.floatview.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class cw9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ cw9(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                HandlerThread handlerThread = cVar.g;
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 1:
                if (cVar.j != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - cVar.j;
                    zy5 zy5Var = zy5.a;
                    Lazy lazy = q.a;
                    long j = q.f;
                    StringBuilder sbR = ij6.r(jCurrentTimeMillis, "FlowProgressAnimator doOnPause(),offsetTime-->", ", acc==>");
                    sbR.append(j);
                    zy5Var.f("StatisticsTask", sbR.toString());
                    cVar.b(jCurrentTimeMillis);
                    cVar.j = 0L;
                }
                return Unit.a;
            default:
                zy5.a.f("StatisticsTask", "FlowProgressAnimator doOnEnd");
                yt9 yt9Var = cVar.n;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                cVar.n = null;
                if (!cVar.e()) {
                    Lazy lazy2 = q.a;
                    if (q.e() != null && !cVar.l) {
                        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = cVar.m;
                        if (test3WatchTaskFloatChildView != null) {
                            test3WatchTaskFloatChildView.i();
                        }
                        if (q.h()) {
                            cVar.l = true;
                        }
                    }
                }
                cVar.c();
                return Unit.a;
        }
    }
}
