package defpackage;

import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l8a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Test3WatchTaskFloatChildView b;

    public /* synthetic */ l8a(Test3WatchTaskFloatChildView test3WatchTaskFloatChildView, int i2) {
        this.a = i2;
        this.b = test3WatchTaskFloatChildView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = this.b;
        switch (i2) {
            case 0:
                int i3 = Test3WatchTaskFloatChildView.o;
                if (test3WatchTaskFloatChildView.g()) {
                    Lazy lazy = q.a;
                    test3WatchTaskFloatChildView.r(q.m());
                }
                break;
            case 1:
                int i4 = Test3WatchTaskFloatChildView.o;
                test3WatchTaskFloatChildView.r(false);
                break;
            default:
                Test3WatchTaskFloatChildView.a(test3WatchTaskFloatChildView);
                break;
        }
    }
}
