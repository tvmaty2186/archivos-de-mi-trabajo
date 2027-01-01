package io.reactivex.internal.operators.flowable;

import defpackage.e1a;
import defpackage.yo1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum FlowableInternalHelper$RequestMax implements yo1 {
    INSTANCE;

    @Override // defpackage.yo1
    public void accept(e1a e1aVar) throws Exception {
        e1aVar.request(Long.MAX_VALUE);
    }
}
