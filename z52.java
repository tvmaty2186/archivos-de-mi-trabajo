package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class z52 {
    public final b a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a30 f4695i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public z52(b bVar, int i2, int i3, int i4, int i5, int i6, int i7, int i8, a30 a30Var, boolean z, boolean z2, boolean z3) {
        this.a = bVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.f4694h = i8;
        this.f4695i = a30Var;
        this.j = z;
        this.k = z2;
        this.l = z3;
    }

    public final m3 a() {
        boolean z = this.c == 1;
        m3 m3Var = new m3();
        m3Var.a = this.g;
        m3Var.b = this.e;
        m3Var.c = this.f;
        m3Var.d = this.l;
        m3Var.e = z;
        m3Var.f = this.f4694h;
        return m3Var;
    }
}
