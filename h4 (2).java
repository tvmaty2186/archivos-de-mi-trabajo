package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.passkey.PasskeyClient;
import io.adjoe.passkey.PasskeyData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h4 extends Lambda implements Function0 {
    public final /* synthetic */ j4 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(j4 j4Var, Activity activity, boolean z) {
        super(0);
        this.a = j4Var;
        this.b = activity;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.f.a(this.b, new c9("playtime_login_onboarding_accepted", d9.USER));
        j4 j4Var = this.a;
        q4 q4Var = j4Var.a;
        Activity activity = this.b;
        g4 g4Var = new g4(j4Var, activity, this.c);
        q4Var.getClass();
        activity.getClass();
        cf cfVar = q4Var.b;
        cfVar.getClass();
        String str = cfVar.a.get("f");
        cf cfVar2 = q4Var.b;
        cfVar2.getClass();
        String str2 = cfVar2.a.get("g");
        PasskeyData passkeyData = q4Var.c.b;
        if (passkeyData != null) {
            PasskeyClient.DefaultImpls.login$default(q4Var.a, activity, null, str, null, str2, new m4(new k4(g4Var)), new l4(q4Var, activity, str, str2, g4Var), 10, null);
        } else {
            q4Var.a.register(activity, str, str2, passkeyData != null ? passkeyData.getUuid() : null, new n4(q4Var), new o4(q4Var, g4Var), new p4(g4Var));
        }
        return Unit.a;
    }
}
