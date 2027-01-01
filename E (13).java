package io.adjoe.foundation;

import io.adjoe.johttp.Response;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.api.RegistrationStartResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class E extends Lambda implements Function1 {
    public final /* synthetic */ G a;
    public final /* synthetic */ X b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(G g, X x) {
        super(1);
        this.a = g;
        this.b = x;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        JoeLogger joeLogger = this.a.b;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Successfully called registration start");
            logTrace.withTag(AbstractC3010b0.a, AbstractC3010b0.c);
            logTrace.log();
        }
        X x = this.b;
        RegistrationStartResponse registrationStartResponse = (RegistrationStartResponse) response.getBody();
        x.invoke(new U0(registrationStartResponse.b.a, registrationStartResponse.c, registrationStartResponse.d, registrationStartResponse.e));
        return Unit.a;
    }
}
