package defpackage;

import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zr5 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ zr5(int i2, Function1 function1) {
        this.a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(Intrinsics.b(((bs5) obj).a, function1));
            case 1:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                int i3 = ResumeSubscriptionModuleView.d;
                subscriptionCouponInfo.getClass();
                if (function1 != null) {
                    function1.invoke(subscriptionCouponInfo);
                }
                return Unit.a;
            case 2:
                function1.invoke(obj);
                return obj;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    function1.invoke(1);
                } else {
                    function1.invoke(2);
                }
                return Unit.a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    function1.invoke(1);
                } else {
                    function1.invoke(2);
                }
                return Unit.a;
        }
    }
}
