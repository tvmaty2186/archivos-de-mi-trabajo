package defpackage;

import androidx.compose.ui.graphics.painter.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kn0 extends a {
    public final wl g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3509i;
    public int j = 1;
    public final long k;
    public float l;
    public od1 m;

    public kn0(wl wlVar, long j, long j2) {
        int i2;
        int i3;
        this.g = wlVar;
        this.f3508h = j;
        this.f3509i = j2;
        int i4 = c05.c;
        if (((int) (j >> 32)) < 0 || ((int) (j & 4294967295L)) < 0 || (i2 = (int) (j2 >> 32)) < 0 || (i3 = (int) (j2 & 4294967295L)) < 0 || i2 > wlVar.a.getWidth() || i3 > wlVar.a.getHeight()) {
            zg0.p("Failed requirement.");
            throw null;
        }
        this.k = j2;
        this.l = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean b(float f) {
        this.l = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean e(od1 od1Var) {
        this.m = od1Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kn0) {
            kn0 kn0Var = (kn0) obj;
            if (Intrinsics.b(this.g, kn0Var.g)) {
                long j = kn0Var.f3508h;
                int i2 = c05.c;
                if (this.f3508h == j && j05.a(this.f3509i, kn0Var.f3509i) && this.j == kn0Var.j) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final long h() {
        return w34.a0(this.k);
    }

    public final int hashCode() {
        int iHashCode = this.g.hashCode() * 31;
        int i2 = c05.c;
        return Integer.hashCode(this.j) + y02.c(y02.c(iHashCode, 31, this.f3508h), 31, this.f3509i);
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final void i(h03 h03Var) {
        h03Var.getClass();
        h03.i(h03Var, this.g, this.f3508h, this.f3509i, w34.a(m96.c(mm9.d(h03Var.c())), m96.c(mm9.b(h03Var.c()))), this.l, this.m, this.j, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.g);
        sb.append(", srcOffset=");
        sb.append((Object) c05.a(this.f3508h));
        sb.append(", srcSize=");
        sb.append((Object) j05.b(this.f3509i));
        sb.append(", filterQuality=");
        int i2 = this.j;
        if (i2 == 0) {
            str = "None";
        } else if (i2 == 1) {
            str = "Low";
        } else if (i2 == 2) {
            str = "Medium";
        } else {
            str = i2 == 3 ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
