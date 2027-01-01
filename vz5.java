package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.e;
import com.facebook.g0;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.internal.g;
import com.facebook.internal.h;
import com.facebook.login.f0;
import com.facebook.login.i0;
import com.facebook.login.j;
import com.facebook.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.login.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vz5 implements l14 {
    public final /* synthetic */ LoginNewActivity a;

    public /* synthetic */ vz5(LoginNewActivity loginNewActivity) {
        this.a = loginNewActivity;
    }

    @Override // defpackage.l14
    public void a(Bundle bundle) {
        int i2 = LoginNewActivity.L;
        boolean z = bundle.getBoolean("result_switch_account", false);
        LoginNewActivity loginNewActivity = this.a;
        UpdateUidPopupInfo updateUidPopupInfo = loginNewActivity.H;
        if (updateUidPopupInfo != null) {
            if (z) {
                ((a) loginNewActivity.D()).q(updateUidPopupInfo.getLoginParam());
                return;
            }
            ((xw5) loginNewActivity.F.getValue()).dismiss();
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_CANCEL).post("");
            loginNewActivity.finish();
        }
    }

    public void b() {
        int i2 = LoginNewActivity.L;
        h hVar = new h();
        LoginNewActivity loginNewActivity = this.a;
        loginNewActivity.E = hVar;
        AccessToken.Companion.getClass();
        AccessToken accessTokenD = e.d();
        if (accessTokenD != null && !accessTokenD.isExpired()) {
            ((a) loginNewActivity.D()).m(accessTokenD);
            return;
        }
        f0 f0Var = i0.f924i;
        final i0 i0VarA = f0Var.a();
        h hVar2 = loginNewActivity.E;
        final df dfVar = new df();
        dfVar.a = new WeakReference(loginNewActivity);
        if (hVar2 == null) {
            g0.f("Unexpected CallbackManager, please use the provided Factory.");
            return;
        }
        int requestCode = CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode();
        g gVar = new g() { // from class: com.facebook.login.e0
            @Override // com.facebook.internal.g
            public final boolean a(int i3, Intent intent) {
                i0VarA.f(i3, intent, dfVar);
                return true;
            }
        };
        hVar2.a.put(Integer.valueOf(requestCode), gVar);
        i0 i0VarA2 = f0Var.a();
        ArrayList arrayListE = cd1.e("public_profile", "email");
        int size = arrayListE.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListE.get(i3);
            i3++;
            String str = (String) obj;
            f0 f0Var2 = i0.f924i;
            if (f0.b(str)) {
                g0.f(yz0.h("Cannot pass a publish or manage permission (", str, ") to a request for read authorization"));
                return;
            }
        }
        i0VarA2.g(new q(loginNewActivity), i0VarA2.a(new j(arrayListE)));
    }
}
