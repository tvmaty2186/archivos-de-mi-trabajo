package com.moloco.sdk.internal.ortb.model;

import android.graphics.Color;
import defpackage.dpa;
import defpackage.gc9;
import defpackage.in7;
import defpackage.kd1;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class i0 {

    @NotNull
    public static final k.b Companion = new k.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final KSerializer[] f1639i = {null, null, null, null, w.INSTANCE.serializer(), H.INSTANCE.serializer(), null, null};
    public final String a;
    public final boolean b;
    public final int c;
    public final Integer d;
    public final w e;
    public final H f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1640h;

    public /* synthetic */ i0(int i2, String str, boolean z, dpa dpaVar, Integer num, w wVar, H h2, kd1 kd1Var, kd1 kd1Var2) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = true;
        } else {
            this.b = z;
        }
        this.c = (i2 & 4) == 0 ? 30 : dpaVar.a;
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i2 & 16) == 0) {
            this.e = w.Right;
        } else {
            this.e = wVar;
        }
        if ((i2 & 32) == 0) {
            this.f = H.Top;
        } else {
            this.f = h2;
        }
        this.g = (i2 & 64) == 0 ? in7.b(Color.parseColor("#FF4285f4")) : kd1Var.a;
        this.f1640h = (i2 & 128) == 0 ? in7.b(Color.parseColor("#FFFFFFFF")) : kd1Var2.a;
    }
}
