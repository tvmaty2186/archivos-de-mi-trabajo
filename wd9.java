package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity;
import com.newleaf.app.android.victor.hall.series.second.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wd9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SeriesSecondActivity b;

    public /* synthetic */ wd9(SeriesSecondActivity seriesSecondActivity, int i2) {
        this.a = i2;
        this.b = seriesSecondActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        SeriesSecondActivity seriesSecondActivity = this.b;
        switch (i2) {
            case 0:
                hr7 hr7Var = (hr7) obj;
                int i3 = SeriesSecondActivity.G;
                hr7Var.getClass();
                ((c) seriesSecondActivity.D()).l("click", hr7Var);
                break;
            case 1:
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = SeriesSecondActivity.G;
                int i5 = uIStatus == null ? -1 : yd9.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i5 == 1) {
                    ((ma) seriesSecondActivity.C()).q.k();
                } else if (i5 == 2) {
                    ((ma) seriesSecondActivity.C()).q.h();
                } else if (i5 == 3 || i5 == 4) {
                    if (((c) seriesSecondActivity.D()).g.isEmpty()) {
                        ((ma) seriesSecondActivity.C()).q.i();
                    } else {
                        ((ma) seriesSecondActivity.C()).q.f();
                    }
                    rea.g(R.string.network_exception_des);
                } else if (i5 != 5) {
                    ((ma) seriesSecondActivity.C()).q.f();
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            default:
                hr7 hr7Var2 = (hr7) obj;
                int i6 = SeriesSecondActivity.G;
                hr7Var2.getClass();
                ((c) seriesSecondActivity.D()).l("show", hr7Var2);
                break;
        }
        return Unit.a;
    }
}
