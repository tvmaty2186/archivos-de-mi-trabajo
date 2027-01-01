package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g4 implements RewardsConnectRegistrationListener {
    public final /* synthetic */ j4 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ boolean c;

    public g4(j4 j4Var, Activity activity, boolean z) {
        this.a = j4Var;
        this.b = activity;
        this.c = z;
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException) {
        rewardsConnectRegistrationFailureException.getClass();
        j4 j4Var = this.a;
        int i2 = 0;
        j4Var.j = false;
        j4Var.g.a.set("iaf", true);
        ArrayList arrayList = this.a.k;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((RewardsConnectRegistrationListener) obj).onFailure(rewardsConnectRegistrationFailureException);
        }
        this.a.k.clear();
        this.a.f.a(this.b, new c9("playtime_login_cancelled_by_the_user", d9.USER));
        if (!this.c) {
            dd ddVar = this.a.f3053h;
            Activity activity = this.b;
            ddVar.getClass();
            activity.getClass();
            ddVar.a(activity, u6.g, u6.f3065h);
        }
        this.a.b();
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        j0 j0Var = this.a.c;
        j0Var.a.set("iua", true);
        j0Var.b = true;
        this.a.g.a.set("iaf", true);
        ArrayList arrayList = this.a.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((RewardsConnectRegistrationListener) obj).onSuccess();
        }
        this.a.k.clear();
        this.a.f.a(this.b, new c9("playtime_login_screen_registration", d9.USER));
        if (!this.c) {
            dd ddVar = this.a.f3053h;
            Activity activity = this.b;
            ddVar.getClass();
            activity.getClass();
            ddVar.a(activity, u6.e, u6.f);
        }
        this.a.b();
    }
}
