package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.email.EmailLoginActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n63 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailLoginActivity b;

    public /* synthetic */ n63(EmailLoginActivity emailLoginActivity, int i2) {
        this.a = i2;
        this.b = emailLoginActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EmailLoginActivity emailLoginActivity = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = emailLoginActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = EmailLoginActivity.F;
                int i4 = uIStatus == null ? -1 : p63.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i4 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i4 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            default:
                int i5 = EmailLoginActivity.F;
                ((v69) obj).getClass();
                ((q7) emailLoginActivity.C()).q.setBackground(EmailLoginActivity.K());
                break;
        }
        return Unit.a;
    }
}
