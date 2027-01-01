package io.ktor.utils.io;

import defpackage.as1;
import defpackage.e94;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/CloseToken;", "", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloseToken {
    public final Throwable a;

    public CloseToken(Throwable th) {
        this.a = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Throwable a(Function1 function1) {
        function1.getClass();
        Throwable th = this.a;
        if (th == 0) {
            return null;
        }
        if (th instanceof as1) {
            return ((as1) th).createCopy();
        }
        return th instanceof CancellationException ? e94.a(((CancellationException) th).getMessage(), th) : (Throwable) function1.invoke(th);
    }
}
