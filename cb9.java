package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cb9 extends ca9 {
    public final /* synthetic */ AtomicReferenceArray g;

    public cb9(long j, cb9 cb9Var, int i2) {
        super(j, cb9Var, i2);
        this.g = new AtomicReferenceArray(bb9.f);
    }

    @Override // defpackage.ca9
    public final int j() {
        return bb9.f;
    }

    @Override // defpackage.ca9
    public final void k(int i2, CoroutineContext coroutineContext) {
        this.g.set(i2, bb9.e);
        l();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.e + ", hashCode=" + hashCode() + ']';
    }
}
