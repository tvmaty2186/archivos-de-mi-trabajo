package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.dpa;
import defpackage.gc9;
import defpackage.kd1;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class f {

    @NotNull
    public static final C$b Companion = new C$b();
    public static final KSerializer[] e = {null, w.INSTANCE.serializer(), H.INSTANCE.serializer(), null};
    public final int a;
    public final w b;
    public final H c;
    public final long d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return a0.a;
        }
    }

    public f(int i2, dpa dpaVar, w wVar, H h2, kd1 kd1Var) {
        if (15 != (i2 & 15)) {
            d94.R(i2, 15, e.b);
            throw null;
        }
        this.a = dpaVar.a;
        this.b = wVar;
        this.c = h2;
        this.d = kd1Var.a;
    }

    public f(w wVar, H h2, long j) {
        wVar.getClass();
        h2.getClass();
        this.a = 0;
        this.b = wVar;
        this.c = h2;
        this.d = j;
    }
}
