package defpackage;

import java.util.ArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c28 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f400i;
    public final ArrayList j;
    public wo1 k;

    public c28(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, boolean z3, int i2, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = z2;
        this.f399h = i2;
        this.f400i = j6;
        wo1 wo1Var = new wo1();
        wo1Var.a = z3;
        wo1Var.b = z3;
        this.k = wo1Var;
    }

    public final void a() {
        wo1 wo1Var = this.k;
        wo1Var.b = true;
        wo1Var.a = true;
    }

    public final boolean b() {
        wo1 wo1Var = this.k;
        return wo1Var.b || wo1Var.a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) b28.a(this.a));
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append((Object) vc7.f(this.c));
        sb.append(", pressed=");
        sb.append(this.d);
        sb.append(", previousUptimeMillis=");
        sb.append(this.e);
        sb.append(", previousPosition=");
        sb.append((Object) vc7.f(this.f));
        sb.append(", previousPressed=");
        sb.append(this.g);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i2 = this.f399h;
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
        sb.append(", historical=");
        Object obj = this.j;
        if (obj == null) {
            obj = EmptyList.INSTANCE;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) vc7.f(this.f400i));
        sb.append(')');
        return sb.toString();
    }

    public c28(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, int i2, ArrayList arrayList, long j6) {
        this(j, j2, j3, z, j4, j5, z2, false, i2, j6);
        this.j = arrayList;
    }
}
