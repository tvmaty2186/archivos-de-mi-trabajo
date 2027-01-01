package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3044t extends Lambda implements Function1 {
    public final /* synthetic */ G a;
    public final /* synthetic */ U b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3044t(G g, U u) {
        super(1);
        this.a = g;
        this.b = u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HttpError httpError = (HttpError) obj;
        httpError.getClass();
        JoeLogger joeLogger = this.a.b;
        if (joeLogger != null) {
            JoeLogger.Log logWarn = joeLogger.warn("Registration finish failed");
            logWarn.withTag(AbstractC3010b0.a, AbstractC3010b0.c);
            logWarn.withError(httpError);
            logWarn.log();
        }
        this.b.invoke(httpError);
        return Unit.a;
    }
}
