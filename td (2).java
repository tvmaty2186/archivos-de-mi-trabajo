package io.adjoe.core.net;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class td {
    public final fe a(Context context) {
        fe feVar;
        context.getClass();
        fe feVar2 = fe.d;
        if (feVar2 != null) {
            return feVar2;
        }
        synchronized (this) {
            feVar = fe.d;
            if (feVar == null) {
                feVar = new fe(context);
                fe.d = feVar;
            }
        }
        return feVar;
    }
}
