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
public final class d0 {

    @NotNull
    public static final g.b Companion = new g.b();
    public static final KSerializer[] b = {new ly(j.a, 0)};
    public final List a;

    public d0(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.a = list;
        } else {
            d94.R(i2, 1, c0.b);
            throw null;
        }
    }

    public d0(ArrayList arrayList) {
        this.a = arrayList;
    }
}
