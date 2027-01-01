package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bk {
    public final long a;
    public final kda b;
    public final int c;
    public final ye6 d;
    public final long e;
    public final kda f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ye6 f358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f359i;
    public final long j;

    public bk(long j, kda kdaVar, int i2, ye6 ye6Var, long j2, kda kdaVar2, int i3, ye6 ye6Var2, long j3, long j4) {
        this.a = j;
        this.b = kdaVar;
        this.c = i2;
        this.d = ye6Var;
        this.e = j2;
        this.f = kdaVar2;
        this.g = i3;
        this.f358h = ye6Var2;
        this.f359i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bk.class != obj.getClass()) {
            return false;
        }
        bk bkVar = (bk) obj;
        return this.a == bkVar.a && this.c == bkVar.c && this.e == bkVar.e && this.g == bkVar.g && this.f359i == bkVar.f359i && this.j == bkVar.j && hya.y(this.b, bkVar.b) && hya.y(this.d, bkVar.d) && hya.y(this.f, bkVar.f) && hya.y(this.f358h, bkVar.f358h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.f358h, Long.valueOf(this.f359i), Long.valueOf(this.j)});
    }
}
