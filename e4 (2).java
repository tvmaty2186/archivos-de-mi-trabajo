package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e4 extends Lambda implements Function0 {
    public final /* synthetic */ j4 a;
    public final /* synthetic */ Activity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(j4 j4Var, Activity activity) {
        super(0);
        this.a = j4Var;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.g.a.set("iaf", true);
        this.a.f.a(this.b, new c9("playtime_login_onboarding_declined", d9.USER));
        RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException = new RewardsConnectRegistrationFailureException(new Exception("User cancelled."));
        ArrayList arrayList = this.a.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((RewardsConnectRegistrationListener) obj).onFailure(rewardsConnectRegistrationFailureException);
        }
        this.a.k.clear();
        this.a.b();
        return Unit.a;
    }
}
