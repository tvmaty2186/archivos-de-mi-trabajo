package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jra extends ns1 {
    public static final jra b = new jra();

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        rwb rwbVar = (rwb) coroutineContext.get(rwb.b);
        if (rwbVar != null) {
            rwbVar.a = true;
        } else {
            zg0.v("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.ns1
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
