package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.points.VipPointsHistoryActivity;
import com.newleaf.app.android.victor.profile.points.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hhb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipPointsHistoryActivity b;

    public /* synthetic */ hhb(VipPointsHistoryActivity vipPointsHistoryActivity, int i2) {
        this.a = i2;
        this.b = vipPointsHistoryActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VipPointsHistoryActivity vipPointsHistoryActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = VipPointsHistoryActivity.F;
                return new ihb(vipPointsHistoryActivity, 4, R.layout.foot_view_no_more_data_layout);
            case 1:
                int i4 = VipPointsHistoryActivity.F;
                vipPointsHistoryActivity.finish();
                return Unit.a;
            default:
                int i5 = VipPointsHistoryActivity.F;
                ((a) vipPointsHistoryActivity.D()).j(true);
                return Unit.a;
        }
    }
}
