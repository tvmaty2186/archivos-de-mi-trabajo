package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.gc9;
import defpackage.ly;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class k {

    @NotNull
    public static final E$b Companion = new E$b();
    public static final KSerializer[] b = {new ly(y.a, 0)};
    public final List a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return h0.a;
        }
    }

    public k(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.a = list;
        } else {
            d94.R(i2, 1, j.b);
            throw null;
        }
    }

    public k(ArrayList arrayList) {
        this.a = arrayList;
    }
}
