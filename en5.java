package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class en5 {
    public final String a;
    public final long b;
    public final long c;
    public final in5 d;
    public final List e;
    public final boolean f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f2697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2698i;
    public final dn5 j;
    public final String k;
    public final Map l;

    public en5(String str, long j, long j2, in5 in5Var, List list, boolean z, List list2, Map map, boolean z2, dn5 dn5Var, String str2, Map map2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        map.getClass();
        str2.getClass();
        map2.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = in5Var;
        this.e = list;
        this.f = z;
        this.g = list2;
        this.f2697h = map;
        this.f2698i = z2;
        this.j = dn5Var;
        this.k = str2;
        this.l = map2;
    }

    public final dn5 a() {
        return this.j;
    }

    public final long b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.f2698i;
    }

    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en5)) {
            return false;
        }
        en5 en5Var = (en5) obj;
        return Intrinsics.b(this.a, en5Var.a) && this.b == en5Var.b && this.c == en5Var.c && this.d.equals(en5Var.d) && Intrinsics.b(this.e, en5Var.e) && this.f == en5Var.f && Intrinsics.b(this.g, en5Var.g) && Intrinsics.b(this.f2697h, en5Var.f2697h) && this.f2698i == en5Var.f2698i && Intrinsics.b(this.j, en5Var.j) && Intrinsics.b(this.k, en5Var.k) && Intrinsics.b(this.l, en5Var.l);
    }

    public final in5 f() {
        return this.d;
    }

    public final boolean g() {
        return this.f;
    }

    public final List h() {
        return this.g;
    }

    public final int hashCode() {
        int iA = qub.a(dv9.b(this.f2697h, dv9.a(qub.a(dv9.a((this.d.hashCode() + y02.c(y02.c(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g), 31), 31, this.f2698i);
        dn5 dn5Var = this.j;
        return this.l.hashCode() + y02.d((iA + (dn5Var == null ? 0 : dn5Var.hashCode())) * 31, 31, this.k);
    }

    public final List i() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LagEvidence(id=");
        sb.append(this.a);
        sb.append(", occurredAtMs=");
        sb.append(this.b);
        sb.append(", durationMs=");
        sb.append(this.c);
        sb.append(", policy=");
        sb.append(this.d);
        sb.append(", samples=");
        sb.append(this.e);
        sb.append(", recovered=");
        sb.append(this.f);
        sb.append(", sampleCounts=");
        sb.append(this.g);
        sb.append(", allThreads=");
        sb.append(this.f2697h);
        sb.append(", monitorDelayed=");
        sb.append(this.f2698i);
        sb.append(", captureControl=");
        sb.append(this.j);
        sb.append(", threadSnapshotStatus=");
        sb.append(this.k);
        sb.append(", mainLooper=");
        return jl5.l(sb, this.l, ')');
    }
}
