package defpackage;

import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.login.k0;
import com.facebook.z;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.login.a;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.controller.c;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class df implements z {
    public WeakReference a;

    public void a(c cVar) {
        cVar.getClass();
        AdView adView = (AdView) this.a.get();
        if (adView == null || !adView.f.c(true)) {
            return;
        }
        mq5.b(adView.b, "notifyAdLoaded", false, new Object[0]);
        fra.a(new ye(adView, 4));
    }

    public void b(c cVar, eb3 eb3Var) {
        cVar.getClass();
        eb3Var.getClass();
        AdView adView = (AdView) this.a.get();
        if (adView == null || !adView.f.c(false)) {
            return;
        }
        mq5.b(adView.b, "notifyAdFailToLoad - %s", true, eb3Var);
        fra.a(new ze(adView, eb3Var, 0));
    }

    @Override // com.facebook.z
    public void onCancel() {
        LoginNewActivity loginNewActivity = (LoginNewActivity) this.a.get();
        if (loginNewActivity != null) {
            rea.h(loginNewActivity, R.string.login_cancel);
        }
        zy5.a.e("--000--", "--facebook login onCancel--");
    }

    @Override // com.facebook.z
    public void onSuccess(Object obj) {
        k0 k0Var = (k0) obj;
        WeakReference weakReference = this.a;
        zy5 zy5Var = zy5.a;
        AccessToken accessToken = k0Var.a;
        zy5Var.f("--000--", "--facebook login onSuccess--  " + accessToken.getUserId());
        LoginNewActivity loginNewActivity = (LoginNewActivity) weakReference.get();
        if (loginNewActivity != null) {
            if (!accessToken.isExpired()) {
                int i2 = LoginNewActivity.L;
                ((a) loginNewActivity.D()).m(accessToken);
                return;
            }
            LoginNewActivity loginNewActivity2 = (LoginNewActivity) weakReference.get();
            if (loginNewActivity2 != null) {
                rea.i(loginNewActivity2, ji1.o(R.string.login_fail));
            }
            com.newleaf.app.android.victor.report.kissreport.c.r(lt8.a, "facebook login token is null or isExpired: " + k0Var, "facebook login token is null or isExpired: " + k0Var, "binding", null, null, 120);
            zy5Var.e("--000--", "--facebook login token is null or isExpired -- " + k0Var);
        }
    }

    @Override // com.facebook.z
    public void s(FacebookException facebookException) {
        LoginNewActivity loginNewActivity = (LoginNewActivity) this.a.get();
        if (loginNewActivity != null) {
            rea.i(loginNewActivity, ji1.o(R.string.login_fail));
        }
        com.newleaf.app.android.victor.report.kissreport.c.r(lt8.a, jl5.h("facebook login onError: ", facebookException.getMessage()), jl5.h("facebook login onError: ", facebookException.getMessage()), "binding", null, null, 120);
        zy5.a.e("--000--", "--facebook login onError-- " + facebookException.getMessage());
    }
}
