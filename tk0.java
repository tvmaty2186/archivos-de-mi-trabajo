package defpackage;

import android.os.Build;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.wallet.bill.BillRecordActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class tk0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BillRecordActivity b;

    public /* synthetic */ tk0(BillRecordActivity billRecordActivity, int i2) {
        this.a = i2;
        this.b = billRecordActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BillRecordActivity billRecordActivity = this.b;
        switch (i2) {
            case 0:
                if (Build.VERSION.SDK_INT < 33) {
                    billRecordActivity.G.b(c94.p(billRecordActivity));
                } else {
                    billRecordActivity.F.b("android.permission.POST_NOTIFICATIONS");
                }
                return Unit.a;
            case 1:
                int i3 = BillRecordActivity.H;
                billRecordActivity.finish();
                return Unit.a;
            case 2:
                int i4 = BillRecordActivity.H;
                return new wk0(billRecordActivity, 4, R.layout.foot_view_no_more_data_layout);
            default:
                int i5 = BillRecordActivity.H;
                ((a) billRecordActivity.D()).j((3 & 1) != 0, false);
                return Unit.a;
        }
    }
}
