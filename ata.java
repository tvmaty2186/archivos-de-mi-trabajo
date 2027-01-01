package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ata extends ns1 {
    public static final ata b = new ata();

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        pa2.c.b.h(runnable, true, false);
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        abc.r(i2);
        return i2 >= j8a.d ? this : super.h0(i2);
    }

    @Override // defpackage.ns1
    public final void n(CoroutineContext coroutineContext, Runnable runnable) {
        pa2.c.b.h(runnable, true, true);
    }

    @Override // defpackage.ns1
    public final String toString() {
        return "Dispatchers.IO";
    }
}
