package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentDialog$State;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zx8 {
    public final FragmentActivity a;
    public final ReportBean b;
    public final nc8 c;
    public final SubscriptionCouponInfo d;
    public final int e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4782i;

    public zx8(FragmentActivity fragmentActivity, ReportBean reportBean, nc8 nc8Var, SubscriptionCouponInfo subscriptionCouponInfo, int i2, String str, String str2) {
        fragmentActivity.getClass();
        nc8Var.getClass();
        subscriptionCouponInfo.getClass();
        this.a = fragmentActivity;
        this.b = reportBean;
        this.c = nc8Var;
        this.d = subscriptionCouponInfo;
        this.e = i2;
        this.f = str;
        this.g = str2;
        this.f4782i = "";
    }

    public static final void a(zx8 zx8Var) {
        if (zx8Var.c()) {
            new t31(zx8Var.a, ResumeSubscriptionPaymentDialog$State.PAYMENT_FAILED, new yx8(zx8Var, 4), new yx8(zx8Var, 5)).show();
            zx8Var.d("switch_card_failed_show", null);
        }
    }

    public static final void b(zx8 zx8Var) {
        if (zx8Var.c()) {
            new t31(zx8Var.a, ResumeSubscriptionPaymentDialog$State.REQUEST_FAILED, new yx8(zx8Var, 0), new yx8(zx8Var, 1)).show();
            zx8Var.d("early_restore_failed_show", null);
        }
    }

    public final boolean c() {
        FragmentActivity fragmentActivity = this.a;
        return (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) ? false : true;
    }

    public final void d(String str, String str2) {
        t57.h(str, this.e, this.d, this.b, this.f, this.g, str2);
    }
}
