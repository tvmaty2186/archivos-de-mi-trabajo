package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v63 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailPasswordSettingActivity b;

    public /* synthetic */ v63(EmailPasswordSettingActivity emailPasswordSettingActivity, int i2) {
        this.a = i2;
        this.b = emailPasswordSettingActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EmailPasswordSettingActivity emailPasswordSettingActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailPasswordSettingActivity.F;
                ((v69) obj).getClass();
                try {
                    View view = ((t7) emailPasswordSettingActivity.C()).q;
                    view.getClass();
                    yzb.J(view);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                Lazy lazy = emailPasswordSettingActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = EmailPasswordSettingActivity.F;
                int i5 = uIStatus == null ? -1 : z63.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i5 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i5 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
        }
        return Unit.a;
    }
}
