package io.adjoe.foundation;

import io.adjoe.johttp.Call;
import io.adjoe.johttp.JoHttp;
import io.adjoe.johttp.Request;
import io.adjoe.johttp.RequestKt;
import io.adjoe.johttp.RetryPolicy;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.api.LoginFinishRequest;
import io.adjoe.passkey.api.LoginFinishResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class O extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ J0 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Z z, String str, String str2, J0 j0, Function1 function1, Function1 function2) {
        super(1);
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = j0;
        this.e = function1;
        this.f = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Credential was fetched successfully. Calling Login finish...");
            logTrace.withTag(AbstractC3010b0.b);
            logTrace.withData("ResponseJson", str);
            logTrace.log();
        }
        Z z = this.a;
        G g = z.b;
        String str2 = this.b;
        String str3 = this.c;
        J0 j0 = this.d;
        M m = new M(z, this.e);
        N n = new N(this.f);
        j0.getClass();
        str.getClass();
        JoHttp joHttp = (JoHttp) g.c.getValue();
        Request.Companion companion = Request.INSTANCE;
        String str4 = j0.b;
        str.getClass();
        LoginFinishRequest loginFinishRequest = new LoginFinishRequest(str4, str3, str, null);
        Request requestPost = companion.post(companion.stringToUrl("https://rewardsconnect.net/v1/rewards-connect/passkey/login/finish"), new C3031m(C3027k.a, loginFinishRequest));
        if (str2 != null) {
            requestPost = RequestKt.withHeader(requestPost, "Adjoe-SDKHash", str2);
        }
        Call call = new Call(joHttp, requestPost, LoginFinishResponse.class, null, 8, null);
        call.onSuccess(new C3033n(g, m));
        call.onFailure(new C3035o(g, n));
        call.withRetry(RetryPolicy.INSTANCE.exponential(3)).enqueue();
        return Unit.a;
    }
}
