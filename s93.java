package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s93 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EnterEmailActivity b;

    public /* synthetic */ s93(EnterEmailActivity enterEmailActivity, int i2) {
        this.a = i2;
        this.b = enterEmailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EnterEmailActivity enterEmailActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EnterEmailActivity.F;
                ((v69) obj).getClass();
                try {
                    View view = ((w7) enterEmailActivity.C()).q;
                    view.getClass();
                    yzb.J(view);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                Lazy lazy = enterEmailActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = EnterEmailActivity.F;
                int i5 = uIStatus == null ? -1 : t93.$EnumSwitchMapping$0[uIStatus.ordinal()];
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
