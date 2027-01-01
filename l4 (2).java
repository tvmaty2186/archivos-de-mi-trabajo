package io.adjoe.core.net;

import android.app.Activity;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.passkey.PasskeyClient;
import io.adjoe.passkey.PasskeyData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l4 extends Lambda implements Function1 {
    public final /* synthetic */ q4 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ g4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(q4 q4Var, Activity activity, String str, String str2, g4 g4Var) {
        super(1);
        this.a = q4Var;
        this.b = activity;
        this.c = str;
        this.d = str2;
        this.e = g4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        qub.r(((JoeLogger) e7.a.getValue()).trace("User login attempt failed. Falling back to registration..."), new LogTag[]{f7.e}, exc);
        q4 q4Var = this.a;
        Activity activity = this.b;
        String str = this.c;
        String str2 = this.d;
        g4 g4Var = this.e;
        PasskeyClient passkeyClient = q4Var.a;
        PasskeyData passkeyData = q4Var.c.b;
        passkeyClient.register(activity, str, str2, passkeyData != null ? passkeyData.getUuid() : null, new n4(q4Var), new o4(q4Var, g4Var), new p4(g4Var));
        return Unit.a;
    }
}
