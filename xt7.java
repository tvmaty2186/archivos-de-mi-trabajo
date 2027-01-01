package defpackage;

import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xt7 {
    public static final xe6 u = new xe6(new Object());
    public final lda a;
    public final xe6 b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wga f4587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rha f4588i;
    public final List j;
    public final xe6 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final au7 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public xt7(lda ldaVar, xe6 xe6Var, long j, long j2, int i2, ExoPlaybackException exoPlaybackException, boolean z, wga wgaVar, rha rhaVar, List list, xe6 xe6Var2, boolean z2, int i3, int i4, au7 au7Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = ldaVar;
        this.b = xe6Var;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = exoPlaybackException;
        this.g = z;
        this.f4587h = wgaVar;
        this.f4588i = rhaVar;
        this.j = list;
        this.k = xe6Var2;
        this.l = z2;
        this.m = i3;
        this.n = i4;
        this.o = au7Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static xt7 j(rha rhaVar) {
        eda edaVar = lda.a;
        wga wgaVar = wga.d;
        ImmutableList immutableListOf = ImmutableList.of();
        au7 au7Var = au7.d;
        xe6 xe6Var = u;
        return new xt7(edaVar, xe6Var, C.TIME_UNSET, 0L, 1, null, false, wgaVar, rhaVar, immutableListOf, xe6Var, false, 1, 0, au7Var, 0L, 0L, 0L, 0L, false);
    }

    public final xt7 a() {
        return new xt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4587h, this.f4588i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, k(), SystemClock.elapsedRealtime(), this.p);
    }

    public final xt7 b(boolean z) {
        return new xt7(this.a, this.b, this.c, this.d, this.e, this.f, z, this.f4587h, this.f4588i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xt7 c(xe6 xe6Var) {
        return new xt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4587h, this.f4588i, this.j, xe6Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xt7 d(xe6 xe6Var, long j, long j2, long j3, long j4, wga wgaVar, rha rhaVar, List list) {
        return new xt7(this.a, xe6Var, j2, j3, this.e, this.f, this.g, wgaVar, rhaVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final xt7 e(int i2, int i3, boolean z) {
        return new xt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4587h, this.f4588i, this.j, this.k, z, i2, i3, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xt7 f(ExoPlaybackException exoPlaybackException) {
        return new xt7(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.f4587h, this.f4588i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xt7 g(au7 au7Var) {
        return new xt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4587h, this.f4588i, this.j, this.k, this.l, this.m, this.n, au7Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final xt7 h(int i2) {
        return new xt7(this.a, this.b, this.c, this.d, i2, this.f, this.g, this.f4587h, this.f4588i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xt7 i(lda ldaVar) {
        return new xt7(ldaVar, this.b, this.c, this.d, this.e, this.f, this.g, this.f4587h, this.f4588i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long k() {
        long j;
        long j2;
        if (!l()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return jya.O(jya.b0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean l() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
