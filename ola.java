package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ola {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public r9a r;
    public String t;
    public String u;
    public int f = -1;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3819h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3820i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(ola olaVar) {
        int i2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (olaVar != null) {
            if (!this.c && olaVar.c) {
                this.b = olaVar.b;
                this.c = true;
            }
            if (this.f3819h == -1) {
                this.f3819h = olaVar.f3819h;
            }
            if (this.f3820i == -1) {
                this.f3820i = olaVar.f3820i;
            }
            if (this.a == null && (str = olaVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = olaVar.f;
            }
            if (this.g == -1) {
                this.g = olaVar.g;
            }
            if (this.n == -1) {
                this.n = olaVar.n;
            }
            if (this.o == null && (alignment2 = olaVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = olaVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = olaVar.q;
            }
            if (this.j == -1) {
                this.j = olaVar.j;
                this.k = olaVar.k;
            }
            if (this.r == null) {
                this.r = olaVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = olaVar.s;
            }
            if (this.t == null) {
                this.t = olaVar.t;
            }
            if (this.u == null) {
                this.u = olaVar.u;
            }
            if (!this.e && olaVar.e) {
                this.d = olaVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i2 = olaVar.m) == -1) {
                return;
            }
            this.m = i2;
        }
    }
}
