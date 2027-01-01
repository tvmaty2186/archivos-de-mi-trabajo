package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class q {

    @NotNull
    public static final a.b Companion = new a.b();
    public final boolean a;
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return t0.a;
        }
    }

    public q(int i2, String str, boolean z) {
        if (3 != (i2 & 3)) {
            d94.R(i2, 3, p.b);
            throw null;
        }
        this.a = z;
        this.b = str;
    }
}
