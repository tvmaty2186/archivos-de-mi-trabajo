package io.adjoe.executor;

import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p extends Lambda implements Function0 {
    public final /* synthetic */ Function0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Function0 function0) {
        super(0);
        this.a = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            this.a.invoke();
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (CancellationException unused3) {
        }
        return Unit.a;
    }
}
