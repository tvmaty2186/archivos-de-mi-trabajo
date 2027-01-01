package defpackage;

import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jr1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContinuousWatchView2 b;

    public /* synthetic */ jr1(ContinuousWatchView2 continuousWatchView2, int i2) {
        this.a = i2;
        this.b = continuousWatchView2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ContinuousWatchView2 continuousWatchView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = ContinuousWatchView2.M;
                continuousWatchView2.t();
                return Unit.a;
            case 1:
                int i4 = ContinuousWatchView2.M;
                return new kr1(continuousWatchView2, 0);
            default:
                int i5 = ContinuousWatchView2.M;
                continuousWatchView2.t();
                return Unit.a;
        }
    }
}
