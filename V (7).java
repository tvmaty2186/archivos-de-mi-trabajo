package io.adjoe.foundation;

import io.adjoe.johttp.Call;
import io.adjoe.johttp.JoHttp;
import io.adjoe.johttp.Request;
import io.adjoe.johttp.RetryPolicy;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyData;
import io.adjoe.passkey.api.RegisterFinishResponse;
import io.adjoe.passkey.api.RegistrationFinishRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class V extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ U0 b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Z z, U0 u0, Function1 function1, String str, Function1 function2, Function1 function3) {
        super(1);
        this.a = z;
        this.b = u0;
        this.c = function1;
        this.d = str;
        this.e = function2;
        this.f = function3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Credential was created successfully. Calling Registration finish...");
            logTrace.withTag(AbstractC3010b0.a);
            logTrace.withData("RewardsConnectUUID", this.b.b);
            logTrace.withData("ResponseJson", str);
            logTrace.log();
        }
        this.c.invoke(new PasskeyData(this.b.b));
        Z z = this.a;
        G g = z.b;
        String str2 = this.d;
        U0 u0 = this.b;
        T t = new T(z, u0, this.e);
        U u = new U(this.f);
        u0.getClass();
        str.getClass();
        JoHttp joHttp = (JoHttp) g.c.getValue();
        Request.Companion companion = Request.INSTANCE;
        String str3 = u0.b;
        String str4 = u0.d;
        str.getClass();
        RegistrationFinishRequest registrationFinishRequest = new RegistrationFinishRequest(str3, str4, str, str2, null);
        Call call = new Call(joHttp, companion.post(companion.stringToUrl("https://rewardsconnect.net/v1/rewards-connect/passkey/registration/finish"), new r(C3037p.a, registrationFinishRequest)), RegisterFinishResponse.class, null, 8, null);
        call.onSuccess(new C3042s(g, t));
        call.onFailure(new C3044t(g, u));
        call.withRetry(RetryPolicy.INSTANCE.exponential(3)).enqueue();
        return Unit.a;
    }
}
