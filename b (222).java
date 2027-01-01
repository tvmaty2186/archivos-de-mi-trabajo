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
public final class b {

    @NotNull
    public static final A$b Companion = new A$b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f1633h = {null, null, w.INSTANCE.serializer(), H.INSTANCE.serializer(), null, null, null};
    public final boolean a;
    public final int b;
    public final w c;
    public final H d;
    public final long e;
    public final dpa f;
    public final kd1 g;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class C0322b {
        @NotNull
        public final KSerializer serializer() {
            return r.a;
        }
    }

    public b(int i2, boolean z, dpa dpaVar, w wVar, H h2, kd1 kd1Var, dpa dpaVar2, kd1 kd1Var2) {
        if (31 != (i2 & 31)) {
            d94.R(i2, 31, a.b);
            throw null;
        }
        this.a = z;
        this.b = dpaVar.a;
        this.c = wVar;
        this.d = h2;
        this.e = kd1Var.a;
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = dpaVar2;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = kd1Var2;
        }
    }

    public b(w wVar, H h2, long j) {
        wVar.getClass();
        this.a = false;
        this.b = 10;
        this.c = wVar;
        this.d = h2;
        this.e = j;
        this.f = null;
        this.g = null;
    }
}
