package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f28 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final int f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2731i;

    public f28(long j, long j2, long j3, long j4, boolean z, int i2, boolean z2, ArrayList arrayList, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = i2;
        this.g = z2;
        this.f2730h = arrayList;
        this.f2731i = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f28) {
            f28 f28Var = (f28) obj;
            if (this.a == f28Var.a && this.b == f28Var.b && vc7.a(this.c, f28Var.c) && vc7.a(this.d, f28Var.d) && this.e == f28Var.e && this.f == f28Var.f && this.g == f28Var.g && this.f2730h.equals(f28Var.f2730h) && vc7.a(this.f2731i, f28Var.f2731i)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        int iC = y02.c(Long.hashCode(this.a) * 31, 31, this.b);
        int i2 = vc7.e;
        int iC2 = y02.c(y02.c(iC, 31, this.c), 31, this.d);
        boolean z = this.e;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int iD = ij6.d(this.f, (iC2 + r3) * 31, 31);
        boolean z2 = this.g;
        return Long.hashCode(this.f2731i) + ((this.f2730h.hashCode() + ((iD + (z2 ? 1 : z2)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) b28.a(this.a));
        sb.append(", uptime=");
        sb.append(this.b);
        sb.append(", positionOnScreen=");
        sb.append((Object) vc7.f(this.c));
        sb.append(", position=");
        sb.append((Object) vc7.f(this.d));
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", type=");
        int i2 = this.f;
        if (i2 == 1) {
            str = "Touch";
        } else if (i2 == 2) {
            str = "Mouse";
        } else if (i2 != 3) {
            str = i2 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", issuesEnterExit=");
        sb.append(this.g);
        sb.append(", historical=");
        sb.append(this.f2730h);
        sb.append(", scrollDelta=");
        sb.append((Object) vc7.f(this.f2731i));
        sb.append(')');
        return sb.toString();
    }
}
