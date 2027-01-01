package io.adjoe.core.net;

import android.app.Activity;
import android.graphics.Color;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.R;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v9 extends Lambda implements Function0 {
    public final /* synthetic */ aa a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ RewardsConnectRegistrationListener d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(aa aaVar, Activity activity, boolean z, RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        super(0);
        this.a = aaVar;
        this.b = activity;
        this.c = z;
        this.d = rewardsConnectRegistrationListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        cd cdVar = (cd) this.a.b.getValue();
        Activity activity = this.b;
        boolean z = this.c;
        u9 u9Var = new u9(this.d);
        j4 j4Var = (j4) cdVar;
        j4Var.getClass();
        activity.getClass();
        if (!j4Var.d.get("config_EnableRewardsConnect", false)) {
            u9Var.onFailure(new RewardsConnectRegistrationFailureException(new IllegalStateException("Rewards Connect is not enabled for your app. Contact adjoe TAM to find out if you are eligible to use Rewards Connect.")));
        } else if (j4Var.c.b) {
            u9Var.onSuccess();
        } else {
            p9 p9Var = new p9(u9Var, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_PASSKEY_REGISTER));
            j4Var.f.a(activity, new c9("playtime_login_flow_started", d9.USER));
            j4Var.k.add(p9Var);
            if (!j4Var.j) {
                j4Var.j = true;
                boolean z2 = j4Var.e.a.get("config_DisableRewardsConnectOnboardingScreen", false) || z;
                String str = j4Var.e.a.get("config_bundle_highlightColor");
                j4Var.g.a.set("iaf", false);
                if (z2) {
                    ((JoExecutorScope) g9.a.getValue()).cpu(new h4(j4Var, activity, true));
                } else {
                    int color = Color.parseColor("#390754");
                    if (str != null) {
                        try {
                            color = Color.parseColor(str);
                        } catch (Exception e) {
                            qub.r(((JoeLogger) e7.a.getValue()).warn("Error parsing color"), new LogTag[]{f7.g}, e);
                        }
                    }
                    AdjoeBottomSheetParam.Builder builder = new AdjoeBottomSheetParam.Builder();
                    String strLocalizedStringFor = j4Var.b.localizedStringFor(u6.a);
                    strLocalizedStringFor.getClass();
                    builder.a = strLocalizedStringFor;
                    String strLocalizedStringFor2 = j4Var.b.localizedStringFor(u6.b);
                    strLocalizedStringFor2.getClass();
                    builder.b = strLocalizedStringFor2;
                    builder.setPrimaryAction(j4Var.b.localizedStringFor(u6.c), true, new d4(j4Var, activity));
                    builder.setSecondaryAction(j4Var.b.localizedStringFor(u6.d), true, new f4(j4Var, activity));
                    builder.f3112i = color;
                    builder.l = false;
                    builder.f3111h = Integer.valueOf(R.drawable.rc_logo);
                    ((JoExecutorScope) g9.a.getValue()).ui(new c4(j4Var, activity, builder.build()));
                }
            }
        }
        return Unit.a;
    }
}
