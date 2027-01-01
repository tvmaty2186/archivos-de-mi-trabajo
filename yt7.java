package defpackage;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yt7 {
    public static final ye6 s = new ye6(new Object());
    public final kda a;
    public final ye6 b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xga f4657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rha f4658i;
    public final List j;
    public final ye6 k;
    public final boolean l;
    public final int m;
    public final zt7 n;
    public final boolean o;
    public volatile long p;
    public volatile long q;
    public volatile long r;

    public yt7(kda kdaVar, ye6 ye6Var, long j, long j2, int i2, ExoPlaybackException exoPlaybackException, boolean z, xga xgaVar, rha rhaVar, List list, ye6 ye6Var2, boolean z2, int i3, zt7 zt7Var, long j3, long j4, long j5, boolean z3) {
        this.a = kdaVar;
        this.b = ye6Var;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = exoPlaybackException;
        this.g = z;
        this.f4657h = xgaVar;
        this.f4658i = rhaVar;
        this.j = list;
        this.k = ye6Var2;
        this.l = z2;
        this.m = i3;
        this.n = zt7Var;
        this.p = j3;
        this.q = j4;
        this.r = j5;
        this.o = z3;
    }

    public static yt7 h(rha rhaVar) {
        xga xgaVar = xga.d;
        ImmutableList immutableListOf = ImmutableList.of();
        zt7 zt7Var = zt7.d;
        fda fdaVar = kda.a;
        ye6 ye6Var = s;
        return new yt7(fdaVar, ye6Var, C.TIME_UNSET, 0L, 1, null, false, xgaVar, rhaVar, immutableListOf, ye6Var, false, 0, zt7Var, 0L, 0L, 0L, false);
    }

    public final yt7 a(ye6 ye6Var) {
        return new yt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4657h, this.f4658i, this.j, ye6Var, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    public final yt7 b(ye6 ye6Var, long j, long j2, long j3, long j4, xga xgaVar, rha rhaVar, List list) {
        return new yt7(this.a, ye6Var, j2, j3, this.e, this.f, this.g, xgaVar, rhaVar, list, this.k, this.l, this.m, this.n, this.p, j4, j, this.o);
    }

    public final yt7 c(int i2, boolean z) {
        return new yt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4657h, this.f4658i, this.j, this.k, z, i2, this.n, this.p, this.q, this.r, this.o);
    }

    public final yt7 d(ExoPlaybackException exoPlaybackException) {
        return new yt7(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.f4657h, this.f4658i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    public final yt7 e(zt7 zt7Var) {
        return new yt7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f4657h, this.f4658i, this.j, this.k, this.l, this.m, zt7Var, this.p, this.q, this.r, this.o);
    }

    public final yt7 f(int i2) {
        return new yt7(this.a, this.b, this.c, this.d, i2, this.f, this.g, this.f4657h, this.f4658i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    public final yt7 g(kda kdaVar) {
        return new yt7(kdaVar, this.b, this.c, this.d, this.e, this.f, this.g, this.f4657h, this.f4658i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }
}
