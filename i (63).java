package com.moloco.sdk.internal;

import com.moloco.sdk.c5;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements h {
    public final c5 a;
    public final com.moloco.sdk.internal.services.events.a b;
    public final com.moloco.sdk.internal.services.x c;
    public final Lazy d = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 2));

    public i(c5 c5Var, com.moloco.sdk.internal.services.events.a aVar, com.moloco.sdk.internal.services.x xVar) {
        this.a = c5Var;
        this.b = aVar;
        this.c = xVar;
    }

    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }
}
