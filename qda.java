package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qda extends u69 implements Runnable {
    public final long g;

    public qda(long j, ContinuationImpl continuationImpl) {
        super(continuationImpl, continuationImpl.getContext());
        this.g = j;
    }

    @Override // kotlinx.coroutines.d
    public final String i0() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.i0());
        sb.append("(timeMillis=");
        return js1.j(sb, this.g, ')');
    }

    @Override // java.lang.Runnable
    public final void run() {
        l8c.k(this.e);
        D(new TimeoutCancellationException("Timed out waiting for " + this.g + " ms", this));
    }
}
