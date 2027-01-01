package io.adjoe.foundation;

import io.adjoe.johttp.Response;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.api.LoginStartResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3056z extends Lambda implements Function1 {
    public final /* synthetic */ G a;
    public final /* synthetic */ Q b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3056z(G g, Q q) {
        super(1);
        this.a = g;
        this.b = q;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        JoeLogger joeLogger = this.a.b;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Successfully called login start");
            logTrace.withTag(AbstractC3010b0.b, AbstractC3010b0.c);
            logTrace.log();
        }
        Q q = this.b;
        LoginStartResponse loginStartResponse = (LoginStartResponse) response.getBody();
        q.invoke(new J0(loginStartResponse.a.a, loginStartResponse.b));
        return Unit.a;
    }
}
