package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.facebook.g0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sf3 implements tu7 {
    public final v20 A;
    public final hy9 B;
    public final k05 C;
    public final h36 D;
    public final long E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public boolean J;
    public int K;
    public final p99 L;
    public pk9 M;
    public final boolean N;
    public iu7 O;
    public be6 P;
    public AudioTrack Q;
    public Object R;
    public Surface S;
    public SurfaceHolder T;
    public SphericalGLSurfaceView U;
    public boolean V;
    public TextureView W;
    public final int X;
    public km9 Y;
    public final int Z;
    public final c20 a0;
    public final rha b;
    public float b0;
    public final iu7 c;
    public boolean c0;
    public cx1 d0;
    public final Context e;
    public final boolean e0;
    public final sf3 f;
    public boolean f0;
    public final ug0[] g;
    public final th2 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dc2 f4126h;
    public p5b h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n5a f4127i;
    public be6 i0;
    public final hf3 j;
    public yt7 j0;
    public final a k;
    public int k0;
    public final y52 l;
    public long l0;
    public final CopyOnWriteArraySet m;
    public final hda n;
    public final ArrayList o;
    public final boolean p;
    public final we6 q;
    public final r52 r;
    public final Looper s;
    public final n62 t;
    public final long u;
    public final long v;
    public final g5a w;
    public final mf3 x;
    public final of3 y;
    public final hm9 z;
    public final jda a = new jda();
    public final pm1 d = new pm1(1);

    static {
        cg3.a("goog.exo.exoplayer");
    }

    public sf3(bf3 bf3Var) {
        boolean zEquals;
        try {
            hw6.h0("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.2] [" + iya.e + "]");
            this.e = bf3Var.a.getApplicationContext();
            this.r = new r52(bf3Var.b);
            this.a0 = bf3Var.f337h;
            this.X = bf3Var.f338i;
            this.c0 = false;
            this.E = bf3Var.p;
            mf3 mf3Var = new mf3(this);
            this.x = mf3Var;
            this.y = new of3();
            Handler handler = new Handler(bf3Var.g);
            ug0[] ug0VarArrL = ((j72) bf3Var.c.get()).l(handler, mf3Var, mf3Var, mf3Var, mf3Var);
            this.g = ug0VarArrL;
            jna.h(ug0VarArrL.length > 0);
            this.f4126h = (dc2) bf3Var.e.get();
            this.q = (we6) bf3Var.d.get();
            this.t = (n62) bf3Var.f.get();
            this.p = bf3Var.j;
            this.L = bf3Var.k;
            this.u = bf3Var.l;
            this.v = bf3Var.m;
            this.N = bf3Var.q;
            Looper looper = bf3Var.g;
            this.s = looper;
            g5a g5aVar = bf3Var.b;
            this.w = g5aVar;
            this.f = this;
            this.l = new y52(looper, g5aVar, new m53(this, 12));
            this.m = new CopyOnWriteArraySet();
            this.o = new ArrayList();
            this.M = new pk9();
            this.b = new rha(new ns8[ug0VarArrL.length], new gg3[ug0VarArrL.length], yha.b, (h76) null);
            this.n = new hda();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            for (int i2 = 0; i2 < 21; i2++) {
                int i3 = iArr[i2];
                jna.h(!false);
                sparseBooleanArray.append(i3, true);
            }
            this.f4126h.getClass();
            jna.h(!false);
            sparseBooleanArray.append(29, true);
            jna.h(!false);
            zp3 zp3Var = new zp3(sparseBooleanArray);
            this.c = new iu7(zp3Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i4 = 0; i4 < zp3Var.a.size(); i4++) {
                int iA = zp3Var.a(i4);
                jna.h(!false);
                sparseBooleanArray2.append(iA, true);
            }
            jna.h(!false);
            sparseBooleanArray2.append(4, true);
            jna.h(!false);
            sparseBooleanArray2.append(10, true);
            jna.h(!false);
            this.O = new iu7(new zp3(sparseBooleanArray2));
            this.f4127i = this.w.a(this.s, null);
            hf3 hf3Var = new hf3(this);
            this.j = hf3Var;
            this.j0 = yt7.h(this.b);
            this.r.J(this.f, this.s);
            int i5 = iya.a;
            this.k = new a(this.g, this.f4126h, this.b, new k92(), this.t, this.F, this.G, this.r, this.L, bf3Var.n, bf3Var.o, this.N, this.s, this.w, hf3Var, i5 < 31 ? new ay7() : jf3.a(this.e, this, bf3Var.r));
            this.b0 = 1.0f;
            this.F = 0;
            be6 be6Var = be6.G;
            this.P = be6Var;
            this.i0 = be6Var;
            int iGenerateAudioSessionId = -1;
            this.k0 = -1;
            if (i5 < 21) {
                AudioTrack audioTrack = this.Q;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.Q.release();
                    this.Q = null;
                }
                if (this.Q == null) {
                    this.Q = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.Z = this.Q.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) this.e.getSystemService("audio");
                if (audioManager != null) {
                    iGenerateAudioSessionId = audioManager.generateAudioSessionId();
                }
                this.Z = iGenerateAudioSessionId;
            }
            this.d0 = cx1.b;
            this.e0 = true;
            a(this.r);
            n62 n62Var = this.t;
            Handler handler2 = new Handler(this.s);
            r52 r52Var = this.r;
            n62Var.getClass();
            r52Var.getClass();
            ec0 ec0Var = n62Var.b;
            ec0Var.getClass();
            CopyOnWriteArrayList<dc0> copyOnWriteArrayList = ec0Var.a;
            for (dc0 dc0Var : copyOnWriteArrayList) {
                if (dc0Var.b == r52Var) {
                    dc0Var.c = true;
                    copyOnWriteArrayList.remove(dc0Var);
                }
            }
            ec0Var.a.add(new dc0(r52Var, handler2));
            this.m.add(this.x);
            hm9 hm9Var = new hm9(bf3Var.a, handler, this.x);
            this.z = hm9Var;
            hm9Var.e();
            this.A = new v20(bf3Var.a, handler, this.x);
            int i6 = iya.a;
            hy9 hy9Var = new hy9(bf3Var.a, handler, this.x);
            this.B = hy9Var;
            int iQ = iya.q(this.a0.c);
            if (hy9Var.f != iQ) {
                hy9Var.f = iQ;
                hy9Var.c();
                sf3 sf3Var = hy9Var.c.a;
                hy9 hy9Var2 = sf3Var.B;
                th2 th2Var = new th2(0, hy9Var2.a(), hy9Var2.d.getStreamMaxVolume(hy9Var2.f));
                if (!th2Var.equals(sf3Var.g0)) {
                    sf3Var.g0 = th2Var;
                    sf3Var.l.d(29, new l52(th2Var, 23));
                }
            }
            Context context = bf3Var.a;
            int i7 = 18;
            k05 k05Var = new k05(i7);
            this.C = k05Var;
            Context context2 = bf3Var.a;
            h36 h36Var = new h36(i7);
            this.D = h36Var;
            this.g0 = new th2(0, hy9Var.a(), hy9Var.d.getStreamMaxVolume(hy9Var.f));
            this.h0 = p5b.e;
            this.Y = km9.c;
            dc2 dc2Var = this.f4126h;
            c20 c20Var = this.a0;
            synchronized (dc2Var.c) {
                zEquals = dc2Var.f2609i.equals(c20Var);
                dc2Var.f2609i = c20Var;
            }
            if (!zEquals) {
                dc2Var.e();
            }
            I(1, 10, Integer.valueOf(this.Z));
            I(2, 10, Integer.valueOf(this.Z));
            I(1, 3, this.a0);
            I(2, 4, Integer.valueOf(this.X));
            I(2, 5, 0);
            I(1, 9, Boolean.valueOf(this.c0));
            I(2, 7, this.y);
            I(6, 8, this.y);
            this.d.c();
        } catch (Throwable th) {
            this.d.c();
            throw th;
        }
    }

    public static long s(yt7 yt7Var) {
        jda jdaVar = new jda();
        hda hdaVar = new hda();
        yt7Var.a.g(yt7Var.b.a, hdaVar);
        long j = yt7Var.c;
        return j == C.TIME_UNSET ? yt7Var.a.m(hdaVar.c, jdaVar, 0L).l : hdaVar.e + j;
    }

    public static boolean w(yt7 yt7Var) {
        return yt7Var.e == 3 && yt7Var.l && yt7Var.m == 0;
    }

    public final void A(int i2, int i3) {
        km9 km9Var = this.Y;
        if (i2 == km9Var.a && i3 == km9Var.b) {
            return;
        }
        this.Y = new km9(i2, i3);
        this.l.d(24, new y7(i2, i3, 2));
    }

    public final void B() {
        Y();
        boolean zQ = q();
        int iC = this.A.c(2, zQ);
        V(iC, (!zQ || iC == 1) ? 1 : 2, zQ);
        yt7 yt7Var = this.j0;
        if (yt7Var.e != 1) {
            return;
        }
        yt7 yt7VarD = yt7Var.d(null);
        yt7 yt7VarF = yt7VarD.f(yt7VarD.a.p() ? 4 : 2);
        this.H++;
        n5a n5aVar = this.k.f968h;
        n5aVar.getClass();
        l5a l5aVarB = n5a.b();
        l5aVarB.a = n5aVar.a.obtainMessage(0);
        l5aVarB.b();
        W(yt7VarF, 1, 1, false, false, 5, C.TIME_UNSET, -1, false);
    }

    public final void C() {
        String str;
        boolean z;
        tb2 tb2Var;
        AudioTrack audioTrack;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [ExoPlayerLib/2.18.2] [");
        sb.append(iya.e);
        sb.append("] [");
        HashSet hashSet = cg3.a;
        synchronized (cg3.class) {
            str = cg3.b;
        }
        sb.append(str);
        sb.append("]");
        hw6.h0("ExoPlayerImpl", sb.toString());
        Y();
        if (iya.a < 21 && (audioTrack = this.Q) != null) {
            audioTrack.release();
            this.Q = null;
        }
        this.z.e();
        hy9 hy9Var = this.B;
        au auVar = hy9Var.e;
        if (auVar != null) {
            try {
                hy9Var.a.unregisterReceiver(auVar);
            } catch (RuntimeException e) {
                hw6.v0("Error unregistering stream volume receiver", e);
            }
            hy9Var.e = null;
        }
        this.C.getClass();
        this.D.getClass();
        v20 v20Var = this.A;
        v20Var.c = null;
        v20Var.a();
        a aVar = this.k;
        synchronized (aVar) {
            int i2 = 1;
            if (aVar.y || !aVar.f969i.isAlive()) {
                z = true;
            } else {
                aVar.f968h.c(7);
                aVar.f0(new tf3(aVar, i2), aVar.u);
                z = aVar.y;
            }
        }
        if (!z) {
            this.l.d(10, new m53(14));
        }
        y52 y52Var = this.l;
        CopyOnWriteArraySet<ov5> copyOnWriteArraySet = (CopyOnWriteArraySet) y52Var.e;
        for (ov5 ov5Var : copyOnWriteArraySet) {
            mv5 mv5Var = (mv5) y52Var.d;
            ov5Var.d = true;
            if (ov5Var.c) {
                ov5Var.c = false;
                mv5Var.g(ov5Var.a, ov5Var.b.c());
            }
        }
        copyOnWriteArraySet.clear();
        y52Var.a = true;
        this.f4127i.a.removeCallbacksAndMessages(null);
        n62 n62Var = this.t;
        r52 r52Var = this.r;
        CopyOnWriteArrayList<dc0> copyOnWriteArrayList = n62Var.b.a;
        for (dc0 dc0Var : copyOnWriteArrayList) {
            if (dc0Var.b == r52Var) {
                dc0Var.c = true;
                copyOnWriteArrayList.remove(dc0Var);
            }
        }
        yt7 yt7VarF = this.j0.f(1);
        this.j0 = yt7VarF;
        yt7 yt7VarA = yt7VarF.a(yt7VarF.b);
        this.j0 = yt7VarA;
        yt7VarA.p = yt7VarA.r;
        this.j0.q = 0L;
        r52 r52Var2 = this.r;
        n5a n5aVar = r52Var2.f4014h;
        jna.i(n5aVar);
        n5aVar.a.post(new u81(r52Var2, 16));
        dc2 dc2Var = this.f4126h;
        synchronized (dc2Var.c) {
            try {
                if (iya.a >= 32 && (tb2Var = dc2Var.f2608h) != null) {
                    tb2Var.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dc2Var.a = null;
        dc2Var.b = null;
        E();
        Surface surface = this.S;
        if (surface != null) {
            surface.release();
            this.S = null;
        }
        this.d0 = cx1.b;
    }

    public final void D(pu7 pu7Var) {
        pu7Var.getClass();
        y52 y52Var = this.l;
        CopyOnWriteArraySet<ov5> copyOnWriteArraySet = (CopyOnWriteArraySet) y52Var.e;
        for (ov5 ov5Var : copyOnWriteArraySet) {
            if (ov5Var.a.equals(pu7Var)) {
                mv5 mv5Var = (mv5) y52Var.d;
                ov5Var.d = true;
                if (ov5Var.c) {
                    ov5Var.c = false;
                    mv5Var.g(ov5Var.a, ov5Var.b.c());
                }
                copyOnWriteArraySet.remove(ov5Var);
            }
        }
    }

    public final void E() {
        SphericalGLSurfaceView sphericalGLSurfaceView = this.U;
        mf3 mf3Var = this.x;
        if (sphericalGLSurfaceView != null) {
            ky7 ky7VarD = d(this.y);
            jna.h(!ky7VarD.g);
            ky7VarD.d = 10000;
            jna.h(!ky7VarD.g);
            ky7VarD.e = null;
            ky7VarD.c();
            this.U.a.remove(mf3Var);
            this.U = null;
        }
        TextureView textureView = this.W;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != mf3Var) {
                hw6.u0();
            } else {
                this.W.setSurfaceTextureListener(null);
            }
            this.W = null;
        }
        SurfaceHolder surfaceHolder = this.T;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(mf3Var);
            this.T = null;
        }
    }

    public final void F(int i2, long j, boolean z) {
        r52 r52Var = this.r;
        if (!r52Var.f4015i) {
            bk bkVarE = r52Var.e();
            r52Var.f4015i = true;
            r52Var.I(bkVarE, -1, new f52(9));
        }
        kda kdaVar = this.j0.a;
        if (i2 < 0 || (!kdaVar.p() && i2 >= kdaVar.o())) {
            throw new IllegalSeekPositionException(kdaVar, i2, j);
        }
        this.H++;
        if (!x()) {
            int i3 = r() != 1 ? 2 : 1;
            int i4 = i();
            yt7 yt7VarY = y(this.j0.f(i3), kdaVar, z(kdaVar, i2, j));
            this.k.f968h.a(3, new bg3(kdaVar, i2, iya.y(j))).b();
            W(yt7VarY, 0, 1, true, true, 1, l(yt7VarY), i4, z);
            return;
        }
        hw6.u0();
        yf3 yf3Var = new yf3(this.j0);
        yf3Var.a(1);
        sf3 sf3Var = this.j.a;
        sf3Var.f4127i.a.post(new ld2(14, sf3Var, yf3Var));
    }

    public final void G() {
        int iE;
        int iE2;
        if (m().p() || x()) {
            return;
        }
        kda kdaVarM = m();
        if (kdaVarM.p()) {
            iE = -1;
        } else {
            int i2 = i();
            Y();
            int i3 = this.F;
            if (i3 == 1) {
                i3 = 0;
            }
            Y();
            iE = kdaVarM.e(i2, i3, this.G);
        }
        if (iE == -1) {
            if (v()) {
                kda kdaVarM2 = m();
                if (kdaVarM2.p() || !kdaVarM2.m(i(), this.a, 0L).f3400h) {
                    return;
                }
                y02.q(this, C.TIME_UNSET, false);
                return;
            }
            return;
        }
        kda kdaVarM3 = m();
        if (kdaVarM3.p()) {
            iE2 = -1;
        } else {
            int i4 = i();
            Y();
            int i5 = this.F;
            if (i5 == 1) {
                i5 = 0;
            }
            Y();
            iE2 = kdaVarM3.e(i4, i5, this.G);
        }
        if (iE2 == -1) {
            return;
        }
        if (iE2 == i()) {
            Y();
            F(i(), C.TIME_UNSET, true);
        } else {
            Y();
            F(iE2, C.TIME_UNSET, false);
        }
    }

    public final void H() {
        int iK;
        int iK2;
        int iK3;
        if (m().p() || x()) {
            return;
        }
        kda kdaVarM = m();
        if (kdaVarM.p()) {
            iK = -1;
        } else {
            int i2 = i();
            Y();
            int i3 = this.F;
            if (i3 == 1) {
                i3 = 0;
            }
            Y();
            iK = kdaVarM.k(i2, i3, this.G);
        }
        boolean z = iK != -1;
        if (v()) {
            kda kdaVarM2 = m();
            if (kdaVarM2.p() || !kdaVarM2.m(i(), this.a, 0L).g) {
                if (z) {
                    kda kdaVarM3 = m();
                    if (kdaVarM3.p()) {
                        iK3 = -1;
                    } else {
                        int i4 = i();
                        Y();
                        int i5 = this.F;
                        if (i5 == 1) {
                            i5 = 0;
                        }
                        Y();
                        iK3 = kdaVarM3.k(i4, i5, this.G);
                    }
                    if (iK3 == -1) {
                        return;
                    }
                    if (iK3 == i()) {
                        Y();
                        F(i(), C.TIME_UNSET, true);
                        return;
                    } else {
                        Y();
                        F(iK3, C.TIME_UNSET, false);
                        return;
                    }
                }
                return;
            }
        }
        if (z) {
            long jK = k();
            Y();
            if (jK <= 3000) {
                kda kdaVarM4 = m();
                if (kdaVarM4.p()) {
                    iK2 = -1;
                } else {
                    int i6 = i();
                    Y();
                    int i7 = this.F;
                    if (i7 == 1) {
                        i7 = 0;
                    }
                    Y();
                    iK2 = kdaVarM4.k(i6, i7, this.G);
                }
                if (iK2 == -1) {
                    return;
                }
                if (iK2 == i()) {
                    Y();
                    F(i(), C.TIME_UNSET, true);
                    return;
                } else {
                    Y();
                    F(iK2, C.TIME_UNSET, false);
                    return;
                }
            }
        }
        y02.q(this, 0L, false);
    }

    public final void I(int i2, int i3, Object obj) {
        for (ug0 ug0Var : this.g) {
            if (ug0Var.a == i2) {
                ky7 ky7VarD = d(ug0Var);
                jna.h(!ky7VarD.g);
                ky7VarD.d = i3;
                jna.h(!ky7VarD.g);
                ky7VarD.e = obj;
                ky7VarD.c();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(td6 td6Var) {
        ImmutableList immutableListOf = ImmutableList.of(td6Var);
        Y();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < immutableListOf.size(); i2++) {
            arrayList.add(this.q.a((td6) immutableListOf.get(i2)));
        }
        K(arrayList);
    }

    public final void K(List list) {
        Y();
        o();
        k();
        this.H++;
        ArrayList arrayList = this.o;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = size - 1; i2 >= 0; i2--) {
                arrayList.remove(i2);
            }
            pk9 pk9Var = this.M;
            int[] iArr = pk9Var.b;
            int[] iArr2 = new int[iArr.length - size];
            int i3 = 0;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 < 0 || i5 >= size) {
                    int i6 = i4 - i3;
                    if (i5 >= 0) {
                        i5 -= size;
                    }
                    iArr2[i6] = i5;
                } else {
                    i3++;
                }
            }
            this.M = new pk9(iArr2, new Random(pk9Var.a.nextLong()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            xf6 xf6Var = new xf6((bf0) list.get(i7), this.p);
            arrayList2.add(xf6Var);
            arrayList.add(i7, new qf3(xf6Var.b, xf6Var.a.o));
        }
        pk9 pk9VarA = this.M.a(arrayList2.size());
        this.M = pk9VarA;
        h18 h18Var = new h18(arrayList, pk9VarA);
        boolean zP = h18Var.p();
        int i8 = h18Var.d;
        if (!zP && -1 >= i8) {
            throw new IllegalSeekPositionException(h18Var, -1, C.TIME_UNSET);
        }
        int iA = h18Var.a(this.G);
        yt7 yt7VarY = y(this.j0, h18Var, z(h18Var, iA, C.TIME_UNSET));
        int i9 = yt7VarY.e;
        if (iA != -1 && i9 != 1) {
            i9 = (h18Var.p() || iA >= i8) ? 4 : 2;
        }
        yt7 yt7VarF = yt7VarY.f(i9);
        this.k.f968h.a(17, new xf3(arrayList2, this.M, iA, iya.y(C.TIME_UNSET))).b();
        W(yt7VarF, 0, 1, false, (this.j0.b.a.equals(yt7VarF.b.a) || this.j0.a.p()) ? false : true, 4, l(yt7VarF), -1, false);
    }

    public final void L(SurfaceHolder surfaceHolder) {
        this.V = false;
        this.T = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.T.getSurface();
        if (surface == null || !surface.isValid()) {
            A(0, 0);
        } else {
            Rect surfaceFrame = this.T.getSurfaceFrame();
            A(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void M(boolean z) {
        Y();
        int iC = this.A.c(r(), z);
        int i2 = 1;
        if (z && iC != 1) {
            i2 = 2;
        }
        V(iC, i2, z);
    }

    public final void N(int i2) {
        Y();
        if (this.F != i2) {
            this.F = i2;
            n5a n5aVar = this.k.f968h;
            n5aVar.getClass();
            l5a l5aVarB = n5a.b();
            l5aVarB.a = n5aVar.a.obtainMessage(11, i2, 0);
            l5aVarB.b();
            g52 g52Var = new g52(i2, 4);
            y52 y52Var = this.l;
            y52Var.c(8, g52Var);
            U();
            y52Var.b();
        }
    }

    public final void O(boolean z) {
        Y();
        if (this.G != z) {
            this.G = z;
            n5a n5aVar = this.k.f968h;
            n5aVar.getClass();
            l5a l5aVarB = n5a.b();
            l5aVarB.a = n5aVar.a.obtainMessage(12, z ? 1 : 0, 0);
            l5aVarB.b();
            wj0 wj0Var = new wj0(z, 3);
            y52 y52Var = this.l;
            y52Var.c(9, wj0Var);
            U();
            y52Var.b();
        }
    }

    public final void P(mha mhaVar) {
        Y();
        dc2 dc2Var = this.f4126h;
        dc2Var.getClass();
        if (mhaVar.equals(dc2Var.c())) {
            return;
        }
        if (mhaVar instanceof qb2) {
            dc2Var.h((qb2) mhaVar);
        }
        ob2 ob2Var = new ob2(dc2Var.c());
        ob2Var.b(mhaVar);
        dc2Var.h(new qb2(ob2Var));
        this.l.d(19, new l52(mhaVar, 16));
    }

    public final void Q(Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (ug0 ug0Var : this.g) {
            if (ug0Var.a == 2) {
                ky7 ky7VarD = d(ug0Var);
                jna.h(!ky7VarD.g);
                ky7VarD.d = 1;
                jna.h(true ^ ky7VarD.g);
                ky7VarD.e = obj;
                ky7VarD.c();
                arrayList.add(ky7VarD);
            }
        }
        Object obj2 = this.R;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ((ky7) obj3).a(this.E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            z = false;
            Object obj4 = this.R;
            Surface surface = this.S;
            if (obj4 == surface) {
                surface.release();
                this.S = null;
            }
        }
        this.R = obj;
        if (z) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003);
            yt7 yt7Var = this.j0;
            yt7 yt7VarA = yt7Var.a(yt7Var.b);
            yt7VarA.p = yt7VarA.r;
            yt7VarA.q = 0L;
            yt7 yt7VarF = yt7VarA.f(1);
            if (exoPlaybackExceptionCreateForUnexpected != null) {
                yt7VarF = yt7VarF.d(exoPlaybackExceptionCreateForUnexpected);
            }
            yt7 yt7Var2 = yt7VarF;
            this.H++;
            n5a n5aVar = this.k.f968h;
            n5aVar.getClass();
            l5a l5aVarB = n5a.b();
            l5aVarB.a = n5aVar.a.obtainMessage(6);
            l5aVarB.b();
            if (yt7Var2.a.p() && !this.j0.a.p()) {
                z2 = true;
            }
            W(yt7Var2, 0, 1, false, z2, 4, l(yt7Var2), -1, false);
        }
    }

    public final void R(SurfaceView surfaceView) {
        Y();
        if (surfaceView instanceof f4b) {
            E();
            Q(surfaceView);
            L(surfaceView.getHolder());
            return;
        }
        boolean z = surfaceView instanceof SphericalGLSurfaceView;
        mf3 mf3Var = this.x;
        if (z) {
            E();
            this.U = (SphericalGLSurfaceView) surfaceView;
            ky7 ky7VarD = d(this.y);
            jna.h(!ky7VarD.g);
            ky7VarD.d = 10000;
            SphericalGLSurfaceView sphericalGLSurfaceView = this.U;
            jna.h(true ^ ky7VarD.g);
            ky7VarD.e = sphericalGLSurfaceView;
            ky7VarD.c();
            this.U.a.add(mf3Var);
            Q(this.U.getVideoSurface());
            L(surfaceView.getHolder());
            return;
        }
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        Y();
        if (holder == null) {
            c();
            return;
        }
        E();
        this.V = true;
        this.T = holder;
        holder.addCallback(mf3Var);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            Q(null);
            A(0, 0);
        } else {
            Q(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            A(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void S(TextureView textureView) {
        Y();
        if (textureView == null) {
            c();
            return;
        }
        E();
        this.W = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            hw6.u0();
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            Q(null);
            A(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            Q(surface);
            this.S = surface;
            A(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void T(float f) {
        Y();
        float fG = iya.g(f, 0.0f, 1.0f);
        if (this.b0 == fG) {
            return;
        }
        this.b0 = fG;
        I(1, 2, Float.valueOf(this.A.e * fG));
        this.l.d(22, new ff3(fG, 0));
    }

    public final void U() {
        int iK;
        int iE;
        iu7 iu7Var = this.O;
        int i2 = iya.a;
        sf3 sf3Var = this.f;
        boolean zX = sf3Var.x();
        jda jdaVar = sf3Var.a;
        kda kdaVarM = sf3Var.m();
        boolean z = !kdaVarM.p() && kdaVarM.m(sf3Var.i(), jdaVar, 0L).g;
        kda kdaVarM2 = sf3Var.m();
        if (kdaVarM2.p()) {
            iK = -1;
        } else {
            int i3 = sf3Var.i();
            sf3Var.Y();
            int i4 = sf3Var.F;
            if (i4 == 1) {
                i4 = 0;
            }
            sf3Var.Y();
            iK = kdaVarM2.k(i3, i4, sf3Var.G);
        }
        boolean z2 = iK != -1;
        kda kdaVarM3 = sf3Var.m();
        if (kdaVarM3.p()) {
            iE = -1;
        } else {
            int i5 = sf3Var.i();
            sf3Var.Y();
            int i6 = sf3Var.F;
            if (i6 == 1) {
                i6 = 0;
            }
            sf3Var.Y();
            iE = kdaVarM3.e(i5, i6, sf3Var.G);
        }
        boolean z3 = iE != -1;
        boolean zV = sf3Var.v();
        kda kdaVarM4 = sf3Var.m();
        boolean z4 = !kdaVarM4.p() && kdaVarM4.m(sf3Var.i(), jdaVar, 0L).f3400h;
        boolean zP = sf3Var.m().p();
        si5 si5Var = new si5(12);
        xp3 xp3Var = (xp3) si5Var.b;
        zp3 zp3Var = this.c.a;
        xp3Var.getClass();
        for (int i7 = 0; i7 < zp3Var.a.size(); i7++) {
            xp3Var.a(zp3Var.a(i7));
        }
        boolean z5 = !zX;
        si5Var.s(4, z5);
        si5Var.s(5, z && !zX);
        si5Var.s(6, z2 && !zX);
        si5Var.s(7, !zP && (z2 || !zV || z) && !zX);
        si5Var.s(8, z3 && !zX);
        si5Var.s(9, !zP && (z3 || (zV && z4)) && !zX);
        si5Var.s(10, z5);
        si5Var.s(11, z && !zX);
        si5Var.s(12, z && !zX);
        iu7 iu7Var2 = new iu7(xp3Var.c());
        this.O = iu7Var2;
        if (iu7Var2.equals(iu7Var)) {
            return;
        }
        this.l.c(13, new hf3(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void V(int i2, int i3, boolean z) {
        int i4 = 0;
        ?? r4 = (!z || i2 == -1) ? 0 : 1;
        if (r4 != 0 && i2 != 1) {
            i4 = 1;
        }
        yt7 yt7Var = this.j0;
        if (yt7Var.l == r4 && yt7Var.m == i4) {
            return;
        }
        this.H++;
        yt7 yt7VarC = yt7Var.c(i4, r4);
        n5a n5aVar = this.k.f968h;
        n5aVar.getClass();
        l5a l5aVarB = n5a.b();
        l5aVarB.a = n5aVar.a.obtainMessage(1, r4, i4);
        l5aVarB.b();
        W(yt7VarC, 0, i3, false, false, 5, C.TIME_UNSET, -1, false);
    }

    public final void W(final yt7 yt7Var, final int i2, final int i3, boolean z, boolean z2, int i4, long j, int i5, boolean z3) {
        Pair pair;
        int i6;
        td6 td6Var;
        int i7;
        Object obj;
        td6 td6Var2;
        Object obj2;
        int i8;
        long j2;
        long j3;
        long jS;
        long jS2;
        Object obj3;
        td6 td6Var3;
        Object obj4;
        int i9;
        yt7 yt7Var2 = this.j0;
        this.j0 = yt7Var;
        boolean zEquals = yt7Var2.a.equals(yt7Var.a);
        jda jdaVar = this.a;
        hda hdaVar = this.n;
        kda kdaVar = yt7Var2.a;
        ye6 ye6Var = yt7Var2.b;
        kda kdaVar2 = yt7Var.a;
        ye6 ye6Var2 = yt7Var.b;
        final int i10 = 0;
        int i11 = 2;
        int i12 = 3;
        if (kdaVar2.p() && kdaVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (kdaVar2.p() != kdaVar.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!kdaVar.m(kdaVar.g(ye6Var.a, hdaVar).c, jdaVar, 0L).a.equals(kdaVar2.m(kdaVar2.g(ye6Var2.a, hdaVar).c, jdaVar, 0L).a)) {
            if (z2 && i4 == 0) {
                i6 = 1;
            } else if (z2 && i4 == 1) {
                i6 = 2;
            } else {
                if (zEquals) {
                    g0.e();
                    return;
                }
                i6 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i6));
        } else if (z2 && i4 == 0 && ye6Var.d < ye6Var2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z2 && i4 == 1 && z3) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        be6 be6VarB = this.P;
        if (zBooleanValue) {
            td6Var = yt7Var.a.p() ? null : yt7Var.a.m(yt7Var.a.g(yt7Var.b.a, this.n).c, this.a, 0L).c;
            this.i0 = be6.G;
        } else {
            td6Var = null;
        }
        if (zBooleanValue || !yt7Var2.j.equals(yt7Var.j)) {
            ae6 ae6VarA = this.i0.a();
            List list = yt7Var.j;
            for (int i13 = 0; i13 < list.size(); i13++) {
                Metadata metadata = (Metadata) list.get(i13);
                for (int i14 = 0; i14 < metadata.length(); i14++) {
                    metadata.get(i14).populateMediaMetadata(ae6VarA);
                }
            }
            this.i0 = new be6(ae6VarA);
            be6VarB = b();
        }
        boolean zEquals2 = be6VarB.equals(this.P);
        this.P = be6VarB;
        boolean z4 = yt7Var2.l != yt7Var.l;
        boolean z5 = yt7Var2.e != yt7Var.e;
        if (z5 || z4) {
            X();
        }
        boolean z6 = yt7Var2.g != yt7Var.g;
        if (!zEquals) {
            this.l.c(0, new kv5() { // from class: if3
                @Override // defpackage.kv5
                public final void invoke(Object obj5) {
                    pu7 pu7Var = (pu7) obj5;
                    switch (i10) {
                        case 0:
                            kda kdaVar3 = yt7Var.a;
                            pu7Var.b(i2);
                            break;
                        default:
                            pu7Var.f(yt7Var.l, i2);
                            break;
                    }
                }
            });
        }
        if (z2) {
            hda hdaVar2 = new hda();
            if (yt7Var2.a.p()) {
                i7 = i5;
                obj = null;
                td6Var2 = null;
                obj2 = null;
                i8 = -1;
            } else {
                Object obj5 = yt7Var2.b.a;
                yt7Var2.a.g(obj5, hdaVar2);
                int i15 = hdaVar2.c;
                int iB = yt7Var2.a.b(obj5);
                obj = yt7Var2.a.m(i15, this.a, 0L).a;
                td6Var2 = this.a.c;
                obj2 = obj5;
                i7 = i15;
                i8 = iB;
            }
            ye6 ye6Var3 = yt7Var2.b;
            if (i4 == 0) {
                boolean zA = ye6Var3.a();
                ye6 ye6Var4 = yt7Var2.b;
                if (zA) {
                    jS = hdaVar2.a(ye6Var4.b, ye6Var4.c);
                    jS2 = s(yt7Var2);
                } else {
                    if (ye6Var4.e != -1) {
                        jS = s(this.j0);
                    } else {
                        j2 = hdaVar2.e;
                        j3 = hdaVar2.d;
                        jS = j2 + j3;
                    }
                    jS2 = jS;
                }
            } else if (ye6Var3.a()) {
                jS = yt7Var2.r;
                jS2 = s(yt7Var2);
            } else {
                j2 = hdaVar2.e;
                j3 = yt7Var2.r;
                jS = j2 + j3;
                jS2 = jS;
            }
            long jG = iya.G(jS);
            long jG2 = iya.G(jS2);
            ye6 ye6Var5 = yt7Var2.b;
            qu7 qu7Var = new qu7(obj, i7, td6Var2, obj2, i8, jG, jG2, ye6Var5.b, ye6Var5.c);
            jda jdaVar2 = this.a;
            int i16 = i();
            if (this.j0.a.p()) {
                obj3 = null;
                td6Var3 = null;
                obj4 = null;
                i9 = -1;
            } else {
                yt7 yt7Var3 = this.j0;
                Object obj6 = yt7Var3.b.a;
                yt7Var3.a.g(obj6, this.n);
                int iB2 = this.j0.a.b(obj6);
                Object obj7 = this.j0.a.m(i16, jdaVar2, 0L).a;
                td6Var3 = jdaVar2.c;
                i9 = iB2;
                obj4 = obj6;
                obj3 = obj7;
            }
            long jG3 = iya.G(j);
            long jG4 = this.j0.b.a() ? iya.G(s(this.j0)) : jG3;
            ye6 ye6Var6 = this.j0.b;
            this.l.c(11, new z32(i4, qu7Var, new qu7(obj3, i16, td6Var3, obj4, i9, jG3, jG4, ye6Var6.b, ye6Var6.c), i12));
        } else {
            zBooleanValue = zBooleanValue;
            z4 = z4;
            zEquals2 = zEquals2;
        }
        if (zBooleanValue) {
            this.l.c(1, new ie(td6Var, iIntValue, i11));
        }
        if (yt7Var2.f != yt7Var.f) {
            final int i17 = 0;
            this.l.c(10, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj8) {
                    int i18 = i17;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj8;
                    switch (i18) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
            if (yt7Var.f != null) {
                final int i18 = 1;
                this.l.c(10, new kv5() { // from class: ef3
                    @Override // defpackage.kv5
                    public final void invoke(Object obj8) {
                        int i19 = i18;
                        yt7 yt7Var4 = yt7Var;
                        pu7 pu7Var = (pu7) obj8;
                        switch (i19) {
                            case 0:
                                pu7Var.o(yt7Var4.f);
                                break;
                            case 1:
                                pu7Var.t(yt7Var4.f);
                                break;
                            case 2:
                                pu7Var.q((yha) yt7Var4.f4658i.f);
                                break;
                            case 3:
                                boolean z7 = yt7Var4.g;
                                pu7Var.getClass();
                                pu7Var.k(yt7Var4.g);
                                break;
                            case 4:
                                pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                                break;
                            case 5:
                                pu7Var.i(yt7Var4.e);
                                break;
                            case 6:
                                pu7Var.h(yt7Var4.m);
                                break;
                            case 7:
                                pu7Var.g(sf3.w(yt7Var4));
                                break;
                            default:
                                pu7Var.w(yt7Var4.n);
                                break;
                        }
                    }
                });
            }
        }
        rha rhaVar = yt7Var2.f4658i;
        rha rhaVar2 = yt7Var.f4658i;
        if (rhaVar != rhaVar2) {
            dc2 dc2Var = this.f4126h;
            Object obj8 = rhaVar2.c;
            dc2Var.getClass();
            final int i19 = 2;
            this.l.c(2, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i19;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.l.c(14, new l52(this.P, 14));
        }
        if (z6) {
            final int i20 = 3;
            this.l.c(3, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i20;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        final int i21 = 4;
        if (z5 || z4) {
            this.l.c(-1, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i21;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        final int i22 = 5;
        if (z5) {
            this.l.c(4, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i22;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        if (z4) {
            final int i23 = 1;
            this.l.c(5, new kv5() { // from class: if3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    pu7 pu7Var = (pu7) obj9;
                    switch (i23) {
                        case 0:
                            kda kdaVar3 = yt7Var.a;
                            pu7Var.b(i3);
                            break;
                        default:
                            pu7Var.f(yt7Var.l, i3);
                            break;
                    }
                }
            });
        }
        if (yt7Var2.m != yt7Var.m) {
            final int i24 = 6;
            this.l.c(6, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i24;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        if (w(yt7Var2) != w(yt7Var)) {
            final int i25 = 7;
            this.l.c(7, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i25;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        if (!yt7Var2.n.equals(yt7Var.n)) {
            final int i26 = 8;
            this.l.c(12, new kv5() { // from class: ef3
                @Override // defpackage.kv5
                public final void invoke(Object obj9) {
                    int i110 = i26;
                    yt7 yt7Var4 = yt7Var;
                    pu7 pu7Var = (pu7) obj9;
                    switch (i110) {
                        case 0:
                            pu7Var.o(yt7Var4.f);
                            break;
                        case 1:
                            pu7Var.t(yt7Var4.f);
                            break;
                        case 2:
                            pu7Var.q((yha) yt7Var4.f4658i.f);
                            break;
                        case 3:
                            boolean z7 = yt7Var4.g;
                            pu7Var.getClass();
                            pu7Var.k(yt7Var4.g);
                            break;
                        case 4:
                            pu7Var.onPlayerStateChanged(yt7Var4.l, yt7Var4.e);
                            break;
                        case 5:
                            pu7Var.i(yt7Var4.e);
                            break;
                        case 6:
                            pu7Var.h(yt7Var4.m);
                            break;
                        case 7:
                            pu7Var.g(sf3.w(yt7Var4));
                            break;
                        default:
                            pu7Var.w(yt7Var4.n);
                            break;
                    }
                }
            });
        }
        if (z) {
            this.l.c(-1, new m53(15));
        }
        U();
        this.l.b();
        if (yt7Var2.o != yt7Var.o) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ((mf3) it.next()).a.X();
            }
        }
    }

    public final void X() {
        int iR = r();
        h36 h36Var = this.D;
        k05 k05Var = this.C;
        if (iR != 1) {
            if (iR == 2 || iR == 3) {
                Y();
                boolean z = this.j0.o;
                q();
                k05Var.getClass();
                q();
                h36Var.getClass();
                return;
            }
            if (iR != 4) {
                g0.e();
                return;
            }
        }
        k05Var.getClass();
        h36Var.getClass();
    }

    public final void Y() {
        pm1 pm1Var = this.d;
        synchronized (pm1Var) {
            boolean z = false;
            while (!pm1Var.b) {
                try {
                    pm1Var.wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.s.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.s.getThread().getName();
            int i2 = iya.a;
            Locale locale = Locale.US;
            String strI = jl5.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            if (this.e0) {
                j2b.h(strI);
            } else {
                hw6.v0(strI, this.f0 ? null : new IllegalStateException());
                this.f0 = true;
            }
        }
    }

    public final void a(pu7 pu7Var) {
        pu7Var.getClass();
        this.l.a(pu7Var);
    }

    public final be6 b() {
        kda kdaVarM = m();
        if (kdaVarM.p()) {
            return this.i0;
        }
        td6 td6Var = kdaVarM.m(i(), this.a, 0L).c;
        ae6 ae6VarA = this.i0.a();
        be6 be6Var = td6Var.d;
        if (be6Var != null) {
            CharSequence charSequence = be6Var.a;
            if (charSequence != null) {
                ae6VarA.a = charSequence;
            }
            CharSequence charSequence2 = be6Var.b;
            if (charSequence2 != null) {
                ae6VarA.b = charSequence2;
            }
            CharSequence charSequence3 = be6Var.c;
            if (charSequence3 != null) {
                ae6VarA.c = charSequence3;
            }
            CharSequence charSequence4 = be6Var.d;
            if (charSequence4 != null) {
                ae6VarA.d = charSequence4;
            }
            CharSequence charSequence5 = be6Var.e;
            if (charSequence5 != null) {
                ae6VarA.e = charSequence5;
            }
            CharSequence charSequence6 = be6Var.f;
            if (charSequence6 != null) {
                ae6VarA.f = charSequence6;
            }
            CharSequence charSequence7 = be6Var.g;
            if (charSequence7 != null) {
                ae6VarA.g = charSequence7;
            }
            ju1 ju1Var = be6Var.f335h;
            if (ju1Var != null) {
                ae6VarA.f56h = ju1Var;
            }
            ju1 ju1Var2 = be6Var.f336i;
            if (ju1Var2 != null) {
                ae6VarA.f57i = ju1Var2;
            }
            byte[] bArr = be6Var.j;
            if (bArr != null) {
                Integer num = be6Var.k;
                ae6VarA.j = (byte[]) bArr.clone();
                ae6VarA.k = num;
            }
            Uri uri = be6Var.l;
            if (uri != null) {
                ae6VarA.l = uri;
            }
            Integer num2 = be6Var.m;
            if (num2 != null) {
                ae6VarA.m = num2;
            }
            Integer num3 = be6Var.n;
            if (num3 != null) {
                ae6VarA.n = num3;
            }
            Integer num4 = be6Var.o;
            if (num4 != null) {
                ae6VarA.o = num4;
            }
            Boolean bool = be6Var.p;
            if (bool != null) {
                ae6VarA.p = bool;
            }
            Integer num5 = be6Var.q;
            if (num5 != null) {
                ae6VarA.q = num5;
            }
            Integer num6 = be6Var.r;
            if (num6 != null) {
                ae6VarA.q = num6;
            }
            Integer num7 = be6Var.s;
            if (num7 != null) {
                ae6VarA.r = num7;
            }
            Integer num8 = be6Var.t;
            if (num8 != null) {
                ae6VarA.s = num8;
            }
            Integer num9 = be6Var.u;
            if (num9 != null) {
                ae6VarA.t = num9;
            }
            Integer num10 = be6Var.v;
            if (num10 != null) {
                ae6VarA.u = num10;
            }
            Integer num11 = be6Var.w;
            if (num11 != null) {
                ae6VarA.v = num11;
            }
            CharSequence charSequence8 = be6Var.x;
            if (charSequence8 != null) {
                ae6VarA.w = charSequence8;
            }
            CharSequence charSequence9 = be6Var.y;
            if (charSequence9 != null) {
                ae6VarA.x = charSequence9;
            }
            CharSequence charSequence10 = be6Var.z;
            if (charSequence10 != null) {
                ae6VarA.y = charSequence10;
            }
            Integer num12 = be6Var.A;
            if (num12 != null) {
                ae6VarA.z = num12;
            }
            Integer num13 = be6Var.B;
            if (num13 != null) {
                ae6VarA.A = num13;
            }
            CharSequence charSequence11 = be6Var.C;
            if (charSequence11 != null) {
                ae6VarA.B = charSequence11;
            }
            CharSequence charSequence12 = be6Var.D;
            if (charSequence12 != null) {
                ae6VarA.C = charSequence12;
            }
            CharSequence charSequence13 = be6Var.E;
            if (charSequence13 != null) {
                ae6VarA.D = charSequence13;
            }
            Bundle bundle = be6Var.F;
            if (bundle != null) {
                ae6VarA.E = bundle;
            }
        }
        return new be6(ae6VarA);
    }

    public final void c() {
        Y();
        E();
        Q(null);
        A(0, 0);
    }

    public final ky7 d(iy7 iy7Var) {
        int iO = o();
        kda kdaVar = this.j0.a;
        if (iO == -1) {
            iO = 0;
        }
        g5a g5aVar = this.w;
        a aVar = this.k;
        return new ky7(aVar, iy7Var, kdaVar, iO, g5aVar, aVar.j);
    }

    public final long e() {
        Y();
        if (this.j0.a.p()) {
            return this.l0;
        }
        yt7 yt7Var = this.j0;
        if (yt7Var.k.d != yt7Var.b.d) {
            return iya.G(yt7Var.a.m(i(), this.a, 0L).m);
        }
        long j = yt7Var.p;
        if (this.j0.k.a()) {
            yt7 yt7Var2 = this.j0;
            hda hdaVarG = yt7Var2.a.g(yt7Var2.k.a, this.n);
            long jD = hdaVarG.d(this.j0.k.b);
            j = jD == Long.MIN_VALUE ? hdaVarG.d : jD;
        }
        yt7 yt7Var3 = this.j0;
        kda kdaVar = yt7Var3.a;
        Object obj = yt7Var3.k.a;
        hda hdaVar = this.n;
        kdaVar.g(obj, hdaVar);
        return iya.G(j + hdaVar.e);
    }

    public final long f() {
        Y();
        if (!x()) {
            return k();
        }
        yt7 yt7Var = this.j0;
        kda kdaVar = yt7Var.a;
        Object obj = yt7Var.b.a;
        hda hdaVar = this.n;
        kdaVar.g(obj, hdaVar);
        yt7 yt7Var2 = this.j0;
        if (yt7Var2.c == C.TIME_UNSET) {
            return iya.G(yt7Var2.a.m(i(), this.a, 0L).l);
        }
        return iya.G(this.j0.c) + iya.G(hdaVar.e);
    }

    public final int g() {
        Y();
        if (x()) {
            return this.j0.b.b;
        }
        return -1;
    }

    public final int h() {
        Y();
        if (x()) {
            return this.j0.b.c;
        }
        return -1;
    }

    public final int i() {
        Y();
        int iO = o();
        if (iO == -1) {
            return 0;
        }
        return iO;
    }

    public final int j() {
        Y();
        if (this.j0.a.p()) {
            return 0;
        }
        yt7 yt7Var = this.j0;
        return yt7Var.a.b(yt7Var.b.a);
    }

    public final long k() {
        Y();
        return iya.G(l(this.j0));
    }

    public final long l(yt7 yt7Var) {
        if (yt7Var.a.p()) {
            return iya.y(this.l0);
        }
        if (yt7Var.b.a()) {
            return yt7Var.r;
        }
        kda kdaVar = yt7Var.a;
        ye6 ye6Var = yt7Var.b;
        long j = yt7Var.r;
        Object obj = ye6Var.a;
        hda hdaVar = this.n;
        kdaVar.g(obj, hdaVar);
        return j + hdaVar.e;
    }

    public final kda m() {
        Y();
        return this.j0.a;
    }

    public final yha n() {
        Y();
        return (yha) this.j0.f4658i.f;
    }

    public final int o() {
        if (this.j0.a.p()) {
            return this.k0;
        }
        yt7 yt7Var = this.j0;
        return yt7Var.a.g(yt7Var.b.a, this.n).c;
    }

    public final long p() {
        Y();
        if (!x()) {
            kda kdaVarM = m();
            return kdaVarM.p() ? C.TIME_UNSET : iya.G(kdaVarM.m(i(), this.a, 0L).m);
        }
        yt7 yt7Var = this.j0;
        ye6 ye6Var = yt7Var.b;
        kda kdaVar = yt7Var.a;
        Object obj = ye6Var.a;
        hda hdaVar = this.n;
        kdaVar.g(obj, hdaVar);
        return iya.G(hdaVar.a(ye6Var.b, ye6Var.c));
    }

    public final boolean q() {
        Y();
        return this.j0.l;
    }

    public final int r() {
        Y();
        return this.j0.e;
    }

    public final qb2 t() {
        Y();
        return this.f4126h.c();
    }

    public final boolean u(int i2) {
        Y();
        return this.O.a.a.get(i2);
    }

    public final boolean v() {
        kda kdaVarM = m();
        return !kdaVarM.p() && kdaVarM.m(i(), this.a, 0L).a();
    }

    public final boolean x() {
        Y();
        return this.j0.b.a();
    }

    public final yt7 y(yt7 yt7Var, kda kdaVar, Pair pair) {
        jna.d(kdaVar.p() || pair != null);
        kda kdaVar2 = yt7Var.a;
        yt7 yt7VarG = yt7Var.g(kdaVar);
        if (kdaVar.p()) {
            ye6 ye6Var = yt7.s;
            long jY = iya.y(this.l0);
            yt7 yt7VarA = yt7VarG.b(ye6Var, jY, jY, jY, 0L, xga.d, this.b, ImmutableList.of()).a(ye6Var);
            yt7VarA.p = yt7VarA.r;
            return yt7VarA;
        }
        Object obj = yt7VarG.b.a;
        int i2 = iya.a;
        boolean zEquals = obj.equals(pair.first);
        ye6 ye6Var2 = !zEquals ? new ye6(pair.first) : yt7VarG.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jY2 = iya.y(f());
        if (!kdaVar2.p()) {
            jY2 -= kdaVar2.g(obj, this.n).e;
        }
        if (!zEquals || jLongValue < jY2) {
            ye6 ye6Var3 = ye6Var2;
            jna.h(!ye6Var3.a());
            yt7 yt7VarA2 = yt7VarG.b(ye6Var3, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? xga.d : yt7VarG.f4657h, !zEquals ? this.b : yt7VarG.f4658i, !zEquals ? ImmutableList.of() : yt7VarG.j).a(ye6Var3);
            yt7VarA2.p = jLongValue;
            return yt7VarA2;
        }
        if (jLongValue != jY2) {
            ye6 ye6Var4 = ye6Var2;
            jna.h(!ye6Var4.a());
            long jMax = Math.max(0L, yt7VarG.q - (jLongValue - jY2));
            long j = yt7VarG.p;
            if (yt7VarG.k.equals(yt7VarG.b)) {
                j = jLongValue + jMax;
            }
            yt7 yt7VarB = yt7VarG.b(ye6Var4, jLongValue, jLongValue, jLongValue, jMax, yt7VarG.f4657h, yt7VarG.f4658i, yt7VarG.j);
            yt7VarB.p = j;
            return yt7VarB;
        }
        int iB = kdaVar.b(yt7VarG.k.a);
        if (iB != -1 && kdaVar.f(iB, this.n, false).c == kdaVar.g(ye6Var2.a, this.n).c) {
            return yt7VarG;
        }
        kdaVar.g(ye6Var2.a, this.n);
        boolean zA = ye6Var2.a();
        hda hdaVar = this.n;
        long jA = zA ? hdaVar.a(ye6Var2.b, ye6Var2.c) : hdaVar.d;
        ye6 ye6Var5 = ye6Var2;
        yt7 yt7VarA3 = yt7VarG.b(ye6Var5, yt7VarG.r, yt7VarG.r, yt7VarG.d, jA - yt7VarG.r, yt7VarG.f4657h, yt7VarG.f4658i, yt7VarG.j).a(ye6Var5);
        yt7VarA3.p = jA;
        return yt7VarA3;
    }

    public final Pair z(kda kdaVar, int i2, long j) {
        if (kdaVar.p()) {
            this.k0 = i2;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.l0 = j;
            return null;
        }
        if (i2 == -1 || i2 >= kdaVar.o()) {
            i2 = kdaVar.a(this.G);
            j = iya.G(kdaVar.m(i2, this.a, 0L).l);
        }
        return kdaVar.i(this.a, this.n, i2, iya.y(j));
    }
}
