package defpackage;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ox3 implements ku0 {
    public static final ox3 G = new ox3(new nx3());
    public static final ho3 H = new ho3(16);
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public int F;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3848i;
    public final Metadata j;
    public final String k;
    public final String l;
    public final int m;
    public final List n;
    public final DrmInitData o;
    public final long p;
    public final int q;
    public final int r;
    public final float s;
    public final int t;
    public final float u;
    public final byte[] v;
    public final int w;
    public final qd1 x;
    public final int y;
    public final int z;

    public ox3(nx3 nx3Var) {
        this.a = nx3Var.a;
        this.b = nx3Var.b;
        this.c = iya.z(nx3Var.c);
        this.d = nx3Var.d;
        this.e = nx3Var.e;
        int i2 = nx3Var.f;
        this.f = i2;
        int i3 = nx3Var.g;
        this.g = i3;
        this.f3847h = i3 != -1 ? i3 : i2;
        this.f3848i = nx3Var.f3762h;
        this.j = nx3Var.f3763i;
        this.k = nx3Var.j;
        this.l = nx3Var.k;
        this.m = nx3Var.l;
        List list = nx3Var.m;
        this.n = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = nx3Var.n;
        this.o = drmInitData;
        this.p = nx3Var.o;
        this.q = nx3Var.p;
        this.r = nx3Var.q;
        this.s = nx3Var.r;
        int i4 = nx3Var.s;
        this.t = i4 == -1 ? 0 : i4;
        float f = nx3Var.t;
        this.u = f == -1.0f ? 1.0f : f;
        this.v = nx3Var.u;
        this.w = nx3Var.v;
        this.x = nx3Var.w;
        this.y = nx3Var.x;
        this.z = nx3Var.y;
        this.A = nx3Var.z;
        int i5 = nx3Var.A;
        this.B = i5 == -1 ? 0 : i5;
        int i6 = nx3Var.B;
        this.C = i6 != -1 ? i6 : 0;
        this.D = nx3Var.C;
        int i7 = nx3Var.D;
        if (i7 != 0 || drmInitData == null) {
            this.E = i7;
        } else {
            this.E = 1;
        }
    }

    public static String c(int i2) {
        return Integer.toString(12, 36) + "_" + Integer.toString(i2, 36);
    }

    public final nx3 a() {
        nx3 nx3Var = new nx3();
        nx3Var.a = this.a;
        nx3Var.b = this.b;
        nx3Var.c = this.c;
        nx3Var.d = this.d;
        nx3Var.e = this.e;
        nx3Var.f = this.f;
        nx3Var.g = this.g;
        nx3Var.f3762h = this.f3848i;
        nx3Var.f3763i = this.j;
        nx3Var.j = this.k;
        nx3Var.k = this.l;
        nx3Var.l = this.m;
        nx3Var.m = this.n;
        nx3Var.n = this.o;
        nx3Var.o = this.p;
        nx3Var.p = this.q;
        nx3Var.q = this.r;
        nx3Var.r = this.s;
        nx3Var.s = this.t;
        nx3Var.t = this.u;
        nx3Var.u = this.v;
        nx3Var.v = this.w;
        nx3Var.w = this.x;
        nx3Var.x = this.y;
        nx3Var.y = this.z;
        nx3Var.z = this.A;
        nx3Var.A = this.B;
        nx3Var.B = this.C;
        nx3Var.C = this.D;
        nx3Var.D = this.E;
        return nx3Var;
    }

    public final boolean b(ox3 ox3Var) {
        List list = this.n;
        if (list.size() != ox3Var.n.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!Arrays.equals((byte[]) list.get(i2), (byte[]) ox3Var.n.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj != null && ox3.class == obj.getClass()) {
            ox3 ox3Var = (ox3) obj;
            int i3 = this.F;
            if ((i3 == 0 || (i2 = ox3Var.F) == 0 || i3 == i2) && this.d == ox3Var.d && this.e == ox3Var.e && this.f == ox3Var.f && this.g == ox3Var.g && this.m == ox3Var.m && this.p == ox3Var.p && this.q == ox3Var.q && this.r == ox3Var.r && this.t == ox3Var.t && this.w == ox3Var.w && this.y == ox3Var.y && this.z == ox3Var.z && this.A == ox3Var.A && this.B == ox3Var.B && this.C == ox3Var.C && this.D == ox3Var.D && this.E == ox3Var.E && Float.compare(this.s, ox3Var.s) == 0 && Float.compare(this.u, ox3Var.u) == 0 && iya.a(this.a, ox3Var.a) && iya.a(this.b, ox3Var.b) && iya.a(this.f3848i, ox3Var.f3848i) && iya.a(this.k, ox3Var.k) && iya.a(this.l, ox3Var.l) && iya.a(this.c, ox3Var.c) && Arrays.equals(this.v, ox3Var.v) && iya.a(this.j, ox3Var.j) && iya.a(this.x, ox3Var.x) && iya.a(this.o, ox3Var.o) && b(ox3Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.F == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31;
            String str4 = this.f3848i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.j;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.l;
            this.F = ((((((((((((((((Float.floatToIntBits(this.u) + ((((Float.floatToIntBits(this.s) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.m) * 31) + ((int) this.p)) * 31) + this.q) * 31) + this.r) * 31)) * 31) + this.t) * 31)) * 31) + this.w) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E;
        }
        return this.F;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.f3848i);
        sb.append(", ");
        sb.append(this.f3847h);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", [");
        sb.append(this.q);
        sb.append(", ");
        sb.append(this.r);
        sb.append(", ");
        sb.append(this.s);
        sb.append("], [");
        sb.append(this.y);
        sb.append(", ");
        return js1.k(sb, "])", this.z);
    }
}
