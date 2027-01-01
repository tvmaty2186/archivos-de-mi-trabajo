package defpackage;

import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ws8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReportActivity b;

    public /* synthetic */ ws8(ReportActivity reportActivity, int i2) {
        this.a = i2;
        this.b = reportActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ReportActivity reportActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = ReportActivity.L;
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((fu8) reportActivity.D()).m);
                observableListMultiTypeAdapter.register(zt8.class, (ItemViewDelegate) new bt8(reportActivity));
                observableListMultiTypeAdapter.register(ot8.class, (ItemViewDelegate) new at8(reportActivity));
                return observableListMultiTypeAdapter;
            case 1:
                int i4 = ReportActivity.L;
                reportActivity.finish();
                return Unit.a;
            default:
                int i5 = ReportActivity.L;
                reportActivity.M();
                return Unit.a;
        }
    }
}
