package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.myprops.history.PropsHistoryActivity;
import com.newleaf.app.android.victor.profile.myprops.history.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class xa8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PropsHistoryActivity b;

    public /* synthetic */ xa8(PropsHistoryActivity propsHistoryActivity, int i2) {
        this.a = i2;
        this.b = propsHistoryActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        PropsHistoryActivity propsHistoryActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = PropsHistoryActivity.F;
                return new ya8(propsHistoryActivity, 4, R.layout.foot_view_no_more_data_layout);
            case 1:
                int i4 = PropsHistoryActivity.F;
                propsHistoryActivity.finish();
                return Unit.a;
            default:
                int i5 = PropsHistoryActivity.F;
                ((a) propsHistoryActivity.D()).j(true);
                return Unit.a;
        }
    }
}
