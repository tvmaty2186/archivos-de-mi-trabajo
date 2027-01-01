package io.adjoe.foundation;

import io.adjoe.johttp.Response;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.api.RegisterFinishResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3042s extends Lambda implements Function1 {
    public final /* synthetic */ G a;
    public final /* synthetic */ T b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3042s(G g, T t) {
        super(1);
        this.a = g;
        this.b = t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        JoeLogger joeLogger = this.a.b;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Successfully called registration finish");
            logTrace.withTag(AbstractC3010b0.a, AbstractC3010b0.c);
            logTrace.log();
        }
        this.b.invoke(((RegisterFinishResponse) response.getBody()).a);
        return Unit.a;
    }
}
