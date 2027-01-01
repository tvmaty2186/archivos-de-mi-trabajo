package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class s {

    @NotNull
    public static final com.moloco.sdk.internal.ortb.model.b.C0322b Companion = new com.moloco.sdk.internal.ortb.model.b.C0322b();
    public final boolean a;
    public final String b;
    public final String c;
    public final Boolean d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return x0.a;
        }
    }

    public s(int i2, boolean z, String str, String str2, Boolean bool) {
        if (3 != (i2 & 3)) {
            d94.R(i2, 3, r.b);
            throw null;
        }
        this.a = z;
        this.b = str;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i2 & 8) == 0) {
            this.d = Boolean.FALSE;
        } else {
            this.d = bool;
        }
    }
}
