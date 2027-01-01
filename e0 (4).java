package kotlinx.coroutines.flow;

import defpackage.bs3;
import defpackage.ek9;
import defpackage.f1a;
import defpackage.gha;
import defpackage.gr3;
import defpackage.gs3;
import defpackage.ij6;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e0 implements ek9 {
    public final long a;

    public e0(long j) {
        this.a = j;
        if (j >= 0) {
            return;
        }
        gha.i(ij6.l(j, "replayExpiration(", " ms) cannot be negative"));
        throw null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e0) && this.a == ((e0) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a) + (Long.hashCode(0L) * 31);
    }

    @Override // defpackage.ek9
    public final gr3 i(f1a f1aVar) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this, null);
        int i2 = gs3.a;
        return e.g(new bs3(new kotlinx.coroutines.flow.internal.d(startedWhileSubscribed$command$1, f1aVar, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), new StartedWhileSubscribed$command$2(null), 0));
    }

    public final String toString() {
        ListBuilder listBuilder = new ListBuilder(2);
        long j = this.a;
        if (j < Long.MAX_VALUE) {
            listBuilder.add("replayExpiration=" + j + "ms");
        }
        return ij6.i(')', CollectionsKt.U(listBuilder.build(), null, null, null, null, 63), new StringBuilder("SharingStarted.WhileSubscribed("));
    }
}
