package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.dpa;
import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class o {

    @NotNull
    public static final G$b Companion = new G$b();
    public static final KSerializer[] d = {null, w.INSTANCE.serializer(), H.INSTANCE.serializer()};
    public final int a;
    public final w b;
    public final H c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return p0.a;
        }
    }

    public o(int i2, dpa dpaVar, w wVar, H h2) {
        if (7 != (i2 & 7)) {
            d94.R(i2, 7, n.b);
            throw null;
        }
        this.a = dpaVar.a;
        this.b = wVar;
        this.c = h2;
    }
}
