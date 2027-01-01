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
public final class f0 {

    @NotNull
    public static final i.b Companion = new i.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f1636h = {null, null, null, w.INSTANCE.serializer(), H.INSTANCE.serializer(), null, null};
    public final String a;
    public final String b;
    public final int c;
    public final w d;
    public final H e;
    public final long f;
    public final kd1 g;

    public f0(int i2, String str, String str2, dpa dpaVar, w wVar, H h2, kd1 kd1Var, kd1 kd1Var2) {
        if (61 != (i2 & 61)) {
            d94.R(i2, 61, e0.b);
            throw null;
        }
        this.a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = dpaVar.a;
        this.d = wVar;
        this.e = h2;
        this.f = kd1Var.a;
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = kd1Var2;
        }
    }
}
