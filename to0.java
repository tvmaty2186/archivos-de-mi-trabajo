package defpackage;

import android.os.Build;
import com.newleaf.app.android.victor.profile.wallet.BonusValidityRecordActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class to0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BonusValidityRecordActivity b;

    public /* synthetic */ to0(BonusValidityRecordActivity bonusValidityRecordActivity, int i2) {
        this.a = i2;
        this.b = bonusValidityRecordActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BonusValidityRecordActivity bonusValidityRecordActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = BonusValidityRecordActivity.H;
                bonusValidityRecordActivity.finish();
                break;
            default:
                if (Build.VERSION.SDK_INT < 33) {
                    bonusValidityRecordActivity.F.b(c94.p(bonusValidityRecordActivity));
                } else {
                    bonusValidityRecordActivity.E.b("android.permission.POST_NOTIFICATIONS");
                }
                break;
        }
        return Unit.a;
    }
}
