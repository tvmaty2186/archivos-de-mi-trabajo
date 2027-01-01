package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ay7;
import defpackage.bf0;
import defpackage.bg3;
import defpackage.dc2;
import defpackage.e52;
import defpackage.ev4;
import defpackage.g5a;
import defpackage.gg3;
import defpackage.gx8;
import defpackage.gy7;
import defpackage.h18;
import defpackage.h92;
import defpackage.hda;
import defpackage.hf3;
import defpackage.hw6;
import defpackage.ie6;
import defpackage.iw6;
import defpackage.iya;
import defpackage.j2b;
import defpackage.jda;
import defpackage.jna;
import defpackage.k92;
import defpackage.kda;
import defpackage.ke6;
import defpackage.ky7;
import defpackage.l5a;
import defpackage.ld2;
import defpackage.m92;
import defpackage.md6;
import defpackage.me6;
import defpackage.n5a;
import defpackage.n62;
import defpackage.nb6;
import defpackage.ns8;
import defpackage.ox3;
import defpackage.p99;
import defpackage.pe6;
import defpackage.pk9;
import defpackage.qb9;
import defpackage.qo2;
import defpackage.r52;
import defpackage.re6;
import defpackage.rha;
import defpackage.sf3;
import defpackage.tf3;
import defpackage.uaa;
import defpackage.ug0;
import defpackage.vb6;
import defpackage.ve9;
import defpackage.vf3;
import defpackage.vf6;
import defpackage.x49;
import defpackage.xf3;
import defpackage.xf6;
import defpackage.xga;
import defpackage.ye6;
import defpackage.yf3;
import defpackage.yf6;
import defpackage.yt7;
import defpackage.yz0;
import defpackage.zf3;
import defpackage.zt7;
import defpackage.zt9;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Handler.Callback, ie6, gy7 {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public bg3 J;
    public long K;
    public int L;
    public boolean M;
    public ExoPlaybackException N;
    public long O = C.TIME_UNSET;
    public final ug0[] a;
    public final Set b;
    public final ug0[] c;
    public final dc2 d;
    public final rha e;
    public final k92 f;
    public final n62 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n5a f968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HandlerThread f969i;
    public final Looper j;
    public final jda k;
    public final hda l;
    public final long m;
    public final m92 n;
    public final ArrayList o;
    public final g5a p;
    public final hf3 q;
    public final re6 r;
    public final yf6 s;
    public final h92 t;
    public final long u;
    public p99 v;
    public yt7 w;
    public yf3 x;
    public boolean y;
    public boolean z;

    public a(ug0[] ug0VarArr, dc2 dc2Var, rha rhaVar, k92 k92Var, n62 n62Var, int i2, boolean z, r52 r52Var, p99 p99Var, h92 h92Var, long j, boolean z2, Looper looper, g5a g5aVar, hf3 hf3Var, ay7 ay7Var) {
        this.q = hf3Var;
        this.a = ug0VarArr;
        this.d = dc2Var;
        this.e = rhaVar;
        this.f = k92Var;
        this.g = n62Var;
        this.D = i2;
        this.E = z;
        this.v = p99Var;
        this.t = h92Var;
        this.u = j;
        this.z = z2;
        this.p = g5aVar;
        this.m = k92Var.g;
        yt7 yt7VarH = yt7.h(rhaVar);
        this.w = yt7VarH;
        this.x = new yf3(yt7VarH);
        this.c = new ug0[ug0VarArr.length];
        for (int i3 = 0; i3 < ug0VarArr.length; i3++) {
            ug0 ug0Var = ug0VarArr[i3];
            ug0Var.d = i3;
            ug0Var.e = ay7Var;
            this.c[i3] = ug0Var;
        }
        this.n = new m92(this, g5aVar);
        this.o = new ArrayList();
        this.b = Collections.newSetFromMap(new IdentityHashMap());
        this.k = new jda();
        this.l = new hda();
        dc2Var.a = this;
        dc2Var.b = n62Var;
        this.M = true;
        Handler handler = new Handler(looper);
        this.r = new re6(r52Var, handler);
        this.s = new yf6(this, r52Var, handler, ay7Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f969i = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.j = looper2;
        this.f968h = g5aVar.a(looper2, this);
    }

    public static Pair E(kda kdaVar, bg3 bg3Var, boolean z, int i2, boolean z2, jda jdaVar, hda hdaVar) {
        Object objF;
        kda kdaVar2 = bg3Var.a;
        if (kdaVar.p()) {
            return null;
        }
        kda kdaVar3 = kdaVar2.p() ? kdaVar : kdaVar2;
        try {
            Pair pairI = kdaVar3.i(jdaVar, hdaVar, bg3Var.b, bg3Var.c);
            if (!kdaVar.equals(kdaVar3)) {
                if (kdaVar.b(pairI.first) == -1) {
                    if (!z || (objF = F(jdaVar, hdaVar, i2, z2, pairI.first, kdaVar3, kdaVar)) == null) {
                        return null;
                    }
                    return kdaVar.i(jdaVar, hdaVar, kdaVar.g(objF, hdaVar).c, C.TIME_UNSET);
                }
                if (kdaVar3.g(pairI.first, hdaVar).f && kdaVar3.m(hdaVar.c, jdaVar, 0L).n == kdaVar3.b(pairI.first)) {
                    return kdaVar.i(jdaVar, hdaVar, kdaVar.g(pairI.first, hdaVar).c, bg3Var.c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static Object F(jda jdaVar, hda hdaVar, int i2, boolean z, Object obj, kda kdaVar, kda kdaVar2) {
        int iB = kdaVar.b(obj);
        int iH = kdaVar.h();
        int i3 = 0;
        int iD = iB;
        int iB2 = -1;
        while (i3 < iH && iB2 == -1) {
            jda jdaVar2 = jdaVar;
            hda hdaVar2 = hdaVar;
            int i4 = i2;
            boolean z2 = z;
            kda kdaVar3 = kdaVar;
            iD = kdaVar3.d(iD, hdaVar2, jdaVar2, i4, z2);
            if (iD == -1) {
                break;
            }
            iB2 = kdaVar2.b(kdaVar3.l(iD));
            i3++;
            kdaVar = kdaVar3;
            hdaVar = hdaVar2;
            jdaVar = jdaVar2;
            i2 = i4;
            z = z2;
        }
        if (iB2 == -1) {
            return null;
        }
        return kdaVar2.l(iB2);
    }

    public static void L(ug0 ug0Var, long j) {
        ug0Var.k = true;
        if (ug0Var instanceof uaa) {
            uaa uaaVar = (uaa) ug0Var;
            jna.h(uaaVar.k);
            uaaVar.A = j;
        }
    }

    public static boolean q(ug0 ug0Var) {
        return ug0Var.f != 0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[PHI: r4 r5 r7
      0x00c3: PHI (r4v4 ye6) = (r4v3 ye6), (r4v10 ye6) binds: [B:35:0x0098, B:37:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r5v2 long) = (r5v1 long), (r5v9 long) binds: [B:35:0x0098, B:37:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r7v3 long) = (r7v2 long), (r7v6 long) binds: [B:35:0x0098, B:37:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    public final void A(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        boolean z5;
        this.f968h.a.removeMessages(2);
        this.N = null;
        this.B = false;
        m92 m92Var = this.n;
        m92Var.c = false;
        zt9 zt9Var = (zt9) m92Var.d;
        if (zt9Var.b) {
            zt9Var.d(zt9Var.getPositionUs());
            zt9Var.b = false;
        }
        this.K = 1000000000000L;
        for (ug0 ug0Var : this.a) {
            try {
                d(ug0Var);
            } catch (ExoPlaybackException | RuntimeException e) {
                hw6.X("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            for (ug0 ug0Var2 : this.a) {
                if (this.b.remove(ug0Var2)) {
                    try {
                        ug0Var2.s();
                    } catch (RuntimeException e2) {
                        hw6.X("ExoPlayerImplInternal", "Reset failed.", e2);
                    }
                }
            }
        }
        this.I = 0;
        yt7 yt7Var = this.w;
        ye6 ye6Var = yt7Var.b;
        long jLongValue = yt7Var.r;
        if (this.w.b.a()) {
            j = this.w.c;
        } else {
            yt7 yt7Var2 = this.w;
            hda hdaVar = this.l;
            ye6 ye6Var2 = yt7Var2.b;
            kda kdaVar = yt7Var2.a;
            if (kdaVar.p() || kdaVar.g(ye6Var2.a, hdaVar).f) {
                j = this.w.c;
            } else {
                j = this.w.r;
            }
        }
        if (z2) {
            this.J = null;
            Pair pairH = h(this.w.a);
            ye6Var = (ye6) pairH.first;
            jLongValue = ((Long) pairH.second).longValue();
            boolean zEquals = ye6Var.equals(this.w.b);
            j = C.TIME_UNSET;
            if (zEquals) {
                z5 = false;
            } else {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        long j2 = jLongValue;
        ye6 ye6Var3 = ye6Var;
        this.r.b();
        this.C = false;
        yt7 yt7Var3 = this.w;
        kda kdaVar2 = yt7Var3.a;
        int i2 = yt7Var3.e;
        ExoPlaybackException exoPlaybackException = z4 ? null : yt7Var3.f;
        xga xgaVar = z5 ? xga.d : yt7Var3.f4657h;
        rha rhaVar = z5 ? this.e : yt7Var3.f4658i;
        List listOf = z5 ? ImmutableList.of() : yt7Var3.j;
        yt7 yt7Var4 = this.w;
        this.w = new yt7(kdaVar2, ye6Var3, j, j2, i2, exoPlaybackException, false, xgaVar, rhaVar, listOf, ye6Var3, yt7Var4.l, yt7Var4.m, yt7Var4.n, j2, 0L, j2, false);
        if (z3) {
            yf6 yf6Var = this.s;
            HashMap map = (HashMap) yf6Var.e;
            for (vf6 vf6Var : map.values()) {
                try {
                    vf6Var.a.n(vf6Var.b);
                } catch (RuntimeException e3) {
                    hw6.X("MediaSourceList", "Failed to release child source.", e3);
                }
                bf0 bf0Var = vf6Var.a;
                ve9 ve9Var = vf6Var.c;
                bf0Var.q(ve9Var);
                vf6Var.a.p(ve9Var);
            }
            map.clear();
            ((HashSet) yf6Var.f).clear();
            yf6Var.g = false;
        }
    }

    public final void B() {
        me6 me6Var = this.r.f4042h;
        this.A = me6Var != null && me6Var.f.f3876h && this.z;
    }

    public final void C(long j) {
        me6 me6Var = this.r.f4042h;
        long j2 = j + (me6Var == null ? 1000000000000L : me6Var.o);
        this.K = j2;
        ((zt9) this.n.d).d(j2);
        for (ug0 ug0Var : this.a) {
            if (q(ug0Var)) {
                long j3 = this.K;
                ug0Var.k = false;
                ug0Var.j = j3;
                ug0Var.k(j3, false);
            }
        }
        for (me6 me6Var2 = r0.f4042h; me6Var2 != null; me6Var2 = me6Var2.l) {
            for (gg3 gg3Var : (gg3[]) me6Var2.n.e) {
                if (gg3Var != null) {
                    gg3Var.a();
                }
            }
        }
    }

    public final void D(kda kdaVar, kda kdaVar2) {
        if (kdaVar.p() && kdaVar2.p()) {
            return;
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            yz0.o(arrayList.get(size));
            throw null;
        }
    }

    public final void G(boolean z) throws ExoPlaybackException {
        ye6 ye6Var = this.r.f4042h.f.a;
        long jI = I(ye6Var, this.w.r, true, false);
        if (jI != this.w.r) {
            yt7 yt7Var = this.w;
            this.w = o(ye6Var, jI, yt7Var.c, yt7Var.d, z, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af A[Catch: all -> 0x00a4, TRY_ENTER, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    public final void H(bg3 bg3Var) throws Throwable {
        long jLongValue;
        ye6 ye6VarM;
        long j;
        boolean z;
        long j2;
        long j3;
        yt7 yt7Var;
        me6 me6Var;
        long j4;
        yt7 yt7Var2;
        int i2;
        long j5;
        boolean z2;
        ye6 ye6Var;
        int i3;
        long j6;
        boolean z3;
        re6 re6Var;
        boolean z4;
        long jI;
        boolean z5;
        boolean z6;
        ye6 ye6Var2;
        long j7;
        a aVar = this;
        aVar.x.a(1);
        Pair pairE = E(aVar.w.a, bg3Var, true, aVar.D, aVar.E, aVar.k, aVar.l);
        try {
            if (pairE != null) {
                Object obj = pairE.first;
                jLongValue = ((Long) pairE.second).longValue();
                long j8 = bg3Var.c == C.TIME_UNSET ? -9223372036854775807L : jLongValue;
                ye6VarM = aVar.r.m(aVar.w.a, obj, jLongValue);
                if (ye6VarM.a()) {
                    aVar.w.a.g(ye6VarM.a, aVar.l);
                    jLongValue = aVar.l.f(ye6VarM.b) == ye6VarM.c ? aVar.l.g.b : 0L;
                    z = true;
                    j2 = j8;
                } else {
                    j = 0;
                    z = bg3Var.c == C.TIME_UNSET;
                    j2 = j8;
                }
                if (aVar.w.a.p()) {
                    yt7Var = aVar.w;
                    if (pairE == null) {
                        if (yt7Var.e != 1) {
                            aVar.V(4);
                        }
                        aVar.A(false, true, false, true);
                    } else {
                        if (ye6VarM.equals(yt7Var.b)) {
                            try {
                                me6Var = aVar.r.f4042h;
                                if (me6Var == null && me6Var.d && jLongValue != j) {
                                    j4 = me6Var.a.j(jLongValue, aVar.v);
                                } else {
                                    j4 = jLongValue;
                                }
                                if (iya.G(j4) != iya.G(aVar.w.r) && ((i2 = (yt7Var2 = aVar.w).e) == 2 || i2 == 3)) {
                                    j5 = yt7Var2.r;
                                    z2 = z;
                                    ye6Var = ye6VarM;
                                    i3 = 2;
                                    j6 = j5;
                                }
                            } catch (Throwable th) {
                                th = th;
                                ye6VarM = ye6VarM;
                                j3 = jLongValue;
                                aVar.w = aVar.o(ye6VarM, j3, j2, j3, z, 2);
                                throw th;
                            }
                        } else {
                            j4 = jLongValue;
                        }
                        try {
                            if (aVar.w.e == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            re6Var = aVar.r;
                            if (re6Var.f4042h != re6Var.f4043i) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            jI = aVar.I(ye6VarM, j4, z4, z3);
                            if (jLongValue != jI) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z6 = z | z5;
                            try {
                                yt7 yt7Var3 = aVar.w;
                                ye6Var2 = ye6VarM;
                                try {
                                    kda kdaVar = yt7Var3.a;
                                    j7 = j2;
                                    try {
                                        aVar.e0(kdaVar, ye6Var2, kdaVar, yt7Var3.b, j7);
                                        ye6Var = ye6Var2;
                                        j2 = j7;
                                        z2 = z6;
                                        j5 = jI;
                                        i3 = 2;
                                        j6 = j5;
                                        aVar = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        ye6VarM = ye6Var2;
                                        j2 = j7;
                                        z = z6;
                                        j3 = jI;
                                        aVar.w = aVar.o(ye6VarM, j3, j2, j3, z, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    ye6VarM = ye6Var2;
                                    j2 = j2;
                                    z = z6;
                                    j3 = jI;
                                    aVar.w = aVar.o(ye6VarM, j3, j2, j3, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j2 = j2;
                            j3 = jLongValue;
                            aVar.w = aVar.o(ye6VarM, j3, j2, j3, z, 2);
                            throw th;
                        }
                    }
                    aVar.w = aVar.o(ye6Var, j5, j2, j6, z2, i3);
                    return;
                }
                aVar.J = bg3Var;
                z2 = z;
                ye6Var = ye6VarM;
                j5 = jLongValue;
                i3 = 2;
                j6 = j5;
                aVar = this;
                aVar.w = aVar.o(ye6Var, j5, j2, j6, z2, i3);
                return;
            }
            Pair pairH = aVar.h(aVar.w.a);
            ye6VarM = (ye6) pairH.first;
            jLongValue = ((Long) pairH.second).longValue();
            z = !aVar.w.a.p();
            j2 = -9223372036854775807L;
            if (aVar.w.a.p()) {
                yt7Var = aVar.w;
                if (pairE == null) {
                    if (yt7Var.e != 1) {
                        aVar.V(4);
                    }
                    aVar.A(false, true, false, true);
                } else {
                    if (ye6VarM.equals(yt7Var.b)) {
                        me6Var = aVar.r.f4042h;
                        if (me6Var == null) {
                            j4 = jLongValue;
                        } else {
                            j4 = jLongValue;
                        }
                        if (iya.G(j4) != iya.G(aVar.w.r)) {
                        }
                    } else {
                        j4 = jLongValue;
                    }
                    if (aVar.w.e == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    re6Var = aVar.r;
                    if (re6Var.f4042h != re6Var.f4043i) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jI = aVar.I(ye6VarM, j4, z4, z3);
                    if (jLongValue != jI) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z | z5;
                    yt7 yt7Var4 = aVar.w;
                    ye6Var2 = ye6VarM;
                    kda kdaVar2 = yt7Var4.a;
                    j7 = j2;
                    aVar.e0(kdaVar2, ye6Var2, kdaVar2, yt7Var4.b, j7);
                    ye6Var = ye6Var2;
                    j2 = j7;
                    z2 = z6;
                    j5 = jI;
                    i3 = 2;
                    j6 = j5;
                    aVar = this;
                }
                aVar.w = aVar.o(ye6Var, j5, j2, j6, z2, i3);
                return;
            }
            aVar.J = bg3Var;
            z2 = z;
            ye6Var = ye6VarM;
            j5 = jLongValue;
            i3 = 2;
            j6 = j5;
            aVar = this;
            aVar.w = aVar.o(ye6Var, j5, j2, j6, z2, i3);
            return;
        } catch (Throwable th6) {
            th = th6;
        }
        j = 0;
    }

    public final long I(ye6 ye6Var, long j, boolean z, boolean z2) throws ExoPlaybackException {
        a0();
        this.B = false;
        if (z2 || this.w.e == 3) {
            V(2);
        }
        re6 re6Var = this.r;
        me6 me6Var = re6Var.f4042h;
        me6 me6Var2 = me6Var;
        while (me6Var2 != null && !ye6Var.equals(me6Var2.f.a)) {
            me6Var2 = me6Var2.l;
        }
        if (z || me6Var != me6Var2 || (me6Var2 != null && me6Var2.o + j < 0)) {
            ug0[] ug0VarArr = this.a;
            for (ug0 ug0Var : ug0VarArr) {
                d(ug0Var);
            }
            if (me6Var2 != null) {
                while (re6Var.f4042h != me6Var2) {
                    re6Var.a();
                }
                re6Var.k(me6Var2);
                me6Var2.o = 1000000000000L;
                f(new boolean[ug0VarArr.length]);
            }
        }
        if (me6Var2 != null) {
            ke6 ke6Var = me6Var2.a;
            re6Var.k(me6Var2);
            if (!me6Var2.d) {
                me6Var2.f = me6Var2.f.b(j);
            } else if (me6Var2.e) {
                j = ke6Var.seekToUs(j);
                ke6Var.b(j - this.m);
            }
            C(j);
            s();
        } else {
            re6Var.b();
            C(j);
        }
        k(false);
        this.f968h.c(2);
        return j;
    }

    public final void J(ky7 ky7Var) {
        n5a n5aVar = this.f968h;
        if (ky7Var.f != this.j) {
            n5aVar.a(15, ky7Var).b();
            return;
        }
        synchronized (ky7Var) {
        }
        try {
            ky7Var.a.handleMessage(ky7Var.d, ky7Var.e);
            ky7Var.b(true);
            int i2 = this.w.e;
            if (i2 == 3 || i2 == 2) {
                n5aVar.c(2);
            }
        } catch (Throwable th) {
            ky7Var.b(true);
            throw th;
        }
    }

    public final void K(ky7 ky7Var) {
        Looper looper = ky7Var.f;
        if (!looper.getThread().isAlive()) {
            hw6.u0();
            ky7Var.b(false);
        } else {
            n5a n5aVarA = this.p.a(looper, null);
            n5aVarA.a.post(new qo2(this, ky7Var, 20));
        }
    }

    public final void M(boolean z, AtomicBoolean atomicBoolean) {
        if (this.F != z) {
            this.F = z;
            if (!z) {
                for (ug0 ug0Var : this.a) {
                    if (!q(ug0Var) && this.b.remove(ug0Var)) {
                        ug0Var.s();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void N(xf3 xf3Var) throws Throwable {
        this.x.a(1);
        int i2 = xf3Var.c;
        pk9 pk9Var = xf3Var.b;
        ArrayList arrayList = xf3Var.a;
        if (i2 != -1) {
            this.J = new bg3(new h18(arrayList, pk9Var), xf3Var.c, xf3Var.d);
        }
        yf6 yf6Var = this.s;
        ArrayList arrayList2 = (ArrayList) yf6Var.b;
        yf6Var.n(0, arrayList2.size());
        l(yf6Var.a(arrayList2.size(), arrayList, pk9Var), false);
    }

    public final void O(boolean z) {
        if (z == this.H) {
            return;
        }
        this.H = z;
        if (z || !this.w.o) {
            return;
        }
        this.f968h.c(2);
    }

    public final void P(boolean z) throws ExoPlaybackException {
        this.z = z;
        B();
        if (this.A) {
            re6 re6Var = this.r;
            if (re6Var.f4043i != re6Var.f4042h) {
                G(true);
                k(false);
            }
        }
    }

    public final void Q(int i2, int i3, boolean z, boolean z2) {
        this.x.a(z2 ? 1 : 0);
        yf3 yf3Var = this.x;
        yf3Var.a = true;
        yf3Var.f = true;
        yf3Var.g = i3;
        this.w = this.w.c(i2, z);
        this.B = false;
        for (me6 me6Var = this.r.f4042h; me6Var != null; me6Var = me6Var.l) {
            for (gg3 gg3Var : (gg3[]) me6Var.n.e) {
                if (gg3Var != null) {
                    gg3Var.c(z);
                }
            }
        }
        if (!W()) {
            a0();
            d0();
            return;
        }
        int i4 = this.w.e;
        n5a n5aVar = this.f968h;
        if (i4 == 3) {
            Y();
            n5aVar.c(2);
        } else if (i4 == 2) {
            n5aVar.c(2);
        }
    }

    public final void R(zt7 zt7Var) {
        m92 m92Var = this.n;
        m92Var.a(zt7Var);
        zt7 zt7VarMo825getPlaybackParameters = m92Var.mo825getPlaybackParameters();
        n(zt7VarMo825getPlaybackParameters, zt7VarMo825getPlaybackParameters.a, true, true);
    }

    public final void S(int i2) throws ExoPlaybackException {
        this.D = i2;
        kda kdaVar = this.w.a;
        re6 re6Var = this.r;
        re6Var.f = i2;
        if (!re6Var.n(kdaVar)) {
            G(true);
        }
        k(false);
    }

    public final void T(boolean z) throws ExoPlaybackException {
        this.E = z;
        kda kdaVar = this.w.a;
        re6 re6Var = this.r;
        re6Var.g = z;
        if (!re6Var.n(kdaVar)) {
            G(true);
        }
        k(false);
    }

    public final void U(pk9 pk9Var) throws Throwable {
        this.x.a(1);
        yf6 yf6Var = this.s;
        int size = ((ArrayList) yf6Var.b).size();
        if (pk9Var.b.length != size) {
            pk9Var = new pk9(new Random(pk9Var.a.nextLong())).a(size);
        }
        yf6Var.l = pk9Var;
        l(yf6Var.d(), false);
    }

    public final void V(int i2) {
        yt7 yt7Var = this.w;
        if (yt7Var.e != i2) {
            if (i2 != 2) {
                this.O = C.TIME_UNSET;
            }
            this.w = yt7Var.f(i2);
        }
    }

    public final boolean W() {
        yt7 yt7Var = this.w;
        return yt7Var.l && yt7Var.m == 0;
    }

    public final boolean X(kda kdaVar, ye6 ye6Var) {
        if (ye6Var.a() || kdaVar.p()) {
            return false;
        }
        int i2 = kdaVar.g(ye6Var.a, this.l).c;
        jda jdaVar = this.k;
        kdaVar.n(i2, jdaVar);
        return jdaVar.a() && jdaVar.f3400h && jdaVar.e != C.TIME_UNSET;
    }

    public final void Y() {
        this.B = false;
        m92 m92Var = this.n;
        m92Var.c = true;
        ((zt9) m92Var.d).e();
        for (ug0 ug0Var : this.a) {
            if (q(ug0Var)) {
                jna.h(ug0Var.f == 1);
                ug0Var.f = 2;
                ug0Var.m();
            }
        }
    }

    public final void Z(boolean z, boolean z2) {
        A(z || !this.F, false, true, false);
        this.x.a(z2 ? 1 : 0);
        this.f.b(true);
        V(1);
    }

    @Override // defpackage.ie6
    public final void a(ke6 ke6Var) {
        this.f968h.a(8, ke6Var).b();
    }

    public final void a0() {
        int i2;
        m92 m92Var = this.n;
        m92Var.c = false;
        zt9 zt9Var = (zt9) m92Var.d;
        if (zt9Var.b) {
            zt9Var.d(zt9Var.getPositionUs());
            zt9Var.b = false;
        }
        for (ug0 ug0Var : this.a) {
            if (q(ug0Var) && (i2 = ug0Var.f) == 2) {
                jna.h(i2 == 2);
                ug0Var.f = 1;
                ug0Var.n();
            }
        }
    }

    public final void b(xf3 xf3Var, int i2) throws Throwable {
        this.x.a(1);
        yf6 yf6Var = this.s;
        if (i2 == -1) {
            i2 = ((ArrayList) yf6Var.b).size();
        }
        l(yf6Var.a(i2, xf3Var.a, xf3Var.b), false);
    }

    public final void b0() {
        me6 me6Var = this.r.j;
        boolean z = this.C || (me6Var != null && me6Var.a.isLoading());
        yt7 yt7Var = this.w;
        if (z != yt7Var.g) {
            this.w = new yt7(yt7Var.a, yt7Var.b, yt7Var.c, yt7Var.d, yt7Var.e, yt7Var.f, z, yt7Var.f4657h, yt7Var.f4658i, yt7Var.j, yt7Var.k, yt7Var.l, yt7Var.m, yt7Var.n, yt7Var.p, yt7Var.q, yt7Var.r, yt7Var.o);
        }
    }

    @Override // defpackage.ie6
    public final void c(qb9 qb9Var) {
        this.f968h.a(9, (ke6) qb9Var).b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void c0(rha rhaVar) {
        gg3[] gg3VarArr = (gg3[]) rhaVar.e;
        k92 k92Var = this.f;
        int iMax = k92Var.f;
        if (iMax == -1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ug0[] ug0VarArr = this.a;
                int length = ug0VarArr.length;
                int i4 = C.DEFAULT_VIDEO_BUFFER_SIZE;
                if (i2 >= length) {
                    iMax = Math.max(C.DEFAULT_VIDEO_BUFFER_SIZE, i3);
                    break;
                }
                if (gg3VarArr[i2] != null) {
                    switch (ug0VarArr[i2].a) {
                        case 0:
                            i4 = 144310272;
                            i3 += i4;
                            break;
                        case 1:
                            i3 += i4;
                            break;
                        case 2:
                            i4 = 131072000;
                            i3 += i4;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            i4 = 131072;
                            i3 += i4;
                            break;
                        default:
                            gx8.c();
                            break;
                    }
                    return;
                }
                i2++;
            }
        }
        k92Var.f3465h = iMax;
        k92Var.a.a(iMax);
    }

    public final void d(ug0 ug0Var) {
        if (q(ug0Var)) {
            m92 m92Var = this.n;
            if (ug0Var == ((ug0) m92Var.f)) {
                m92Var.g = null;
                m92Var.f = null;
                m92Var.b = true;
            }
            int i2 = ug0Var.f;
            if (i2 == 2) {
                jna.h(i2 == 2);
                ug0Var.f = 1;
                ug0Var.n();
            }
            jna.h(ug0Var.f == 1);
            ug0Var.b.o();
            ug0Var.f = 0;
            ug0Var.g = null;
            ug0Var.f4289h = null;
            ug0Var.k = false;
            ug0Var.i();
            this.I--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    public final void d0() {
        zt7 zt7VarMo825getPlaybackParameters;
        me6 me6Var = this.r.f4042h;
        if (me6Var == null) {
            return;
        }
        long discontinuity = me6Var.d ? me6Var.a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C.TIME_UNSET) {
            C(discontinuity);
            if (discontinuity != this.w.r) {
                yt7 yt7Var = this.w;
                this.w = o(yt7Var.b, discontinuity, yt7Var.c, discontinuity, true, 5);
            }
        } else {
            m92 m92Var = this.n;
            boolean z = me6Var != this.r.f4043i;
            zt9 zt9Var = (zt9) m92Var.d;
            ug0 ug0Var = (ug0) m92Var.f;
            if (ug0Var == null || ug0Var.g() || (!((ug0) m92Var.f).h() && (z || ((ug0) m92Var.f).f()))) {
                m92Var.b = true;
                if (m92Var.c) {
                    zt9Var.e();
                }
            } else {
                nb6 nb6Var = (nb6) m92Var.g;
                nb6Var.getClass();
                long positionUs = nb6Var.getPositionUs();
                if (!m92Var.b) {
                    zt9Var.d(positionUs);
                    zt7VarMo825getPlaybackParameters = nb6Var.mo825getPlaybackParameters();
                    if (!zt7VarMo825getPlaybackParameters.equals((zt7) zt9Var.f)) {
                        zt9Var.a(zt7VarMo825getPlaybackParameters);
                        ((a) m92Var.e).f968h.a(16, zt7VarMo825getPlaybackParameters).b();
                    }
                } else if (positionUs >= zt9Var.getPositionUs()) {
                    m92Var.b = false;
                    if (m92Var.c) {
                        zt9Var.e();
                    }
                    zt9Var.d(positionUs);
                    zt7VarMo825getPlaybackParameters = nb6Var.mo825getPlaybackParameters();
                    if (!zt7VarMo825getPlaybackParameters.equals((zt7) zt9Var.f)) {
                        zt9Var.a(zt7VarMo825getPlaybackParameters);
                        ((a) m92Var.e).f968h.a(16, zt7VarMo825getPlaybackParameters).b();
                    }
                } else if (zt9Var.b) {
                    zt9Var.d(zt9Var.getPositionUs());
                    zt9Var.b = false;
                }
            }
            long positionUs2 = m92Var.getPositionUs();
            this.K = positionUs2;
            long j = positionUs2 - me6Var.o;
            long j2 = this.w.r;
            if (!this.o.isEmpty() && !this.w.b.a()) {
                if (this.M) {
                    this.M = false;
                }
                yt7 yt7Var2 = this.w;
                yt7Var2.a.b(yt7Var2.b.a);
                int iMin = Math.min(this.L, this.o.size());
                if (iMin > 0 && this.o.get(iMin - 1) != null) {
                    j2b.c();
                    return;
                } else {
                    if (iMin < this.o.size() && this.o.get(iMin) != null) {
                        j2b.c();
                        return;
                    }
                    this.L = iMin;
                }
            }
            this.w.r = j;
        }
        this.w.p = this.r.j.d();
        yt7 yt7Var3 = this.w;
        long j3 = yt7Var3.p;
        me6 me6Var2 = this.r.j;
        yt7Var3.q = me6Var2 == null ? 0L : Math.max(0L, j3 - (this.K - me6Var2.o));
        yt7 yt7Var4 = this.w;
        if (yt7Var4.l && yt7Var4.e == 3 && X(yt7Var4.a, yt7Var4.b)) {
            yt7 yt7Var5 = this.w;
            float f = 1.0f;
            if (yt7Var5.n.a == 1.0f) {
                h92 h92Var = this.t;
                long jG = g(yt7Var5.a, yt7Var5.b.a, yt7Var5.r);
                long j4 = this.w.p;
                me6 me6Var3 = this.r.j;
                long jMax = me6Var3 == null ? 0L : Math.max(0L, j4 - (this.K - me6Var3.o));
                if (h92Var.d != -9223372036854775807) {
                    long j5 = jG - jMax;
                    long j6 = h92Var.n;
                    if (j6 == -9223372036854775807) {
                        h92Var.n = j5;
                        h92Var.o = 0L;
                    } else {
                        long jMax2 = Math.max(j5, (long) ((j5 * 9.999871E-4f) + (j6 * 0.999f)));
                        h92Var.n = jMax2;
                        h92Var.o = (long) ((9.999871E-4f * Math.abs(j5 - jMax2)) + (0.999f * h92Var.o));
                    }
                    if (h92Var.m == -9223372036854775807 || SystemClock.elapsedRealtime() - h92Var.m >= 1000) {
                        h92Var.m = SystemClock.elapsedRealtime();
                        long j7 = (h92Var.o * 3) + h92Var.n;
                        if (h92Var.f2922i > j7) {
                            float fY = iya.y(1000L);
                            h92Var.f2922i = jna.K(j7, h92Var.f, h92Var.f2922i - (((long) ((h92Var.l - 1.0f) * fY)) + ((long) ((h92Var.j - 1.0f) * fY))));
                        } else {
                            long jI = iya.i(jG - ((long) (Math.max(0.0f, h92Var.l - 1.0f) / 1.0E-7f)), h92Var.f2922i, j7);
                            h92Var.f2922i = jI;
                            long j8 = h92Var.f2921h;
                            if (j8 != -9223372036854775807 && jI > j8) {
                                h92Var.f2922i = j8;
                            }
                        }
                        long j9 = jG - h92Var.f2922i;
                        if (Math.abs(j9) < h92Var.b) {
                            h92Var.l = 1.0f;
                        } else {
                            h92Var.l = iya.g((1.0E-7f * j9) + 1.0f, h92Var.k, h92Var.j);
                        }
                        f = h92Var.l;
                    } else {
                        f = h92Var.l;
                    }
                }
                if (this.n.mo825getPlaybackParameters().a != f) {
                    this.n.a(new zt7(f, this.w.n.b));
                    n(this.w.n, this.n.mo825getPlaybackParameters().a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x025c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0260  */
    /* JADX WARN: Code duplicated, block: B:135:0x0264  */
    /* JADX WARN: Code duplicated, block: B:137:0x026c  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:164:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:178:0x02db A[LOOP:1: B:177:0x02d9->B:178:0x02db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:183:0x0300  */
    /* JADX WARN: Code duplicated, block: B:186:0x0306  */
    /* JADX WARN: Code duplicated, block: B:204:0x0338  */
    /* JADX WARN: Code duplicated, block: B:207:0x0354  */
    /* JADX WARN: Code duplicated, block: B:209:0x035d  */
    /* JADX WARN: Code duplicated, block: B:214:0x036d  */
    /* JADX WARN: Code duplicated, block: B:290:0x0497  */
    /* JADX WARN: Code duplicated, block: B:349:0x055c  */
    /* JADX WARN: Code duplicated, block: B:359:0x057e  */
    /* JADX WARN: Code duplicated, block: B:361:0x0584  */
    /* JADX WARN: Code duplicated, block: B:363:0x058e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0592  */
    /* JADX WARN: Code duplicated, block: B:371:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:403:0x0629  */
    /* JADX WARN: Code duplicated, block: B:440:0x0304 A[EDGE_INSN: B:440:0x0304->B:185:0x0304 BREAK  A[LOOP:0: B:157:0x02a4->B:184:0x0301], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x0301 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x0595 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x028b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f A[EDGE_INSN: B:61:0x015f->B:149:0x028e BREAK  A[LOOP:7: B:71:0x0175->B:88:0x01a8]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [rha] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53, types: [int] */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60, types: [int] */
    /* JADX WARN: Type inference failed for: r1v79, types: [rha] */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52, types: [int] */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44, types: [int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r7v39, types: [gg3[]] */
    /* JADX WARN: Type inference failed for: r7v40, types: [gg3] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v34, types: [rha] */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41, types: [int] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e() throws ExoPlaybackException {
        boolean z;
        boolean z2;
        long j;
        long j2;
        boolean z3;
        boolean z4;
        me6 me6Var;
        h92 h92Var;
        long j3;
        long j4;
        gg3[] gg3VarArr;
        int length;
        ?? r9;
        gg3 gg3Var;
        int i2;
        boolean zR;
        boolean z5;
        boolean z6;
        int i3;
        x49 x49Var;
        long j5;
        boolean z7;
        boolean z8;
        ug0[] ug0VarArr;
        me6 me6Var2;
        ?? r1;
        x49 x49Var2;
        me6 me6Var3;
        re6 re6Var;
        boolean z9;
        me6 me6Var4;
        me6 me6Var5;
        me6 me6VarA;
        boolean z10;
        ye6 ye6Var;
        ye6 ye6Var2;
        ?? r2;
        x49[] x49VarArr;
        boolean z11;
        ?? r5;
        ug0[] ug0VarArr2;
        ug0 ug0Var;
        boolean z12;
        ?? r7;
        int length2;
        ox3[] ox3VarArr;
        ?? r11;
        this.p.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f968h.a.removeMessages(2);
        boolean zP = this.w.a.p();
        long j6 = Long.MIN_VALUE;
        long j7 = C.TIME_UNSET;
        if (zP || !this.s.g) {
            jUptimeMillis = jUptimeMillis;
            j6 = Long.MIN_VALUE;
            z = false;
            z2 = true;
            j = -9223372036854775807L;
        } else {
            re6 re6Var2 = this.r;
            long j8 = this.K;
            me6 me6Var6 = re6Var2.j;
            if (me6Var6 == null) {
                z7 = true;
            } else {
                jna.h(me6Var6.l == null);
                if (me6Var6.d) {
                    z7 = true;
                    me6Var6.a.reevaluateBuffer(j8 - me6Var6.o);
                } else {
                    z7 = true;
                }
            }
            re6 re6Var3 = this.r;
            me6 me6Var7 = re6Var3.j;
            if (me6Var7 == null || (!me6Var7.f.f3877i && me6Var7.d && ((!me6Var7.e || me6Var7.a.getBufferedPositionUs() == Long.MIN_VALUE) && re6Var3.j.f.e != C.TIME_UNSET && re6Var3.k < 100))) {
                re6 re6Var4 = this.r;
                long j9 = this.K;
                yt7 yt7Var = this.w;
                me6 me6Var8 = re6Var4.j;
                pe6 pe6VarD = me6Var8 == null ? re6Var4.d(yt7Var.a, yt7Var.b, yt7Var.c, yt7Var.r) : re6Var4.c(yt7Var.a, me6Var8, j9);
                if (pe6VarD != null) {
                    re6 re6Var5 = this.r;
                    ug0[] ug0VarArr3 = this.c;
                    dc2 dc2Var = this.d;
                    e52 e52Var = this.f.a;
                    yf6 yf6Var = this.s;
                    rha rhaVar = this.e;
                    z7 = z7;
                    me6 me6Var9 = re6Var5.j;
                    me6 me6Var10 = new me6(ug0VarArr3, me6Var9 == null ? 1000000000000L : (me6Var9.o + me6Var9.f.e) - pe6VarD.b, dc2Var, e52Var, yf6Var, pe6VarD, rhaVar);
                    me6 me6Var11 = re6Var5.j;
                    if (me6Var11 == null) {
                        re6Var5.f4042h = me6Var10;
                        re6Var5.f4043i = me6Var10;
                    } else if (me6Var10 != me6Var11.l) {
                        me6Var11.b();
                        me6Var11.l = me6Var10;
                        me6Var11.c();
                    }
                    re6Var5.l = null;
                    re6Var5.j = me6Var10;
                    re6Var5.k++;
                    re6Var5.j();
                    me6Var10.a.r(this, pe6VarD.b);
                    if (this.r.f4042h == me6Var10) {
                        C(pe6VarD.b);
                    }
                    z8 = false;
                    k(false);
                }
                if (this.C) {
                    this.C = p();
                    b0();
                } else {
                    s();
                }
                ug0VarArr = this.a;
                re6 re6Var6 = this.r;
                me6Var2 = re6Var6.f4043i;
                if (me6Var2 != null) {
                    z2 = z7;
                    break;
                }
                if (me6Var2.l == null && !this.A) {
                    if (!me6Var2.d) {
                        z2 = z7;
                        break;
                    }
                    ?? r3 = z8;
                    while (true) {
                        if (r3 >= ug0VarArr.length) {
                            me6 me6Var12 = me6Var2.l;
                            if (me6Var12.d || this.K >= me6Var12.e()) {
                                ?? r10 = me6Var2.n;
                                me6 me6Var13 = re6Var6.f4043i;
                                jna.h((me6Var13 == null || me6Var13.l == null) ? z8 : z7);
                                re6Var6.f4043i = re6Var6.f4043i.l;
                                re6Var6.j();
                                me6 me6Var14 = re6Var6.f4043i;
                                ?? r12 = me6Var14.n;
                                kda kdaVar = this.w.a;
                                z2 = z7;
                                e0(kdaVar, me6Var14.f.a, kdaVar, me6Var2.f.a, C.TIME_UNSET);
                                if (me6Var14.d && me6Var14.a.readDiscontinuity() != j7) {
                                    long jE = me6Var14.e();
                                    int length3 = ug0VarArr.length;
                                    for (?? r4 = z8; r4 < length3; r4++) {
                                        ug0 ug0Var2 = ug0VarArr[r4];
                                        if (ug0Var2.g != null) {
                                            L(ug0Var2, jE);
                                        }
                                    }
                                    break;
                                }
                                for (?? r6 = z8; r6 < ug0VarArr.length; r6++) {
                                    boolean zL = r10.l(r6);
                                    boolean zL2 = r12.l(r6);
                                    if (zL && !ug0VarArr[r6].k) {
                                        boolean z13 = this.c[r6].a == -2 ? z2 : z8;
                                        ns8 ns8Var = ((ns8[]) r10.d)[r6];
                                        ns8 ns8Var2 = ((ns8[]) r12.d)[r6];
                                        if (!zL2 || !ns8Var2.equals(ns8Var) || z13) {
                                            L(ug0VarArr[r6], me6Var14.e());
                                        }
                                    }
                                }
                                break;
                            }
                        } else {
                            ug0 ug0Var3 = ug0VarArr[r3];
                            x49 x49Var3 = me6Var2.c[r3];
                            if (ug0Var3.g == x49Var3) {
                                if (x49Var3 != null && !ug0Var3.f()) {
                                    me6 me6Var15 = me6Var2.l;
                                    if (!me6Var2.f.f || !me6Var15.d || (!(ug0Var3 instanceof uaa) && !(ug0Var3 instanceof com.google.android.exoplayer2.metadata.a) && ug0Var3.j < me6Var15.e())) {
                                    }
                                }
                                r3++;
                            }
                        }
                        z2 = z7;
                        break;
                    }
                }
                z2 = z7;
                if (me6Var2.f.f3877i || this.A) {
                    for (r1 = z8; r1 < ug0VarArr.length; r1++) {
                        ug0 ug0Var4 = ug0VarArr[r1];
                        x49Var2 = me6Var2.c[r1];
                        if (x49Var2 == null && ug0Var4.g == x49Var2 && ug0Var4.f()) {
                            long j10 = me6Var2.f.e;
                            L(ug0Var4, (j10 == j7 || j10 == j6) ? j7 : me6Var2.o + j10);
                        }
                    }
                }
                re6 re6Var7 = this.r;
                me6Var3 = re6Var7.f4043i;
                if (me6Var3 != null && re6Var7.f4042h != me6Var3 && !me6Var3.g) {
                    r2 = me6Var3.n;
                    x49VarArr = me6Var3.c;
                    z11 = z8;
                    r5 = z11;
                    while (true) {
                        ug0VarArr2 = this.a;
                        if (r5 < ug0VarArr2.length) {
                            break;
                        }
                        ug0Var = ug0VarArr2[r5];
                        if (q(ug0Var)) {
                            if (ug0Var.g != x49VarArr[r5]) {
                                z12 = z2;
                            } else {
                                z12 = z8;
                            }
                            if (r2.l(r5) || z12) {
                                if (!ug0Var.k) {
                                    r7 = ((gg3[]) r2.e)[r5];
                                    if (r7 != 0) {
                                        length2 = r7.length();
                                    } else {
                                        length2 = z8;
                                    }
                                    ox3VarArr = new ox3[length2];
                                    for (r11 = z8; r11 < length2; r11++) {
                                        ox3VarArr[r11] = r7.getFormat(r11);
                                    }
                                    ug0Var.r(ox3VarArr, x49VarArr[r5], me6Var3.e(), me6Var3.o);
                                } else if (ug0Var.g()) {
                                    d(ug0Var);
                                } else {
                                    z11 = z2;
                                }
                            }
                        }
                        r5++;
                    }
                    if (!z11) {
                        f(new boolean[ug0VarArr2.length]);
                    }
                }
                re6Var = this.r;
                z9 = z8;
                while (W() && !this.A && (me6Var4 = re6Var.f4042h) != null && (me6Var5 = me6Var4.l) != null && this.K >= me6Var5.e() && me6Var5.g) {
                    if (z9) {
                        t();
                    }
                    me6VarA = re6Var.a();
                    me6VarA.getClass();
                    if (this.w.b.a.equals(me6VarA.f.a.a)) {
                        ye6Var = this.w.b;
                        if (ye6Var.b == -1) {
                            ye6Var2 = me6VarA.f.a;
                            if (ye6Var2.b == -1 || ye6Var.e == ye6Var2.e) {
                                z10 = z8;
                            } else {
                                z10 = z2;
                            }
                        } else {
                            z10 = z8;
                        }
                    } else {
                        z10 = z8;
                    }
                    pe6 pe6Var = me6VarA.f;
                    ye6 ye6Var3 = pe6Var.a;
                    boolean z14 = z10;
                    long j11 = pe6Var.b;
                    this.w = o(ye6Var3, j11, pe6Var.c, j11, !z14, 0);
                    B();
                    d0();
                    z8 = z8;
                    z9 = z2;
                }
                z = z8;
                j = j7;
            } else {
                j7 = -9223372036854775807L;
            }
            jUptimeMillis = jUptimeMillis;
            j6 = Long.MIN_VALUE;
            z8 = false;
            if (this.C) {
                this.C = p();
                b0();
            } else {
                s();
            }
            ug0VarArr = this.a;
            re6 re6Var8 = this.r;
            me6Var2 = re6Var8.f4043i;
            if (me6Var2 != null) {
                z2 = z7;
                break;
            }
            if (me6Var2.l == null) {
                z2 = z7;
                if (me6Var2.f.f3877i) {
                    while (r1 < ug0VarArr.length) {
                        ug0 ug0Var5 = ug0VarArr[r1];
                        x49Var2 = me6Var2.c[r1];
                        if (x49Var2 == null) {
                        }
                    }
                } else {
                    while (r1 < ug0VarArr.length) {
                        ug0 ug0Var6 = ug0VarArr[r1];
                        x49Var2 = me6Var2.c[r1];
                        if (x49Var2 == null) {
                        }
                    }
                }
            } else {
                z2 = z7;
                if (me6Var2.f.f3877i) {
                    while (r1 < ug0VarArr.length) {
                        ug0 ug0Var7 = ug0VarArr[r1];
                        x49Var2 = me6Var2.c[r1];
                        if (x49Var2 == null) {
                        }
                    }
                } else {
                    while (r1 < ug0VarArr.length) {
                        ug0 ug0Var8 = ug0VarArr[r1];
                        x49Var2 = me6Var2.c[r1];
                        if (x49Var2 == null) {
                        }
                    }
                }
            }
            re6 re6Var9 = this.r;
            me6Var3 = re6Var9.f4043i;
            if (me6Var3 != null) {
                r2 = me6Var3.n;
                x49VarArr = me6Var3.c;
                z11 = z8;
                r5 = z11;
                while (true) {
                    ug0VarArr2 = this.a;
                    if (r5 < ug0VarArr2.length) {
                        break;
                        break;
                    }
                    ug0Var = ug0VarArr2[r5];
                    if (q(ug0Var)) {
                        if (ug0Var.g != x49VarArr[r5]) {
                            z12 = z2;
                        } else {
                            z12 = z8;
                        }
                        if (r2.l(r5)) {
                            if (!ug0Var.k) {
                                r7 = ((gg3[]) r2.e)[r5];
                                if (r7 != 0) {
                                    length2 = r7.length();
                                } else {
                                    length2 = z8;
                                }
                                ox3VarArr = new ox3[length2];
                                while (r11 < length2) {
                                    ox3VarArr[r11] = r7.getFormat(r11);
                                }
                                ug0Var.r(ox3VarArr, x49VarArr[r5], me6Var3.e(), me6Var3.o);
                            } else if (ug0Var.g()) {
                                d(ug0Var);
                            } else {
                                z11 = z2;
                            }
                        } else if (!ug0Var.k) {
                            r7 = ((gg3[]) r2.e)[r5];
                            if (r7 != 0) {
                                length2 = r7.length();
                            } else {
                                length2 = z8;
                            }
                            ox3VarArr = new ox3[length2];
                            while (r11 < length2) {
                                ox3VarArr[r11] = r7.getFormat(r11);
                            }
                            ug0Var.r(ox3VarArr, x49VarArr[r5], me6Var3.e(), me6Var3.o);
                        } else if (ug0Var.g()) {
                            d(ug0Var);
                        } else {
                            z11 = z2;
                        }
                    }
                    r5++;
                }
                if (!z11) {
                    f(new boolean[ug0VarArr2.length]);
                }
            }
            re6Var = this.r;
            z9 = z8;
            while (W()) {
                if (z9) {
                    t();
                }
                me6VarA = re6Var.a();
                me6VarA.getClass();
                if (this.w.b.a.equals(me6VarA.f.a.a)) {
                    ye6Var = this.w.b;
                    if (ye6Var.b == -1) {
                        ye6Var2 = me6VarA.f.a;
                        if (ye6Var2.b == -1) {
                            z10 = z8;
                        } else {
                            z10 = z8;
                        }
                    } else {
                        z10 = z8;
                    }
                } else {
                    z10 = z8;
                }
                pe6 pe6Var2 = me6VarA.f;
                ye6 ye6Var4 = pe6Var2.a;
                boolean z15 = z10;
                long j12 = pe6Var2.b;
                this.w = o(ye6Var4, j12, pe6Var2.c, j12, !z15, 0);
                B();
                d0();
                z8 = z8;
                z9 = z2;
            }
            z = z8;
            j = j7;
        }
        int i4 = this.w.e;
        if (i4 == z2 || i4 == 4) {
            return;
        }
        me6 me6Var16 = this.r.f4042h;
        if (me6Var16 == null) {
            this.f968h.a.sendEmptyMessageAtTime(2, jUptimeMillis + 10);
            return;
        }
        iw6.i("doSomeWork");
        d0();
        if (me6Var16.d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            me6Var16.a.b(this.w.r - this.m);
            ?? r8 = z;
            z3 = z2;
            z4 = z3;
            while (true) {
                ug0[] ug0VarArr4 = this.a;
                if (r8 >= ug0VarArr4.length) {
                    break;
                }
                ug0 ug0Var9 = ug0VarArr4[r8];
                if (q(ug0Var9)) {
                    j5 = j;
                    ug0Var9.q(this.K, jElapsedRealtime);
                    z3 = (z3 && ug0Var9.g()) ? true : z;
                    boolean z16 = me6Var16.c[r8] != ug0Var9.g ? true : z;
                    boolean z17 = (z16 || ((z16 || !ug0Var9.f()) ? z : true) || ug0Var9.h() || ug0Var9.g()) ? true : z;
                    z4 = (z4 && z17) ? true : z;
                    if (!z17) {
                        x49 x49Var4 = ug0Var9.g;
                        x49Var4.getClass();
                        x49Var4.maybeThrowError();
                    }
                } else {
                    j5 = j;
                }
                j = j5;
                r8++;
            }
            j2 = j;
        } else {
            j2 = j;
            me6Var16.a.maybeThrowPrepareError();
            z3 = true;
            z4 = true;
        }
        long j13 = me6Var16.f.e;
        boolean z18 = (z3 && me6Var16.d && (j13 == j2 || j13 <= this.w.r)) ? true : z;
        if (z18 && this.A) {
            this.A = z;
            Q(this.w.m, 5, z, z);
        }
        if (z18 && me6Var16.f.f3877i) {
            V(4);
            a0();
        } else {
            yt7 yt7Var2 = this.w;
            if (yt7Var2.e == 2) {
                re6 re6Var10 = this.r;
                if (this.I == 0) {
                    zR = r();
                } else if (z4) {
                    if (yt7Var2.g) {
                        long j14 = X(yt7Var2.a, re6Var10.f4042h.f.a) ? this.t.f2922i : j2;
                        me6 me6Var17 = re6Var10.j;
                        boolean z19 = (!me6Var17.d || (me6Var17.e && me6Var17.a.getBufferedPositionUs() != j6) || !me6Var17.f.f3877i) ? z : true;
                        boolean z20 = (!me6Var17.f.a.a() || me6Var17.d) ? z : true;
                        if (!z19 && !z20) {
                            k92 k92Var = this.f;
                            long j15 = this.w.p;
                            me6 me6Var18 = this.r.j;
                            long jMax = me6Var18 == null ? 0L : Math.max(0L, j15 - (this.K - me6Var18.o));
                            float f = this.n.mo825getPlaybackParameters().a;
                            boolean z21 = this.B;
                            k92Var.getClass();
                            if (f != 1.0f) {
                                jMax = Math.round(jMax / ((double) f));
                            }
                            long jMin = z21 ? k92Var.e : k92Var.d;
                            if (j14 != j2) {
                                jMin = Math.min(j14 / 2, jMin);
                            }
                            if (jMin > 0 && jMax < jMin) {
                                e52 e52Var2 = k92Var.a;
                                synchronized (e52Var2) {
                                    i2 = e52Var2.e * e52Var2.c;
                                }
                                if (i2 < k92Var.f3465h) {
                                    zR = z;
                                }
                            }
                        }
                    }
                    zR = true;
                } else {
                    zR = z;
                }
                if (zR) {
                    V(3);
                    this.N = null;
                    if (W()) {
                        Y();
                    }
                } else if (this.w.e == 3 && (this.I != 0 ? !z4 : !r())) {
                    this.B = W();
                    V(2);
                    if (this.B) {
                        for (me6Var = this.r.f4042h; me6Var != null; me6Var = me6Var.l) {
                            gg3VarArr = (gg3[]) me6Var.n.e;
                            length = gg3VarArr.length;
                            for (r9 = z; r9 < length; r9++) {
                                gg3Var = gg3VarArr[r9];
                                if (gg3Var != null) {
                                    gg3Var.b();
                                }
                            }
                        }
                        h92Var = this.t;
                        j3 = h92Var.f2922i;
                        if (j3 != j2) {
                            long j16 = j3 + h92Var.c;
                            h92Var.f2922i = j16;
                            j4 = h92Var.f2921h;
                            if (j4 != j2 && j16 > j4) {
                                h92Var.f2922i = j4;
                            }
                            h92Var.m = j2;
                        }
                    }
                    a0();
                }
            } else if (this.w.e == 3) {
                this.B = W();
                V(2);
                if (this.B) {
                    while (me6Var != null) {
                        gg3VarArr = (gg3[]) me6Var.n.e;
                        length = gg3VarArr.length;
                        while (r9 < length) {
                            gg3Var = gg3VarArr[r9];
                            if (gg3Var != null) {
                                gg3Var.b();
                            }
                        }
                    }
                    h92Var = this.t;
                    j3 = h92Var.f2922i;
                    if (j3 != j2) {
                        long j17 = j3 + h92Var.c;
                        h92Var.f2922i = j17;
                        j4 = h92Var.f2921h;
                        if (j4 != j2) {
                            h92Var.f2922i = j4;
                        }
                        h92Var.m = j2;
                    }
                }
                a0();
            }
        }
        if (this.w.e == 2) {
            ?? r13 = z;
            while (true) {
                ug0[] ug0VarArr5 = this.a;
                if (r13 >= ug0VarArr5.length) {
                    break;
                }
                if (q(ug0VarArr5[r13]) && (x49Var = this.a[r13].g) == me6Var16.c[r13]) {
                    x49Var.getClass();
                    x49Var.maybeThrowError();
                }
                r13++;
            }
            yt7 yt7Var3 = this.w;
            if (yt7Var3.g || yt7Var3.q >= 500000 || !p()) {
                this.O = C.TIME_UNSET;
            } else {
                long j18 = this.O;
                g5a g5aVar = this.p;
                if (j18 == C.TIME_UNSET) {
                    g5aVar.getClass();
                    this.O = SystemClock.elapsedRealtime();
                } else {
                    g5aVar.getClass();
                    if (SystemClock.elapsedRealtime() - this.O >= 4000) {
                        j2b.h("Playback stuck buffering and not loading");
                        return;
                    }
                }
            }
        } else {
            this.O = C.TIME_UNSET;
        }
        boolean z22 = (W() && this.w.e == 3) ? true : z;
        boolean z23 = (this.H && this.G && z22) ? true : z;
        yt7 yt7Var4 = this.w;
        if (yt7Var4.o != z23) {
            z5 = z23;
            this.w = new yt7(yt7Var4.a, yt7Var4.b, yt7Var4.c, yt7Var4.d, yt7Var4.e, yt7Var4.f, yt7Var4.g, yt7Var4.f4657h, yt7Var4.f4658i, yt7Var4.j, yt7Var4.k, yt7Var4.l, yt7Var4.m, yt7Var4.n, yt7Var4.p, yt7Var4.q, yt7Var4.r, z5);
            z6 = false;
        } else {
            z5 = z23;
            z6 = z;
        }
        this.G = z6;
        if (!z5 && (i3 = this.w.e) != 4) {
            if (z22 || i3 == 2) {
                this.f968h.a.sendEmptyMessageAtTime(2, jUptimeMillis + 10);
            } else if (i3 == 3 && this.I != 0) {
                this.f968h.a.sendEmptyMessageAtTime(2, jUptimeMillis + 1000);
            }
        }
        iw6.t();
    }

    public final void e0(kda kdaVar, ye6 ye6Var, kda kdaVar2, ye6 ye6Var2, long j) {
        boolean zX = X(kdaVar, ye6Var);
        Object obj = ye6Var.a;
        if (!zX) {
            zt7 zt7Var = ye6Var.a() ? zt7.d : this.w.n;
            m92 m92Var = this.n;
            if (m92Var.mo825getPlaybackParameters().equals(zt7Var)) {
                return;
            }
            m92Var.a(zt7Var);
            return;
        }
        hda hdaVar = this.l;
        int i2 = kdaVar.g(obj, hdaVar).c;
        jda jdaVar = this.k;
        kdaVar.n(i2, jdaVar);
        md6 md6Var = jdaVar.j;
        int i3 = iya.a;
        h92 h92Var = this.t;
        h92Var.getClass();
        h92Var.d = iya.y(md6Var.a);
        h92Var.g = iya.y(md6Var.b);
        h92Var.f2921h = iya.y(md6Var.c);
        float f = md6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        h92Var.k = f;
        float f2 = md6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        h92Var.j = f2;
        if (f == 1.0f && f2 == 1.0f) {
            h92Var.d = C.TIME_UNSET;
        }
        h92Var.a();
        if (j != C.TIME_UNSET) {
            h92Var.e = g(kdaVar, obj, j);
            h92Var.a();
            return;
        }
        if (iya.a(!kdaVar2.p() ? kdaVar2.m(kdaVar2.g(ye6Var2.a, hdaVar).c, jdaVar, 0L).a : null, jdaVar.a)) {
            return;
        }
        h92Var.e = C.TIME_UNSET;
        h92Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    public final void f(boolean[] zArr) throws ExoPlaybackException {
        ug0[] ug0VarArr;
        Set set;
        rha rhaVar;
        int i2;
        ug0[] ug0VarArr2;
        nb6 nb6Var;
        re6 re6Var = this.r;
        me6 me6Var = re6Var.f4043i;
        rha rhaVar2 = me6Var.n;
        int i3 = 0;
        while (true) {
            ug0VarArr = this.a;
            int length = ug0VarArr.length;
            set = this.b;
            if (i3 >= length) {
                break;
            }
            if (!rhaVar2.l(i3) && set.remove(ug0VarArr[i3])) {
                ug0VarArr[i3].s();
            }
            i3++;
        }
        int i4 = 0;
        while (i4 < ug0VarArr.length) {
            if (rhaVar2.l(i4)) {
                boolean z = zArr[i4];
                ug0 ug0Var = ug0VarArr[i4];
                if (q(ug0Var)) {
                    rhaVar = rhaVar2;
                    i2 = i4;
                    ug0VarArr2 = ug0VarArr;
                } else {
                    me6 me6Var2 = re6Var.f4043i;
                    boolean z2 = me6Var2 == re6Var.f4042h;
                    rha rhaVar3 = me6Var2.n;
                    ns8 ns8Var = ((ns8[]) rhaVar3.d)[i4];
                    gg3 gg3Var = ((gg3[]) rhaVar3.e)[i4];
                    int length2 = gg3Var != null ? gg3Var.length() : 0;
                    ox3[] ox3VarArr = new ox3[length2];
                    for (int i5 = 0; i5 < length2; i5++) {
                        ox3VarArr[i5] = gg3Var.getFormat(i5);
                    }
                    boolean z3 = W() && this.w.e == 3;
                    boolean z4 = !z && z3;
                    this.I++;
                    set.add(ug0Var);
                    x49 x49Var = me6Var2.c[i4];
                    rhaVar = rhaVar2;
                    long j = this.K;
                    long jE = me6Var2.e();
                    i2 = i4;
                    ug0VarArr2 = ug0VarArr;
                    long j2 = me6Var2.o;
                    jna.h(ug0Var.f == 0);
                    ug0Var.c = ns8Var;
                    ug0Var.f = 1;
                    ug0Var.j(z4, z2);
                    ug0Var.r(ox3VarArr, x49Var, jE, j2);
                    ug0Var.k = false;
                    ug0Var.j = j;
                    ug0Var.k(j, z4);
                    ug0Var.handleMessage(11, new vf3(this));
                    m92 m92Var = this.n;
                    m92Var.getClass();
                    nb6 nb6VarD = ug0Var.d();
                    if (nb6VarD != null && nb6VarD != (nb6Var = (nb6) m92Var.g)) {
                        if (nb6Var != null) {
                            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
                        }
                        m92Var.g = nb6VarD;
                        m92Var.f = ug0Var;
                        ((vb6) nb6VarD).a((zt7) ((zt9) m92Var.d).f);
                    }
                    if (z3) {
                        jna.h(ug0Var.f == 1);
                        ug0Var.f = 2;
                        ug0Var.m();
                    }
                }
            } else {
                rhaVar = rhaVar2;
                i2 = i4;
                ug0VarArr2 = ug0VarArr;
            }
            i4 = i2 + 1;
            rhaVar2 = rhaVar;
            ug0VarArr = ug0VarArr2;
        }
        me6Var.g = true;
    }

    public final synchronized void f0(tf3 tf3Var, long j) {
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) tf3Var.get()).booleanValue() && j > 0) {
            try {
                this.p.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            this.p.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final long g(kda kdaVar, Object obj, long j) {
        hda hdaVar = this.l;
        int i2 = kdaVar.g(obj, hdaVar).c;
        jda jdaVar = this.k;
        kdaVar.n(i2, jdaVar);
        if (jdaVar.e == C.TIME_UNSET || !jdaVar.a() || !jdaVar.f3400h) {
            return C.TIME_UNSET;
        }
        long j2 = jdaVar.f;
        int i3 = iya.a;
        return iya.y((j2 == C.TIME_UNSET ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - jdaVar.e) - (j + hdaVar.e);
    }

    public final Pair h(kda kdaVar) {
        if (kdaVar.p()) {
            return Pair.create(yt7.s, 0L);
        }
        Pair pairI = kdaVar.i(this.k, this.l, kdaVar.a(this.E), C.TIME_UNSET);
        ye6 ye6VarM = this.r.m(kdaVar, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (ye6VarM.a()) {
            Object obj = ye6VarM.a;
            hda hdaVar = this.l;
            kdaVar.g(obj, hdaVar);
            jLongValue = ye6VarM.c == hdaVar.f(ye6VarM.b) ? hdaVar.g.b : 0L;
        }
        return Pair.create(ye6VarM, Long.valueOf(jLongValue));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i2;
        me6 me6Var;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 0:
                    w();
                    break;
                case 1:
                    Q(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    e();
                    break;
                case 3:
                    H((bg3) message.obj);
                    break;
                case 4:
                    R((zt7) message.obj);
                    break;
                case 5:
                    this.v = (p99) message.obj;
                    break;
                case 6:
                    Z(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    m((ke6) message.obj);
                    break;
                case 9:
                    i((ke6) message.obj);
                    break;
                case 10:
                    z();
                    break;
                case 11:
                    S(message.arg1);
                    break;
                case 12:
                    T(message.arg1 != 0);
                    break;
                case 13:
                    M(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    ky7 ky7Var = (ky7) message.obj;
                    ky7Var.getClass();
                    J(ky7Var);
                    break;
                case 15:
                    K((ky7) message.obj);
                    break;
                case 16:
                    zt7 zt7Var = (zt7) message.obj;
                    n(zt7Var, zt7Var.a, true, false);
                    break;
                case 17:
                    N((xf3) message.obj);
                    break;
                case 18:
                    b((xf3) message.obj, message.arg1);
                    break;
                case 19:
                    yz0.o(message.obj);
                    v();
                    throw null;
                case 20:
                    y(message.arg1, message.arg2, (pk9) message.obj);
                    break;
                case 21:
                    U((pk9) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    P(message.arg1 != 0);
                    break;
                case 24:
                    O(message.arg1 == 1);
                    break;
                case 25:
                    G(true);
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e) {
            e = e;
            if (e.type == 1 && (me6Var = this.r.f4043i) != null) {
                e = e.copyWithMediaPeriodId(me6Var.f.a);
            }
            if (e.isRecoverable && this.N == null) {
                hw6.v0("Recoverable renderer error", e);
                this.N = e;
                n5a n5aVar = this.f968h;
                l5a l5aVarA = n5aVar.a(25, e);
                Handler handler = n5aVar.a;
                Message message2 = l5aVarA.a;
                message2.getClass();
                handler.sendMessageAtFrontOfQueue(message2);
                l5aVarA.a();
            } else {
                ExoPlaybackException exoPlaybackException = this.N;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.N;
                }
                hw6.X("ExoPlayerImplInternal", "Playback error", e);
                Z(true, false);
                this.w = this.w.d(e);
            }
        } catch (ParserException e2) {
            int i4 = e2.dataType;
            if (i4 == 1) {
                i2 = e2.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i4 == 4) {
                    i2 = e2.contentIsMalformed ? 3002 : 3004;
                }
                j(e2, i3);
            }
            i3 = i2;
            j(e2, i3);
        } catch (DrmSession$DrmSessionException e3) {
            j(e3, e3.errorCode);
        } catch (BehindLiveWindowException e4) {
            j(e4, 1002);
        } catch (DataSourceException e5) {
            j(e5, e5.reason);
        } catch (IOException e6) {
            j(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            hw6.X("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            Z(true, false);
            this.w = this.w.d(exoPlaybackExceptionCreateForUnexpected);
        }
        t();
        return true;
    }

    public final void i(ke6 ke6Var) {
        me6 me6Var = this.r.j;
        if (me6Var == null || me6Var.a != ke6Var) {
            return;
        }
        long j = this.K;
        if (me6Var != null) {
            jna.h(me6Var.l == null);
            if (me6Var.d) {
                me6Var.a.reevaluateBuffer(j - me6Var.o);
            }
        }
        s();
    }

    public final void j(IOException iOException, int i2) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i2);
        me6 me6Var = this.r.f4042h;
        if (me6Var != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(me6Var.f.a);
        }
        hw6.X("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        Z(false, false);
        this.w = this.w.d(exoPlaybackExceptionCreateForSource);
    }

    public final void k(boolean z) {
        me6 me6Var = this.r.j;
        ye6 ye6Var = me6Var == null ? this.w.b : me6Var.f.a;
        boolean zEquals = this.w.k.equals(ye6Var);
        if (!zEquals) {
            this.w = this.w.a(ye6Var);
        }
        yt7 yt7Var = this.w;
        yt7Var.p = me6Var == null ? yt7Var.r : me6Var.d();
        yt7 yt7Var2 = this.w;
        long j = yt7Var2.p;
        me6 me6Var2 = this.r.j;
        yt7Var2.q = me6Var2 != null ? Math.max(0L, j - (this.K - me6Var2.o)) : 0L;
        if ((!zEquals || z) && me6Var != null && me6Var.d) {
            c0(me6Var.n);
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0301 A[Catch: all -> 0x0307, TRY_ENTER, TryCatch #4 {all -> 0x0307, blocks: (B:166:0x0301, B:179:0x031f, B:181:0x0329, B:183:0x032f, B:185:0x0339, B:186:0x0346), top: B:268:0x028c }] */
    /* JADX WARN: Code duplicated, block: B:201:0x036c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0370  */
    /* JADX WARN: Code duplicated, block: B:205:0x0379  */
    /* JADX WARN: Code duplicated, block: B:209:0x0384  */
    /* JADX WARN: Code duplicated, block: B:211:0x038e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:220:0x03af  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:226:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [yt7] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23 */
    /* JADX WARN: Type inference failed for: r19v24 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r2v23, types: [kda] */
    /* JADX WARN: Type inference failed for: r2v28, types: [yt7] */
    /* JADX WARN: Type inference failed for: r2v53, types: [re6] */
    /* JADX WARN: Type inference failed for: r39v0, types: [com.google.android.exoplayer2.a] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40, types: [kda] */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r9v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(kda kdaVar, boolean z) throws Throwable {
        Object obj;
        jda jdaVar;
        long j;
        int iA;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA2;
        boolean z5;
        kda kdaVar2;
        long j2;
        ?? r7;
        boolean z6;
        long j3;
        zf3 zf3Var;
        int i3;
        long jLongValue;
        boolean z7;
        int i4;
        boolean z8;
        boolean z9;
        long j4;
        int iA3;
        boolean z10;
        ?? r19;
        ?? r11;
        ye6 ye6Var;
        long j5;
        ?? r12;
        ?? r110;
        boolean z11;
        boolean z12;
        ?? r111;
        ?? r13;
        ?? r8;
        long j6;
        ug0[] ug0VarArr;
        re6 re6Var;
        kda kdaVar3;
        ?? r112;
        ?? r14;
        ?? r9;
        long j7;
        Object obj2;
        ?? r10;
        int i5;
        ?? r113;
        ?? r15;
        ?? r16;
        yt7 yt7Var = this.w;
        bg3 bg3Var = this.J;
        re6 re6Var2 = this.r;
        int i6 = this.D;
        boolean z13 = this.E;
        jda jdaVar2 = this.k;
        hda hdaVar = this.l;
        ?? r17 = 4;
        if (kdaVar.p()) {
            ye6 ye6Var2 = yt7.s;
            kdaVar2 = kdaVar;
            zf3Var = new zf3(ye6Var2, 0L, C.TIME_UNSET, false, true, false);
            j = 0;
            r19 = ye6Var2;
        } else {
            ye6 ye6Var3 = yt7Var.b;
            Object obj3 = ye6Var3.a;
            kda kdaVar4 = yt7Var.a;
            boolean zP = kdaVar4.p();
            boolean z14 = zP || kdaVar4.g(ye6Var3.a, hdaVar).f;
            long jLongValue2 = (yt7Var.b.a() || z14) ? yt7Var.c : yt7Var.r;
            if (bg3Var != null) {
                Pair pairE = E(kdaVar, bg3Var, true, i6, z13, jdaVar2, hdaVar);
                if (pairE == null) {
                    iA3 = kdaVar.a(z13);
                    j4 = jLongValue2;
                    obj = obj3;
                    z9 = false;
                    z10 = true;
                    z8 = false;
                } else {
                    long j8 = bg3Var.c;
                    obj = pairE.first;
                    if (j8 == C.TIME_UNSET) {
                        int i7 = kdaVar.g(obj, hdaVar).c;
                        jLongValue = jLongValue2;
                        obj = obj3;
                        z7 = false;
                        i4 = i7;
                    } else {
                        jLongValue = ((Long) pairE.second).longValue();
                        z7 = true;
                        i4 = -1;
                    }
                    z8 = z7;
                    z9 = yt7Var.e == 4;
                    j4 = jLongValue;
                    iA3 = i4;
                    z10 = false;
                }
                z2 = z9;
                z3 = z10;
                z4 = z8;
                iA = iA3;
                i2 = -1;
                j = 0;
                jLongValue2 = j4;
                jdaVar = jdaVar2;
            } else {
                obj = obj3;
                if (yt7Var.a.p()) {
                    iA = kdaVar.a(z13);
                    jdaVar = jdaVar2;
                } else if (kdaVar.b(obj) == -1) {
                    Object objF = F(jdaVar2, hdaVar, i6, z13, obj, yt7Var.a, kdaVar);
                    jdaVar = jdaVar2;
                    if (objF == null) {
                        hdaVar = hdaVar;
                        iA2 = kdaVar.a(z13);
                        z5 = true;
                    } else {
                        hdaVar = hdaVar;
                        iA2 = kdaVar.g(objF, hdaVar).c;
                        z5 = false;
                    }
                    iA = iA2;
                    z3 = z5;
                    jLongValue2 = jLongValue2;
                    obj = obj;
                    i2 = -1;
                    j = 0;
                    z2 = false;
                    z4 = false;
                } else {
                    jdaVar = jdaVar2;
                    if (jLongValue2 == C.TIME_UNSET) {
                        iA = kdaVar.g(obj, hdaVar).c;
                    } else if (z14) {
                        yt7Var.a.g(ye6Var3.a, hdaVar);
                        if (yt7Var.a.m(hdaVar.c, jdaVar, 0L).n == yt7Var.a.b(ye6Var3.a)) {
                            j = 0;
                            Pair pairI = kdaVar.i(jdaVar, hdaVar, kdaVar.g(obj, hdaVar).c, jLongValue2 + hdaVar.e);
                            obj = pairI.first;
                            jLongValue2 = ((Long) pairI.second).longValue();
                        } else {
                            j = 0;
                            jLongValue2 = jLongValue2;
                            obj = obj;
                        }
                        iA = -1;
                        i2 = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        j = 0;
                        iA = -1;
                        i2 = -1;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    }
                }
                i2 = -1;
                j = 0;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if (iA != i2) {
                int i8 = iA;
                kdaVar2 = kdaVar;
                Pair pairI2 = kdaVar2.i(jdaVar, hdaVar, i8, C.TIME_UNSET);
                obj = pairI2.first;
                jLongValue2 = ((Long) pairI2.second).longValue();
                j2 = -9223372036854775807L;
            } else {
                kdaVar2 = kdaVar;
                j2 = jLongValue2;
            }
            ye6 ye6VarM = re6Var2.m(kdaVar2, obj, jLongValue2);
            int i9 = ye6VarM.e;
            r7 = (!ye6Var3.a.equals(obj) || ye6Var3.a() || ye6VarM.a() || !(i9 == i2 || ((i3 = ye6Var3.e) != i2 && i9 >= i3))) ? 0 : 1;
            hda hdaVarG = kdaVar2.g(obj, hdaVar);
            if (z14 || jLongValue2 != j2) {
                z6 = false;
            } else {
                Object obj4 = ye6Var3.a;
                int i10 = ye6Var3.c;
                int i11 = ye6Var3.b;
                if (obj4.equals(ye6VarM.a) && (!(ye6Var3.a() && hdaVarG.g(i11)) ? ye6VarM.a() && hdaVarG.g(ye6VarM.b) : !(hdaVarG.e(i11, i10) == 4 || hdaVarG.e(i11, i10) == 2))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if (r7 != 0 || z6) {
                ye6VarM = ye6Var3;
            }
            if (!ye6VarM.a()) {
                j3 = jLongValue2;
            } else if (ye6VarM.equals(ye6Var3)) {
                jLongValue2 = yt7Var.r;
                j3 = jLongValue2;
            } else {
                kdaVar2.g(ye6VarM.a, hdaVar);
                j3 = ye6VarM.c == hdaVar.f(ye6VarM.b) ? hdaVar.g.b : j;
            }
            zf3Var = new zf3(ye6VarM, j3, j2, z2, z3, z4);
            r19 = zP;
        }
        ye6 ye6Var4 = (ye6) zf3Var.f;
        long j9 = zf3Var.b;
        boolean z15 = zf3Var.c;
        long jI = zf3Var.a;
        boolean z16 = (this.w.b.equals(ye6Var4) && jI == this.w.r) ? false : true;
        try {
            if (zf3Var.d) {
                try {
                    z11 = true;
                    if (this.w.e != 1) {
                        try {
                            V(4);
                        } catch (Throwable th) {
                            th = th;
                            r11 = kdaVar2;
                            ye6Var = ye6Var4;
                            j5 = j9;
                            r110 = 1;
                            r12 = 0;
                        }
                    }
                    z12 = false;
                    try {
                        A(false, false, false, true);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = kdaVar2;
                        ye6Var = ye6Var4;
                        j5 = j9;
                        r110 = z11;
                        r12 = z12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z11 = true;
                    z12 = false;
                }
            } else {
                z11 = true;
                z12 = false;
            }
            try {
                if (z16) {
                    r7 = kdaVar2;
                    r19 = z11;
                    r17 = z12;
                    if (r7.p()) {
                        r16 = r7;
                        r15 = r17;
                        r113 = r19;
                        ye6Var = ye6Var4;
                        r9 = r16;
                        r14 = r15;
                        r112 = r113;
                    } else {
                        for (me6 me6Var = this.r.f4042h; me6Var != null; me6Var = me6Var.l) {
                            if (me6Var.f.a.equals(ye6Var4)) {
                                r16 = r7;
                                r15 = r17;
                                r113 = r19;
                                me6Var.f = this.r.g(r7, me6Var.f);
                                me6Var.h();
                            } else {
                                r16 = r7;
                                r15 = r17;
                                r113 = r19;
                            }
                        }
                        try {
                            r16 = r7;
                            r15 = r17;
                            r113 = r19;
                            re6 re6Var3 = this.r;
                            ye6Var = ye6Var4;
                            try {
                                jI = I(ye6Var, jI, re6Var3.f4042h != re6Var3.f4043i ? r19 == true ? 1 : 0 : r17, z15);
                                r9 = r7;
                                r14 = r17;
                                r112 = r19;
                            } catch (Throwable th4) {
                                th = th4;
                                jI = jI;
                                r8 = r7;
                                r13 = r17;
                                r111 = r19;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            ye6Var = ye6Var4;
                            r8 = r7;
                            r13 = r17;
                            r111 = r19;
                        }
                    }
                    yt7 yt7Var2 = this.w;
                    kda kdaVar5 = yt7Var2.a;
                    ye6 ye6Var5 = yt7Var2.b;
                    if (zf3Var.e) {
                        j7 = jI;
                    } else {
                        j7 = -9223372036854775807L;
                    }
                    e0(r9, ye6Var, kdaVar5, ye6Var5, j7);
                    if (z16) {
                        yt7 yt7Var3 = this.w;
                        obj2 = yt7Var3.b.a;
                        kda kdaVar6 = yt7Var3.a;
                        if (z16) {
                            r10 = r14;
                        } else {
                            r10 = r14;
                        }
                        long j10 = this.w.d;
                        if (r9.b(obj2) == -1) {
                            i5 = 4;
                        } else {
                            i5 = 3;
                        }
                        this.w = o(ye6Var, jI, j9, j10, r10, i5);
                    } else {
                        yt7 yt7Var4 = this.w;
                        obj2 = yt7Var4.b.a;
                        kda kdaVar7 = yt7Var4.a;
                        if (z16) {
                            r10 = r14;
                        } else {
                            r10 = r14;
                        }
                        long j11 = this.w.d;
                        if (r9.b(obj2) == -1) {
                            i5 = 4;
                        } else {
                            i5 = 3;
                        }
                        this.w = o(ye6Var, jI, j9, j11, r10, i5);
                    }
                    B();
                    D(r9, this.w.a);
                    this.w = this.w.g(r9);
                    if (!r9.p()) {
                        this.J = null;
                    }
                    k(r14);
                    return;
                }
                try {
                    re6 re6Var4 = this.r;
                    r19 = z11;
                    r17 = z12;
                    try {
                        long j12 = this.K;
                        try {
                            ug0[] ug0VarArr2 = this.a;
                            me6 me6Var2 = re6Var4.f4043i;
                            try {
                                if (me6Var2 != null) {
                                    long j13 = me6Var2.o;
                                    if (me6Var2.d) {
                                        long jMax = j13;
                                        ?? r3 = r17;
                                        while (true) {
                                            if (r3 < ug0VarArr2.length) {
                                                if (q(ug0VarArr2[r3])) {
                                                    ug0 ug0Var = ug0VarArr2[r3];
                                                    ug0VarArr = ug0VarArr2;
                                                    if (ug0Var.g == me6Var2.c[r3]) {
                                                        re6Var = re6Var4;
                                                        long j14 = ug0Var.j;
                                                        if (j14 == Long.MIN_VALUE) {
                                                            kdaVar = kdaVar;
                                                            re6Var4 = re6Var;
                                                            j12 = j12;
                                                            j6 = Long.MIN_VALUE;
                                                            break;
                                                        }
                                                        jMax = Math.max(j14, jMax);
                                                        ye6Var = ye6Var4;
                                                        r8 = r7;
                                                        r13 = r17;
                                                        r111 = r19;
                                                        j5 = j9;
                                                        r11 = r8;
                                                        r12 = r13;
                                                        r110 = r111;
                                                    }
                                                    re6Var4 = re6Var;
                                                    ug0VarArr2 = ug0VarArr;
                                                    r3++;
                                                } else {
                                                    ug0VarArr = ug0VarArr2;
                                                }
                                                re6Var = re6Var4;
                                                re6Var4 = re6Var;
                                                ug0VarArr2 = ug0VarArr;
                                                r3++;
                                            } else {
                                                j6 = jMax;
                                                j12 = j12;
                                            }
                                        }
                                    } else {
                                        j6 = j13;
                                        j12 = j12;
                                        kdaVar = kdaVar;
                                    }
                                    kdaVar3 = kdaVar;
                                    r16 = kdaVar3;
                                    r15 = r17;
                                    r113 = r19;
                                    if (!re6Var4.o(kdaVar, j12, j6)) {
                                        G(r17);
                                        r16 = kdaVar3;
                                        r15 = r17;
                                        r113 = r19;
                                    }
                                    r16 = r7;
                                    r15 = r17;
                                    r113 = r19;
                                    ye6Var = ye6Var4;
                                    r9 = r16;
                                    r14 = r15;
                                    r112 = r113;
                                    yt7 yt7Var5 = this.w;
                                    kda kdaVar8 = yt7Var5.a;
                                    ye6 ye6Var6 = yt7Var5.b;
                                    if (zf3Var.e) {
                                        j7 = jI;
                                    } else {
                                        j7 = -9223372036854775807L;
                                    }
                                    e0(r9, ye6Var, kdaVar8, ye6Var6, j7);
                                    if (z16 || j9 != this.w.c) {
                                        yt7 yt7Var6 = this.w;
                                        obj2 = yt7Var6.b.a;
                                        kda kdaVar9 = yt7Var6.a;
                                        if (z16 || !z || kdaVar9.p() || kdaVar9.g(obj2, this.l).f) {
                                            r10 = r14;
                                        } else {
                                            r10 = r112;
                                        }
                                        long j15 = this.w.d;
                                        if (r9.b(obj2) == -1) {
                                            i5 = 4;
                                        } else {
                                            i5 = 3;
                                        }
                                        this.w = o(ye6Var, jI, j9, j15, r10, i5);
                                    }
                                    B();
                                    D(r9, this.w.a);
                                    this.w = this.w.g(r9);
                                    if (!r9.p()) {
                                        this.J = null;
                                    }
                                    k(r14);
                                    return;
                                }
                                j6 = j;
                                kdaVar3 = kdaVar;
                                r16 = kdaVar3;
                                r15 = r17;
                                r113 = r19;
                                if (!re6Var4.o(kdaVar, j12, j6)) {
                                    G(r17);
                                    r16 = kdaVar3;
                                    r15 = r17;
                                    r113 = r19;
                                }
                                r16 = r7;
                                r15 = r17;
                                r113 = r19;
                                ye6Var = ye6Var4;
                                r9 = r16;
                                r14 = r15;
                                r112 = r113;
                                yt7 yt7Var7 = this.w;
                                kda kdaVar10 = yt7Var7.a;
                                ye6 ye6Var7 = yt7Var7.b;
                                if (zf3Var.e) {
                                    j7 = jI;
                                } else {
                                    j7 = -9223372036854775807L;
                                }
                                e0(r9, ye6Var, kdaVar10, ye6Var7, j7);
                                if (z16) {
                                    yt7 yt7Var8 = this.w;
                                    obj2 = yt7Var8.b.a;
                                    kda kdaVar11 = yt7Var8.a;
                                    if (z16) {
                                        r10 = r14;
                                    } else {
                                        r10 = r14;
                                    }
                                    long j16 = this.w.d;
                                    if (r9.b(obj2) == -1) {
                                        i5 = 4;
                                    } else {
                                        i5 = 3;
                                    }
                                    this.w = o(ye6Var, jI, j9, j16, r10, i5);
                                } else {
                                    yt7 yt7Var9 = this.w;
                                    obj2 = yt7Var9.b.a;
                                    kda kdaVar12 = yt7Var9.a;
                                    if (z16) {
                                        r10 = r14;
                                    } else {
                                        r10 = r14;
                                    }
                                    long j17 = this.w.d;
                                    if (r9.b(obj2) == -1) {
                                        i5 = 4;
                                    } else {
                                        i5 = 3;
                                    }
                                    this.w = o(ye6Var, jI, j9, j17, r10, i5);
                                }
                                B();
                                D(r9, this.w.a);
                                this.w = this.w.g(r9);
                                if (!r9.p()) {
                                    this.J = null;
                                }
                                k(r14);
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                r7 = kdaVar;
                            }
                            break;
                        } catch (Throwable th7) {
                            th = th7;
                            r7 = kdaVar;
                            r17 = r17;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r7 = kdaVar;
                    r19 = z11;
                    r17 = z12;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            r11 = kdaVar2;
            ye6Var = ye6Var4;
            j5 = j9;
            r12 = 0;
            r110 = 1;
        }
        yt7 yt7Var10 = this.w;
        kda kdaVar13 = yt7Var10.a;
        ye6 ye6Var8 = yt7Var10.b;
        ye6 ye6Var9 = ye6Var;
        ?? r2 = r11;
        e0(r2, ye6Var9, kdaVar13, ye6Var8, zf3Var.e ? jI : -9223372036854775807L);
        if (z16 || j5 != this.w.c) {
            yt7 yt7Var11 = this.w;
            Object obj5 = yt7Var11.b.a;
            kda kdaVar14 = yt7Var11.a;
            this.w = o(ye6Var9, jI, j5, this.w.d, (!z16 || !z || kdaVar14.p() || kdaVar14.g(obj5, this.l).f) ? r12 : r110, r2.b(obj5) == -1 ? 4 : 3);
        }
        B();
        D(r2, this.w.a);
        this.w = this.w.g(r2);
        if (!r2.p()) {
            this.J = null;
        }
        k(r12);
        throw th;
    }

    public final void m(ke6 ke6Var) throws ExoPlaybackException {
        a aVar;
        re6 re6Var = this.r;
        me6 me6Var = re6Var.j;
        if (me6Var == null || me6Var.a != ke6Var) {
            return;
        }
        float f = this.n.mo825getPlaybackParameters().a;
        kda kdaVar = this.w.a;
        me6Var.d = true;
        me6Var.m = me6Var.a.getTrackGroups();
        rha rhaVarG = me6Var.g(f, kdaVar);
        pe6 pe6Var = me6Var.f;
        long jMax = pe6Var.b;
        long j = pe6Var.e;
        if (j != C.TIME_UNSET && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = me6Var.a(rhaVarG, jMax, false, new boolean[me6Var.f3634i.length]);
        long j2 = me6Var.o;
        pe6 pe6Var2 = me6Var.f;
        me6Var.o = (pe6Var2.b - jA) + j2;
        me6Var.f = pe6Var2.b(jA);
        c0(me6Var.n);
        if (me6Var == re6Var.f4042h) {
            C(me6Var.f.b);
            f(new boolean[this.a.length]);
            yt7 yt7Var = this.w;
            ye6 ye6Var = yt7Var.b;
            long j3 = me6Var.f.b;
            aVar = this;
            aVar.w = aVar.o(ye6Var, j3, yt7Var.c, j3, false, 5);
        } else {
            aVar = this;
        }
        aVar.s();
    }

    public final void n(zt7 zt7Var, float f, boolean z, boolean z2) {
        int i2;
        if (z) {
            if (z2) {
                this.x.a(1);
            }
            this.w = this.w.e(zt7Var);
        }
        float f2 = zt7Var.a;
        me6 me6Var = this.r.f4042h;
        while (true) {
            i2 = 0;
            if (me6Var == null) {
                break;
            }
            gg3[] gg3VarArr = (gg3[]) me6Var.n.e;
            int length = gg3VarArr.length;
            while (i2 < length) {
                gg3 gg3Var = gg3VarArr[i2];
                if (gg3Var != null) {
                    gg3Var.onPlaybackSpeed(f2);
                }
                i2++;
            }
            me6Var = me6Var.l;
        }
        ug0[] ug0VarArr = this.a;
        int length2 = ug0VarArr.length;
        while (i2 < length2) {
            ug0 ug0Var = ug0VarArr[i2];
            if (ug0Var != null) {
                ug0Var.t(f, zt7Var.a);
            }
            i2++;
        }
    }

    public final yt7 o(ye6 ye6Var, long j, long j2, long j3, boolean z, int i2) {
        this.M = (!this.M && j == this.w.r && ye6Var.equals(this.w.b)) ? false : true;
        B();
        yt7 yt7Var = this.w;
        xga xgaVar = yt7Var.f4657h;
        rha rhaVar = yt7Var.f4658i;
        List listOf = yt7Var.j;
        if (this.s.g) {
            me6 me6Var = this.r.f4042h;
            xgaVar = me6Var == null ? xga.d : me6Var.m;
            rhaVar = me6Var == null ? this.e : me6Var.n;
            gg3[] gg3VarArr = (gg3[]) rhaVar.e;
            ev4 ev4Var = new ev4(4);
            boolean z2 = false;
            for (gg3 gg3Var : gg3VarArr) {
                if (gg3Var != null) {
                    Metadata metadata = gg3Var.getFormat(0).j;
                    if (metadata == null) {
                        ev4Var.d(new Metadata(new Metadata.Entry[0]));
                    } else {
                        ev4Var.d(metadata);
                        z2 = true;
                    }
                }
            }
            listOf = z2 ? ev4Var.b() : ImmutableList.of();
            if (me6Var != null) {
                pe6 pe6Var = me6Var.f;
                if (pe6Var.c != j2) {
                    me6Var.f = pe6Var.a(j2);
                }
            }
        } else if (!ye6Var.equals(yt7Var.b)) {
            xgaVar = xga.d;
            rhaVar = this.e;
            listOf = ImmutableList.of();
        }
        rha rhaVar2 = rhaVar;
        List list = listOf;
        xga xgaVar2 = xgaVar;
        if (z) {
            yf3 yf3Var = this.x;
            if (!yf3Var.d || yf3Var.e == 5) {
                yf3Var.a = true;
                yf3Var.d = true;
                yf3Var.e = i2;
            } else {
                jna.d(i2 == 5);
            }
        }
        yt7 yt7Var2 = this.w;
        long j4 = yt7Var2.p;
        me6 me6Var2 = this.r.j;
        return yt7Var2.b(ye6Var, j, j2, j3, me6Var2 == null ? 0L : Math.max(0L, j4 - (this.K - me6Var2.o)), xgaVar2, rhaVar2, list);
    }

    public final boolean p() {
        me6 me6Var = this.r.j;
        if (me6Var == null) {
            return false;
        }
        return (!me6Var.d ? 0L : me6Var.a.getNextLoadPositionUs()) != Long.MIN_VALUE;
    }

    public final boolean r() {
        me6 me6Var = this.r.f4042h;
        long j = me6Var.f.e;
        if (me6Var.d) {
            return j == C.TIME_UNSET || this.w.r < j || !W();
        }
        return false;
    }

    public final void s() {
        boolean zC;
        if (p()) {
            me6 me6Var = this.r.j;
            long nextLoadPositionUs = !me6Var.d ? 0L : me6Var.a.getNextLoadPositionUs();
            me6 me6Var2 = this.r.j;
            long jMax = me6Var2 == null ? 0L : Math.max(0L, nextLoadPositionUs - (this.K - me6Var2.o));
            me6 me6Var3 = this.r.f4042h;
            zC = this.f.c(jMax, this.n.mo825getPlaybackParameters().a);
            if (!zC && jMax < 500000 && this.m > 0) {
                this.r.f4042h.a.b(this.w.r);
                zC = this.f.c(jMax, this.n.mo825getPlaybackParameters().a);
            }
        } else {
            zC = false;
        }
        this.C = zC;
        if (zC) {
            me6 me6Var4 = this.r.j;
            long j = this.K;
            jna.h(me6Var4.l == null);
            me6Var4.a.continueLoading(j - me6Var4.o);
        }
        b0();
    }

    public final void t() {
        yf3 yf3Var = this.x;
        yt7 yt7Var = this.w;
        boolean z = yf3Var.a | (yf3Var.b != yt7Var);
        yf3Var.a = z;
        yf3Var.b = yt7Var;
        if (z) {
            sf3 sf3Var = this.q.a;
            sf3Var.f4127i.a.post(new ld2(14, sf3Var, yf3Var));
            this.x = new yf3(this.w);
        }
    }

    public final void u() throws Throwable {
        l(this.s.d(), true);
    }

    public final void v() {
        this.x.a(1);
        throw null;
    }

    public final void w() {
        this.x.a(1);
        A(false, false, false, true);
        this.f.b(false);
        V(this.w.a.p() ? 4 : 2);
        n62 n62Var = this.g;
        n62Var.getClass();
        yf6 yf6Var = this.s;
        ArrayList arrayList = (ArrayList) yf6Var.b;
        jna.h(!yf6Var.g);
        yf6Var.m = n62Var;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xf6 xf6Var = (xf6) arrayList.get(i2);
            yf6Var.k(xf6Var);
            ((HashSet) yf6Var.f).add(xf6Var);
        }
        yf6Var.g = true;
        this.f968h.c(2);
    }

    public final void x() {
        A(true, false, true, false);
        this.f.b(true);
        V(1);
        this.f969i.quit();
        synchronized (this) {
            this.y = true;
            notifyAll();
        }
    }

    public final void y(int i2, int i3, pk9 pk9Var) throws Throwable {
        this.x.a(1);
        yf6 yf6Var = this.s;
        yf6Var.getClass();
        jna.d(i2 >= 0 && i2 <= i3 && i3 <= ((ArrayList) yf6Var.b).size());
        yf6Var.l = pk9Var;
        yf6Var.n(i2, i3);
        l(yf6Var.d(), false);
    }

    public final void z() throws ExoPlaybackException {
        int i2;
        float f = this.n.mo825getPlaybackParameters().a;
        re6 re6Var = this.r;
        me6 me6Var = re6Var.f4042h;
        me6 me6Var2 = re6Var.f4043i;
        boolean z = true;
        for (me6 me6Var3 = me6Var; me6Var3 != null && me6Var3.d; me6Var3 = me6Var3.l) {
            rha rhaVarG = me6Var3.g(f, this.w.a);
            rha rhaVar = me6Var3.n;
            gg3[] gg3VarArr = (gg3[]) rhaVarG.e;
            boolean z2 = false;
            if (rhaVar != null && ((gg3[]) rhaVar.e).length == gg3VarArr.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= gg3VarArr.length) {
                        if (me6Var3 == me6Var2) {
                            z = false;
                        }
                    } else if (rhaVarG.h(rhaVar, i3)) {
                        i3++;
                    }
                }
            }
            re6 re6Var2 = this.r;
            if (z) {
                me6 me6Var4 = re6Var2.f4042h;
                boolean zK = re6Var2.k(me6Var4);
                boolean[] zArr = new boolean[this.a.length];
                long jA = me6Var4.a(rhaVarG, this.w.r, zK, zArr);
                yt7 yt7Var = this.w;
                if (yt7Var.e != 4 && jA != yt7Var.r) {
                    z2 = true;
                }
                yt7 yt7Var2 = this.w;
                i2 = 4;
                this.w = o(yt7Var2.b, jA, yt7Var2.c, yt7Var2.d, z2, 5);
                if (z2) {
                    C(jA);
                }
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = 0;
                while (true) {
                    ug0[] ug0VarArr = this.a;
                    if (i4 >= ug0VarArr.length) {
                        break;
                    }
                    ug0 ug0Var = ug0VarArr[i4];
                    boolean zQ = q(ug0Var);
                    zArr2[i4] = zQ;
                    x49 x49Var = me6Var4.c[i4];
                    if (zQ) {
                        if (x49Var != ug0Var.g) {
                            d(ug0Var);
                        } else if (zArr[i4]) {
                            long j = this.K;
                            ug0Var.k = false;
                            ug0Var.j = j;
                            ug0Var.k(j, false);
                        }
                    }
                    i4++;
                }
                f(zArr2);
            } else {
                i2 = 4;
                re6Var2.k(me6Var3);
                if (me6Var3.d) {
                    me6Var3.a(rhaVarG, Math.max(me6Var3.f.b, this.K - me6Var3.o), false, new boolean[me6Var3.f3634i.length]);
                }
            }
            k(true);
            if (this.w.e != i2) {
                s();
                d0();
                this.f968h.c(2);
                return;
            }
            return;
        }
    }
}
