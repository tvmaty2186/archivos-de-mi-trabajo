package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.record.RecordListActivity;
import com.newleaf.app.android.victor.profile.record.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class uo8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecordListActivity b;

    public /* synthetic */ uo8(RecordListActivity recordListActivity, int i2) {
        this.a = i2;
        this.b = recordListActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        RecordListActivity recordListActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = RecordListActivity.F;
                return new vo8(recordListActivity, 4, R.layout.foot_view_no_more_data_layout);
            case 1:
                int i4 = RecordListActivity.F;
                recordListActivity.finish();
                return Unit.a;
            default:
                int i5 = RecordListActivity.F;
                ((a) recordListActivity.D()).j(true);
                return Unit.a;
        }
    }
}
