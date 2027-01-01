package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hm0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailV2Activity b;

    public /* synthetic */ hm0(BindEmailV2Activity bindEmailV2Activity, int i2) {
        this.a = i2;
        this.b = bindEmailV2Activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BindEmailV2Activity bindEmailV2Activity = this.b;
        switch (i2) {
            case 0:
                int i3 = BindEmailV2Activity.G;
                ((v69) obj).getClass();
                ((t6) bindEmailV2Activity.C()).q.setBackground(BindEmailV2Activity.K());
                break;
            default:
                Lazy lazy = bindEmailV2Activity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = BindEmailV2Activity.G;
                int i5 = uIStatus == null ? -1 : km0.$EnumSwitchMapping$0[uIStatus.ordinal()];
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
