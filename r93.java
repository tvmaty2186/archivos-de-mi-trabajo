package defpackage;

import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r93 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EnterEmailActivity b;

    public /* synthetic */ r93(EnterEmailActivity enterEmailActivity, int i2) {
        this.a = i2;
        this.b = enterEmailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EnterEmailActivity enterEmailActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EnterEmailActivity.F;
                return new xw5(enterEmailActivity);
            default:
                int i4 = EnterEmailActivity.F;
                enterEmailActivity.finish();
                return Unit.a;
        }
    }
}
