package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class u {

    @NotNull
    public static final c.b Companion = new c.b();
    public final boolean a;
    public final boolean b;
    public final String c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return b1.a;
        }
    }

    public u(String str, int i2, boolean z, boolean z2) {
        if (1 != (i2 & 1)) {
            d94.R(i2, 1, t.b);
            throw null;
        }
        this.a = z;
        if ((i2 & 2) == 0) {
            this.b = true;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public u() {
        this.a = false;
        this.b = true;
        this.c = null;
    }
}
