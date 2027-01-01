package com.newleaf.app.android.victor.paylib.resume;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.util.c;
import defpackage.nc8;
import defpackage.rea;
import defpackage.t57;
import defpackage.xw5;
import defpackage.zx8;
import kotlin.Lazy;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static void a(FragmentActivity fragmentActivity, SubscriptionCouponInfo subscriptionCouponInfo, ReportBean reportBean, int i2, nc8 nc8Var, String str, String str2, Integer num) {
        fragmentActivity.getClass();
        subscriptionCouponInfo.getClass();
        nc8Var.getClass();
        t57.i("entrance_click", i2, subscriptionCouponInfo, reportBean, str, str2, 64);
        String order_id = subscriptionCouponInfo.getOrder_id();
        if (order_id == null) {
            order_id = "";
        }
        String str3 = order_id;
        if (StringsKt.V(str3)) {
            t57.h("early_restore_failed", i2, subscriptionCouponInfo, reportBean, str, str2, "order_id_empty");
            rea.h(fragmentActivity, R.string.purchase_failed);
            return;
        }
        zx8 zx8Var = new zx8(fragmentActivity, reportBean, nc8Var, subscriptionCouponInfo, i2, str, str2);
        xw5 xw5Var = new xw5(fragmentActivity);
        xw5Var.show();
        Lazy lazy = c.a;
        c.c(androidx.lifecycle.b.a(fragmentActivity), "api/video/store/resumeSubscriptionPause", new ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1(xw5Var, zx8Var, str3, num, null), new ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2(str3, num, xw5Var, zx8Var, null));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    public static void b(FragmentActivity fragmentActivity, SubscriptionCouponInfo subscriptionCouponInfo, ReportBean reportBean, int i2, nc8 nc8Var, int i3) {
        if ((i3 & 8) != 0) {
            Integer payMode = reportBean != null ? reportBean.getPayMode() : null;
            if (payMode != null && payMode.intValue() == 1) {
                i2 = 2;
            } else if (payMode != null && payMode.intValue() == 2) {
                i2 = 5;
            } else if (payMode != null && payMode.intValue() == 4) {
                i2 = 4;
            } else if (payMode != null && payMode.intValue() == 5) {
                i2 = 3;
            } else {
                i2 = 2;
            }
        }
        a(fragmentActivity, subscriptionCouponInfo, reportBean, i2, nc8Var, null, null, 1);
    }
}
