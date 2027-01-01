package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pla {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public s9a r;
    public int f = -1;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3891h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3892i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(pla plaVar) {
        int i2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (plaVar != null) {
            if (!this.c && plaVar.c) {
                this.b = plaVar.b;
                this.c = true;
            }
            if (this.f3891h == -1) {
                this.f3891h = plaVar.f3891h;
            }
            if (this.f3892i == -1) {
                this.f3892i = plaVar.f3892i;
            }
            if (this.a == null && (str = plaVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = plaVar.f;
            }
            if (this.g == -1) {
                this.g = plaVar.g;
            }
            if (this.n == -1) {
                this.n = plaVar.n;
            }
            if (this.o == null && (alignment2 = plaVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = plaVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = plaVar.q;
            }
            if (this.j == -1) {
                this.j = plaVar.j;
                this.k = plaVar.k;
            }
            if (this.r == null) {
                this.r = plaVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = plaVar.s;
            }
            if (!this.e && plaVar.e) {
                this.d = plaVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i2 = plaVar.m) == -1) {
                return;
            }
            this.m = i2;
        }
    }
}
