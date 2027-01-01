package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ida {
    public static final Object p = new Object();
    public static final ud6 q;
    public Object a = p;
    public ud6 b = q;
    public Object c;
    public long d;
    public long e;
    public long f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ld6 f3015i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        sp3 sp3Var = new sp3();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListOf = ImmutableList.of();
        kd6 kd6Var = new kd6();
        pd6 pd6Var = pd6.a;
        Uri uri = Uri.EMPTY;
        q = new ud6("io.bidmachine.media3.common.Timeline", new id6(sp3Var), uri != null ? new nd6(uri, null, null, list, null, immutableListOf, C.TIME_UNSET) : null, new ld6(kd6Var), ce6.B, pd6Var);
        js1.p(1, 2, 3, 4, 5);
        js1.p(6, 7, 8, 9, 10);
        jya.J(11);
        jya.J(12);
        jya.J(13);
    }

    public final boolean a() {
        return this.f3015i != null;
    }

    public final void b(ud6 ud6Var, Object obj, long j, long j2, long j3, boolean z, boolean z2, ld6 ld6Var, long j4, long j5, int i2, long j6) {
        this.a = p;
        this.b = ud6Var != null ? ud6Var : q;
        if (ud6Var != null) {
            nd6 nd6Var = ud6Var.b;
        }
        this.c = obj;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.f3014h = z2;
        this.f3015i = ld6Var;
        this.k = j4;
        this.l = j5;
        this.m = 0;
        this.n = i2;
        this.o = j6;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ida.class.equals(obj.getClass())) {
            return false;
        }
        ida idaVar = (ida) obj;
        return Objects.equals(this.a, idaVar.a) && Objects.equals(this.b, idaVar.b) && Objects.equals(this.c, idaVar.c) && Objects.equals(this.f3015i, idaVar.f3015i) && this.d == idaVar.d && this.e == idaVar.e && this.f == idaVar.f && this.g == idaVar.g && this.f3014h == idaVar.f3014h && this.j == idaVar.j && this.k == idaVar.k && this.l == idaVar.l && this.m == idaVar.m && this.n == idaVar.n && this.o == idaVar.o;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        ld6 ld6Var = this.f3015i;
        int iHashCode3 = (iHashCode2 + (ld6Var != null ? ld6Var.hashCode() : 0)) * 31;
        long j = this.d;
        int i2 = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i4 = (((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.f3014h ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i6 = (((((i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i6 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
