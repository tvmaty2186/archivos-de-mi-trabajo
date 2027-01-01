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
public final class m {

    @NotNull
    public static final F$b Companion = new F$b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f1641h = {null, null, null, w.INSTANCE.serializer(), H.INSTANCE.serializer(), null, null};
    public final int a;
    public final int b;
    public final int c;
    public final w d;
    public final H e;
    public final long f;
    public final kd1 g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return l0.a;
        }
    }

    public m(int i2, dpa dpaVar, dpa dpaVar2, dpa dpaVar3, w wVar, H h2, kd1 kd1Var, kd1 kd1Var2) {
        if (63 != (i2 & 63)) {
            d94.R(i2, 63, l.b);
            throw null;
        }
        this.a = dpaVar.a;
        this.b = dpaVar2.a;
        this.c = dpaVar3.a;
        this.d = wVar;
        this.e = h2;
        this.f = kd1Var.a;
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = kd1Var2;
        }
    }

    public m(w wVar, H h2, long j) {
        wVar.getClass();
        h2.getClass();
        this.a = 5;
        this.b = 10;
        this.c = 30;
        this.d = wVar;
        this.e = h2;
        this.f = j;
        this.g = null;
    }
}
