package defpackage;

import android.os.Build;
import androidx.activity.result.ActivityResult;
import com.newleaf.app.android.victor.profile.wallet.bill.BillRecordActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class sk0 implements ne7, y9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BillRecordActivity b;

    public /* synthetic */ sk0(BillRecordActivity billRecordActivity, int i2) {
        this.a = i2;
        this.b = billRecordActivity;
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        int i2 = BillRecordActivity.H;
        ((a) this.b.D()).j((3 & 1) != 0, false);
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        int i2 = this.a;
        ed8 ed8Var = ed8.a;
        BillRecordActivity billRecordActivity = this.b;
        switch (i2) {
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = BillRecordActivity.H;
                if (Build.VERSION.SDK_INT >= 33) {
                    boolean zH = i7.h(billRecordActivity, "android.permission.POST_NOTIFICATIONS");
                    if (zBooleanValue) {
                        ((a) billRecordActivity.D()).f2310h.remove(ed8Var);
                    } else if (!zH) {
                        billRecordActivity.G.b(c94.p(billRecordActivity));
                    }
                }
                break;
            default:
                int i4 = BillRecordActivity.H;
                ((ActivityResult) obj).getClass();
                if (c94.b(billRecordActivity)) {
                    ((a) billRecordActivity.D()).f2310h.remove(ed8Var);
                }
                break;
        }
    }
}
