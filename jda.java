package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jda implements ku0 {
    public static final Object q = new Object();
    public static final Object r = new Object();
    public static final td6 s;
    public Object b;
    public long d;
    public long e;
    public long f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3401i;
    public md6 j;
    public boolean k;
    public long l;
    public long m;
    public int n;
    public int o;
    public long p;
    public Object a = q;
    public td6 c = s;

    static {
        fd6 fd6Var = new fd6();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListOf = ImmutableList.of();
        qd6 qd6Var = qd6.c;
        Uri uri = Uri.EMPTY;
        s = new td6("com.google.android.exoplayer2.Timeline", new jd6(fd6Var), uri != null ? new od6(uri, null, null, list, null, immutableListOf, null) : null, new md6(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f), be6.G, qd6Var);
    }

    public final boolean a() {
        jna.h(this.f3401i == (this.j != null));
        return this.j != null;
    }

    public final void b(Object obj, td6 td6Var, long j, long j2, long j3, boolean z, boolean z2, md6 md6Var, long j4, long j5, int i2, int i3, long j6) {
        od6 od6Var;
        this.a = obj;
        this.c = td6Var != null ? td6Var : s;
        this.b = (td6Var == null || (od6Var = td6Var.b) == null) ? null : od6Var.f;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.f3400h = z2;
        this.f3401i = md6Var != null;
        this.j = md6Var;
        this.l = j4;
        this.m = j5;
        this.n = i2;
        this.o = i3;
        this.p = j6;
        this.k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !jda.class.equals(obj.getClass())) {
            return false;
        }
        jda jdaVar = (jda) obj;
        return iya.a(this.a, jdaVar.a) && iya.a(this.c, jdaVar.c) && iya.a(this.j, jdaVar.j) && this.d == jdaVar.d && this.e == jdaVar.e && this.f == jdaVar.f && this.g == jdaVar.g && this.f3400h == jdaVar.f3400h && this.k == jdaVar.k && this.l == jdaVar.l && this.m == jdaVar.m && this.n == jdaVar.n && this.o == jdaVar.o && this.p == jdaVar.p;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.a.hashCode() + 217) * 31)) * 961;
        md6 md6Var = this.j;
        int iHashCode2 = md6Var == null ? 0 : md6Var.hashCode();
        long j = this.d;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i4 = (((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.f3400h ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        long j4 = this.l;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.m;
        int i6 = (((((i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.n) * 31) + this.o) * 31;
        long j6 = this.p;
        return i6 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
