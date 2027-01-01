package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.audio.AudioSink$ConfigurationException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$InitializationException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$WriteException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i62 {
    public static final Object j0 = new Object();
    public static ScheduledExecutorService k0;
    public static int l0;
    public b62 A;
    public b62 B;
    public au7 C;
    public boolean D;
    public ByteBuffer E;
    public int F;
    public long G;
    public long H;
    public long I;
    public long J;
    public int K;
    public boolean L;
    public boolean M;
    public long N;
    public float O;
    public ByteBuffer P;
    public int Q;
    public ByteBuffer R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public ga0 Y;
    public opb Z;
    public final Context a;
    public boolean a0;
    public final mna b;
    public long b0;
    public final p41 c;
    public long c0;
    public final wka d;
    public boolean d0;
    public final ImmutableList e;
    public boolean e0;
    public final ImmutableList f;
    public Looper f0;
    public final r30 g;
    public long g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque f2993h;
    public long h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2994i;
    public Handler i0;
    public int j;
    public h62 k;
    public final e62 l;
    public final e62 m;
    public final mf9 n;
    public final pz o;
    public final bq7 p;
    public zx7 q;
    public du4 r;
    public z52 s;
    public z52 t;
    public a30 u;
    public AudioTrack v;
    public k20 w;
    public o20 x;
    public mna y;
    public d20 z;

    public i62(y52 y52Var) {
        Context context = (Context) y52Var.b;
        this.a = context;
        this.z = d20.c;
        this.w = context != null ? null : (k20) y52Var.c;
        this.b = (mna) y52Var.d;
        int i2 = jya.a;
        this.f2994i = false;
        this.j = 0;
        this.n = (mf9) y52Var.e;
        pz pzVar = (pz) y52Var.g;
        pzVar.getClass();
        this.o = pzVar;
        this.g = new r30(new ab6(this, 17));
        p41 p41Var = new p41();
        this.c = p41Var;
        wka wkaVar = new wka();
        wkaVar.m = jya.c;
        this.d = wkaVar;
        this.e = ImmutableList.of((wka) new hea(), (wka) p41Var, wkaVar);
        this.f = ImmutableList.of((wka) new gea(), (wka) p41Var, wkaVar);
        this.O = 1.0f;
        this.X = 0;
        this.Y = new ga0();
        au7 au7Var = au7.d;
        this.B = new b62(au7Var, 0L, 0L);
        this.C = au7Var;
        this.D = false;
        this.f2993h = new ArrayDeque();
        this.l = new e62();
        this.m = new e62();
        this.p = (bq7) y52Var.f;
    }

    public static boolean p(AudioTrack audioTrack) {
        return jya.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    public final void a(long j) {
        au7 au7Var;
        boolean zY = y();
        int i2 = 1;
        boolean z = false;
        mna mnaVar = this.b;
        if (zY) {
            au7Var = au7.d;
        } else {
            if (this.a0) {
                au7Var = au7.d;
            } else {
                z52 z52Var = this.t;
                if (z52Var.c == 0) {
                    int i3 = z52Var.a.F;
                    au7Var = this.C;
                    wp9 wp9Var = (wp9) mnaVar.d;
                    float f = au7Var.a;
                    wp9Var.getClass();
                    bxb.h(f > 0.0f);
                    if (wp9Var.c != f) {
                        wp9Var.c = f;
                        wp9Var.f4513i = true;
                    }
                    float f2 = au7Var.b;
                    bxb.h(f2 > 0.0f);
                    if (wp9Var.d != f2) {
                        wp9Var.d = f2;
                        wp9Var.f4513i = true;
                    }
                } else {
                    au7Var = au7.d;
                }
            }
            this.C = au7Var;
        }
        au7 au7Var2 = au7Var;
        if (!this.a0) {
            z52 z52Var2 = this.t;
            if (z52Var2.c == 0) {
                int i4 = z52Var2.a.F;
                z = this.D;
                ((dl9) mnaVar.b).o = z;
            }
        }
        this.D = z;
        this.f2993h.add(new b62(au7Var2, Math.max(0L, j), jya.U(this.t.e, k())));
        a30 a30Var = this.t.f4695i;
        this.u = a30Var;
        a30Var.a();
        du4 du4Var = this.r;
        if (du4Var != null) {
            boolean z2 = this.D;
            j30 j30Var = ((ub6) du4Var.a).D0;
            Handler handler = j30Var.a;
            if (handler != null) {
                handler.post(new i30(j30Var, z2, i2));
            }
        }
    }

    public final AudioTrack b(m3 m3Var, d20 d20Var, int i2, b bVar) throws AudioSink$InitializationException {
        try {
            AudioTrack audioTrackB = this.p.b(m3Var, d20Var, i2);
            int state = audioTrackB.getState();
            if (state == 1) {
                return audioTrackB;
            }
            try {
                audioTrackB.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, m3Var.b, m3Var.c, m3Var.a, bVar, m3Var.e, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioSink$InitializationException(0, m3Var.b, m3Var.c, m3Var.a, bVar, m3Var.e, e);
        }
    }

    public final AudioTrack c(z52 z52Var) throws AudioSink$InitializationException {
        try {
            return b(z52Var.a(), this.z, this.X, z52Var.a);
        } catch (AudioSink$InitializationException e) {
            du4 du4Var = this.r;
            if (du4Var != null) {
                du4Var.s(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:51:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0148  */
    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0159  */
    /* JADX WARN: Code duplicated, block: B:66:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:0x017e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0182  */
    /* JADX WARN: Code duplicated, block: B:75:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x0207  */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x01ec, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0207, please report this as an issue */
    public final void d(b bVar, int[] iArr) throws AudioSink$ConfigurationException {
        a30 a30Var;
        int iIntValue;
        int i2;
        boolean z;
        int i3;
        int iT;
        int i4;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int minBufferSize;
        boolean z3;
        int i8;
        double d;
        int iH;
        z52 z52Var;
        int i9;
        int iE;
        q();
        String str = bVar.n;
        int i10 = bVar.E;
        int i11 = bVar.D;
        int i12 = bVar.F;
        boolean zEquals = MimeTypes.AUDIO_RAW.equals(str);
        boolean z4 = this.f2994i;
        if (!zEquals) {
            a30Var = new a30(ImmutableList.of());
            z20 z20VarH = this.j != 0 ? h(bVar) : z20.d;
            if (this.j == 0 || !z20VarH.a) {
                Pair pairD = this.w.d(this.z, bVar);
                if (pairD == null) {
                    throw new AudioSink$ConfigurationException("Unable to configure passthrough for: " + bVar, bVar);
                }
                int iIntValue2 = ((Integer) pairD.first).intValue();
                iIntValue = ((Integer) pairD.second).intValue();
                i2 = i10;
                z = z4;
                i3 = -1;
                iT = -1;
                i4 = 2;
                i5 = iIntValue2;
            } else {
                str.getClass();
                int iD = rk6.d(str, bVar.k);
                int iS = jya.s(i11);
                boolean z5 = z20VarH.b;
                i5 = iD;
                i4 = 1;
                iT = -1;
                i6 = iS;
                i2 = i10;
                z2 = z5;
                z = true;
                i3 = -1;
            }
            if (i5 != 0) {
                throw new AudioSink$ConfigurationException("Invalid output encoding (mode=" + i4 + ") for: " + bVar, bVar);
            }
            if (i6 != 0) {
                throw new AudioSink$ConfigurationException("Invalid output channel config (mode=" + i4 + ") for: " + bVar, bVar);
            }
            i7 = bVar.j;
            if (MimeTypes.AUDIO_DTS_EXPRESS.equals(str) && i7 == -1) {
                i7 = 768000;
            }
            minBufferSize = AudioTrack.getMinBufferSize(i2, i6, i5);
            if (minBufferSize != -2) {
                z3 = true;
            } else {
                z3 = false;
            }
            bxb.m(z3);
            if (iT != -1) {
                i8 = iT;
            } else {
                i8 = 1;
            }
            if (z) {
                d = 8.0d;
            } else {
                d = 1.0d;
            }
            this.n.getClass();
            if (i4 != 0) {
                i3 = i3;
                long j = i2;
                long j2 = i8;
                iH = jya.h(minBufferSize * 4, a.b(((250000 * j) * j2) / 1000000), a.b(((750000 * j) * j2) / 1000000));
            } else if (i4 != 1) {
                iH = a.b((50000000 * ((long) mf9.e(i5))) / 1000000);
            } else {
                if (i4 == 2) {
                    gx8.c();
                    return;
                }
                if (i5 == 5) {
                    i9 = 500000;
                } else if (i5 == 8) {
                    i9 = 1000000;
                } else {
                    i9 = 250000;
                }
                if (i7 != -1) {
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    iE = sa2.q(i7, 8);
                } else {
                    iE = mf9.e(i5);
                }
                iH = a.b((((long) i9) * ((long) iE)) / 1000000);
            }
            int iMax = (((Math.max(minBufferSize, (int) (((double) iH) * d)) + i8) - 1) / i8) * i8;
            this.d0 = false;
            z52Var = new z52(bVar, i3, i4, iT, i2, i6, i5, iMax, a30Var, z, z2, this.a0);
            if (o()) {
                this.s = z52Var;
            } else {
                this.t = z52Var;
            }
        }
        bxb.h(jya.K(i12));
        int iT2 = jya.t(i12) * i11;
        ev4 ev4Var = new ev4(4);
        ev4Var.f(this.e);
        e30[] e30VarArr = (e30[]) this.b.c;
        ev4Var.e(e30VarArr.length, e30VarArr);
        a30Var = new a30(ev4Var.b());
        if (a30Var.equals(this.u)) {
            a30Var = this.u;
        }
        int i13 = bVar.G;
        int i14 = bVar.H;
        wka wkaVar = this.d;
        wkaVar.f4501i = i13;
        wkaVar.j = i14;
        this.c.f3854i = iArr;
        c30 c30Var = new c30(i10, i11, i12);
        try {
            ImmutableList immutableList = a30Var.a;
            if (c30Var.equals(c30.e)) {
                throw new AudioProcessor$UnhandledAudioFormatException(c30Var);
            }
            for (int i15 = 0; i15 < immutableList.size(); i15++) {
                e30 e30Var = (e30) immutableList.get(i15);
                c30 c30VarA = e30Var.a(c30Var);
                if (e30Var.isActive()) {
                    bxb.m(!c30VarA.equals(c30.e));
                    c30Var = c30VarA;
                }
            }
            int i16 = c30Var.b;
            int i17 = c30Var.c;
            int i18 = c30Var.a;
            iIntValue = jya.s(i16);
            iT = jya.t(i17) * i16;
            i5 = i17;
            z = z4;
            i3 = iT2;
            i4 = 0;
            i2 = i18;
        } catch (AudioProcessor$UnhandledAudioFormatException e) {
            throw new AudioSink$ConfigurationException(e, bVar);
        }
        i6 = iIntValue;
        z2 = false;
        if (i5 != 0) {
            throw new AudioSink$ConfigurationException("Invalid output encoding (mode=" + i4 + ") for: " + bVar, bVar);
        }
        if (i6 != 0) {
            throw new AudioSink$ConfigurationException("Invalid output channel config (mode=" + i4 + ") for: " + bVar, bVar);
        }
        i7 = bVar.j;
        if (MimeTypes.AUDIO_DTS_EXPRESS.equals(str)) {
            i7 = 768000;
        }
        minBufferSize = AudioTrack.getMinBufferSize(i2, i6, i5);
        if (minBufferSize != -2) {
            z3 = true;
        } else {
            z3 = false;
        }
        bxb.m(z3);
        if (iT != -1) {
            i8 = iT;
        } else {
            i8 = 1;
        }
        if (z) {
            d = 8.0d;
        } else {
            d = 1.0d;
        }
        this.n.getClass();
        if (i4 != 0) {
            i3 = i3;
            long j3 = i2;
            long j4 = i8;
            iH = jya.h(minBufferSize * 4, a.b(((250000 * j3) * j4) / 1000000), a.b(((750000 * j3) * j4) / 1000000));
        } else if (i4 != 1) {
            iH = a.b((50000000 * ((long) mf9.e(i5))) / 1000000);
        } else {
            if (i4 == 2) {
                gx8.c();
                return;
            }
            if (i5 == 5) {
                i9 = 500000;
            } else if (i5 == 8) {
                i9 = 1000000;
            } else {
                i9 = 250000;
            }
            if (i7 != -1) {
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                iE = sa2.q(i7, 8);
            } else {
                iE = mf9.e(i5);
            }
            iH = a.b((((long) i9) * ((long) iE)) / 1000000);
        }
        int iMax2 = (((Math.max(minBufferSize, (int) (((double) iH) * d)) + i8) - 1) / i8) * i8;
        this.d0 = false;
        z52Var = new z52(bVar, i3, i4, iT, i2, i6, i5, iMax2, a30Var, z, z2, this.a0);
        if (o()) {
            this.s = z52Var;
        } else {
            this.t = z52Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    public final void e(long j) throws AudioSink$WriteException {
        int iWrite;
        du4 du4Var;
        uf3 uf3Var;
        boolean z;
        e62 e62Var = this.m;
        if (this.R == null) {
            return;
        }
        boolean z2 = false;
        if (((Exception) e62Var.c) != null) {
            synchronized (j0) {
                z = l0 > 0;
            }
            if (z || SystemClock.elapsedRealtime() < e62Var.b) {
                return;
            }
        }
        int iRemaining = this.R.remaining();
        if (this.a0) {
            bxb.m(j != C.TIME_UNSET);
            if (j == Long.MIN_VALUE) {
                j = this.b0;
            } else {
                this.b0 = j;
            }
            AudioTrack audioTrack = this.v;
            ByteBuffer byteBuffer = this.R;
            if (jya.a >= 26) {
                iWrite = audioTrack.write(byteBuffer, iRemaining, 1, 1000 * j);
            } else {
                if (this.E == null) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                    this.E = byteBufferAllocate;
                    byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                    this.E.putInt(1431633921);
                }
                if (this.F == 0) {
                    this.E.putInt(4, iRemaining);
                    this.E.putLong(8, j * 1000);
                    this.E.position(0);
                    this.F = iRemaining;
                }
                int iRemaining2 = this.E.remaining();
                if (iRemaining2 <= 0) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining, 1);
                    if (iWrite < 0) {
                        this.F = 0;
                    } else {
                        this.F -= iWrite;
                    }
                } else {
                    int iWrite2 = audioTrack.write(this.E, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.F = 0;
                        iWrite = iWrite2;
                    } else if (iWrite2 < iRemaining2) {
                        iWrite = 0;
                    } else {
                        iWrite = audioTrack.write(byteBuffer, iRemaining, 1);
                        if (iWrite < 0) {
                            this.F = 0;
                        } else {
                            this.F -= iWrite;
                        }
                    }
                }
            }
        } else {
            iWrite = this.v.write(this.R, iRemaining, 1);
        }
        this.c0 = SystemClock.elapsedRealtime();
        if (iWrite < 0) {
            if ((jya.a >= 24 && iWrite == -6) || iWrite == -32) {
                if (k() > 0) {
                    z2 = true;
                } else if (p(this.v)) {
                    if (this.t.c == 1) {
                        this.d0 = true;
                    }
                    z2 = true;
                }
            }
            AudioSink$WriteException audioSink$WriteException = new AudioSink$WriteException(iWrite, this.t.a, z2);
            du4 du4Var2 = this.r;
            if (du4Var2 != null) {
                du4Var2.s(audioSink$WriteException);
            }
            if (!audioSink$WriteException.isRecoverable || this.a == null) {
                e62Var.f(audioSink$WriteException);
                return;
            } else {
                this.w = k20.c;
                throw audioSink$WriteException;
            }
        }
        e62Var.c = null;
        e62Var.a = C.TIME_UNSET;
        e62Var.b = C.TIME_UNSET;
        if (p(this.v)) {
            if (this.J > 0) {
                this.e0 = false;
            }
            if (this.V && (du4Var = this.r) != null && iWrite < iRemaining && !this.e0 && (uf3Var = ((ub6) du4Var.a).F) != null) {
                uf3Var.a.M = true;
            }
        }
        int i2 = this.t.c;
        if (i2 == 0) {
            this.I += (long) iWrite;
        }
        if (iWrite == iRemaining) {
            if (i2 != 0) {
                bxb.m(this.R == this.P);
                this.J = (((long) this.K) * ((long) this.Q)) + this.J;
            }
            this.R = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    public final boolean f() throws AudioSink$WriteException {
        ByteBuffer byteBuffer;
        if (!this.u.d()) {
            e(Long.MIN_VALUE);
            if (this.R == null) {
                return true;
            }
            return false;
        }
        a30 a30Var = this.u;
        if (a30Var.d() && !a30Var.d) {
            a30Var.d = true;
            ((e30) a30Var.b.get(0)).queueEndOfStream();
        }
        t(Long.MIN_VALUE);
        if (!this.u.c() || ((byteBuffer = this.R) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void g() {
        mna mnaVar;
        if (o()) {
            this.G = 0L;
            this.H = 0L;
            this.I = 0L;
            this.J = 0L;
            this.e0 = false;
            this.K = 0;
            this.B = new b62(this.C, 0L, 0L);
            this.N = 0L;
            this.A = null;
            this.f2993h.clear();
            this.P = null;
            this.Q = 0;
            this.R = null;
            this.T = false;
            this.S = false;
            this.U = false;
            this.E = null;
            this.F = 0;
            this.d.o = 0L;
            a30 a30Var = this.t.f4695i;
            this.u = a30Var;
            a30Var.a();
            AudioTrack audioTrack = this.g.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.v.pause();
            }
            if (p(this.v)) {
                h62 h62Var = this.k;
                h62Var.getClass();
                h62Var.a(this.v);
            }
            m3 m3VarA = this.t.a();
            z52 z52Var = this.s;
            if (z52Var != null) {
                this.t = z52Var;
                this.s = null;
            }
            r30 r30Var = this.g;
            r30Var.e();
            r30Var.c = null;
            r30Var.e = null;
            if (jya.a >= 24 && (mnaVar = this.y) != null) {
                AudioTrack audioTrack2 = (AudioTrack) mnaVar.c;
                d62 d62Var = (d62) mnaVar.d;
                d62Var.getClass();
                audioTrack2.removeOnRoutingChangedListener(d62Var);
                mnaVar.d = null;
                this.y = null;
            }
            AudioTrack audioTrack3 = this.v;
            du4 du4Var = this.r;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (j0) {
                try {
                    if (k0 == null) {
                        k0 = Executors.newSingleThreadScheduledExecutor(new zo(10));
                    }
                    l0++;
                    k0.schedule(new m91(audioTrack3, du4Var, handler, m3VarA, 2), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.v = null;
        }
        e62 e62Var = this.m;
        e62Var.c = null;
        e62Var.a = C.TIME_UNSET;
        e62Var.b = C.TIME_UNSET;
        e62 e62Var2 = this.l;
        e62Var2.c = null;
        e62Var2.a = C.TIME_UNSET;
        e62Var2.b = C.TIME_UNSET;
        this.g0 = 0L;
        this.h0 = 0L;
        Handler handler2 = this.i0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final z20 h(b bVar) {
        boolean zBooleanValue;
        if (this.d0) {
            return z20.d;
        }
        d20 d20Var = this.z;
        pz pzVar = this.o;
        pzVar.getClass();
        bVar.getClass();
        int i2 = bVar.E;
        d20Var.getClass();
        int i3 = jya.a;
        if (i3 < 29 || i2 == -1) {
            return z20.d;
        }
        Context context = (Context) pzVar.a;
        Boolean bool = (Boolean) pzVar.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = x20.p(context).getParameters("offloadVariableRateSupported");
                pzVar.b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                pzVar.b = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) pzVar.b).booleanValue();
        }
        String str = bVar.n;
        str.getClass();
        int iD = rk6.d(str, bVar.k);
        if (iD == 0 || i3 < jya.q(iD)) {
            return z20.d;
        }
        int iS = jya.s(bVar.D);
        if (iS == 0) {
            return z20.d;
        }
        try {
            AudioFormat audioFormatR = jya.r(i2, iS, iD);
            return i3 >= 31 ? tl.l(audioFormatR, (AudioAttributes) d20Var.a().b, zBooleanValue) : nk.l(audioFormatR, (AudioAttributes) d20Var.a().b, zBooleanValue);
        } catch (IllegalArgumentException unused) {
            return z20.d;
        }
    }

    public final int i(b bVar) {
        q();
        String str = bVar.n;
        int i2 = bVar.F;
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (!jya.K(i2)) {
                ij6.t(i2, "Invalid PCM encoding: ");
                return 0;
            }
            if (i2 != 2) {
                return 1;
            }
        } else if (this.w.d(this.z, bVar) == null) {
            return 0;
        }
        return 2;
    }

    public final long j() {
        z52 z52Var = this.t;
        return z52Var.c == 0 ? this.G / ((long) z52Var.b) : this.H;
    }

    public final long k() {
        z52 z52Var = this.t;
        if (z52Var.c != 0) {
            return this.J;
        }
        long j = this.I;
        long j2 = z52Var.d;
        int i2 = jya.a;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x018d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:108:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ef A[LOOP:0: B:111:0x01d0->B:119:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x020d  */
    /* JADX WARN: Code duplicated, block: B:126:0x020f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0217  */
    /* JADX WARN: Code duplicated, block: B:130:0x021a  */
    /* JADX WARN: Code duplicated, block: B:132:0x022d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0231  */
    /* JADX WARN: Code duplicated, block: B:136:0x0242  */
    /* JADX WARN: Code duplicated, block: B:139:0x024c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0251  */
    /* JADX WARN: Code duplicated, block: B:162:0x0281  */
    /* JADX WARN: Code duplicated, block: B:163:0x0284  */
    /* JADX WARN: Code duplicated, block: B:165:0x0288  */
    /* JADX WARN: Code duplicated, block: B:168:0x0298  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:173:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:195:0x033f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0346  */
    /* JADX WARN: Code duplicated, block: B:198:0x0348  */
    /* JADX WARN: Code duplicated, block: B:200:0x0354 A[LOOP:1: B:199:0x0352->B:200:0x0354, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x0367 A[LOOP:2: B:202:0x0365->B:203:0x0367, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x0388  */
    /* JADX WARN: Code duplicated, block: B:208:0x038e  */
    /* JADX WARN: Code duplicated, block: B:215:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:218:0x03af  */
    /* JADX WARN: Code duplicated, block: B:219:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:221:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:229:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:234:0x0406  */
    /* JADX WARN: Code duplicated, block: B:239:0x0416  */
    /* JADX WARN: Code duplicated, block: B:240:0x0421  */
    /* JADX WARN: Code duplicated, block: B:242:0x042f  */
    /* JADX WARN: Code duplicated, block: B:244:0x043a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0441  */
    /* JADX WARN: Code duplicated, block: B:248:0x044b  */
    /* JADX WARN: Code duplicated, block: B:252:0x0461  */
    /* JADX WARN: Code duplicated, block: B:255:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:70:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:87:0x0168  */
    /* JADX WARN: Code duplicated, block: B:88:0x016a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0176  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x039e, code lost:
    
        if (r13 == 0) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0116, code lost:
    
        if (r9.b() == 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l(java.nio.ByteBuffer r28, final long r29, int r31) throws io.bidmachine.media3.exoplayer.audio.AudioSink$WriteException, io.bidmachine.media3.exoplayer.audio.AudioSink$InitializationException {
        /*
            Method dump skipped, instruction units count: 1166
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.l(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean m() {
        if (o()) {
            return !(jya.a >= 29 && this.v.isOffloadedPlayback() && this.U) && this.g.d(k());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0188  */
    /* JADX WARN: Code duplicated, block: B:88:? A[SYNTHETIC] */
    public final boolean n() throws AudioSink$InitializationException {
        AudioTrack audioTrackC;
        o20 o20Var;
        zx7 zx7Var;
        boolean z;
        e62 e62Var = this.l;
        if (((Exception) e62Var.c) != null) {
            synchronized (j0) {
                z = l0 > 0;
            }
            if (z || SystemClock.elapsedRealtime() < e62Var.b) {
                return false;
            }
        }
        try {
            z52 z52Var = this.t;
            z52Var.getClass();
            audioTrackC = c(z52Var);
        } catch (AudioSink$InitializationException e) {
            z52 z52Var2 = this.t;
            if (z52Var2.f4694h > 1000000) {
                z52 z52Var3 = new z52(z52Var2.a, z52Var2.b, z52Var2.c, z52Var2.d, z52Var2.e, z52Var2.f, z52Var2.g, 1000000, z52Var2.f4695i, z52Var2.j, z52Var2.k, z52Var2.l);
                try {
                    audioTrackC = c(z52Var3);
                    this.t = z52Var3;
                } catch (AudioSink$InitializationException e2) {
                    e.addSuppressed(e2);
                    if (this.t.c == 1) {
                        throw e;
                    }
                    this.d0 = true;
                    throw e;
                }
            }
            if (this.t.c == 1) {
                throw e;
            }
            this.d0 = true;
            throw e;
        }
        this.v = audioTrackC;
        if (p(audioTrackC)) {
            AudioTrack audioTrack = this.v;
            if (this.k == null) {
                this.k = new h62(this);
            }
            h62 h62Var = this.k;
            Handler handler = h62Var.b;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new f62(handler, 0), (g62) h62Var.c);
            z52 z52Var4 = this.t;
            if (z52Var4.k) {
                AudioTrack audioTrack2 = this.v;
                b bVar = z52Var4.a;
                audioTrack2.setOffloadDelayPadding(bVar.G, bVar.H);
            }
        }
        int i2 = jya.a;
        if (i2 >= 31 && (zx7Var = this.q) != null) {
            tl.o(this.v, zx7Var);
        }
        this.X = this.v.getAudioSessionId();
        r30 r30Var = this.g;
        AudioTrack audioTrack3 = this.v;
        z52 z52Var5 = this.t;
        boolean z2 = z52Var5.c == 2;
        int i3 = z52Var5.g;
        int i4 = z52Var5.d;
        int i5 = z52Var5.f4694h;
        r30Var.c = audioTrack3;
        r30Var.d = i5;
        r30Var.e = new q30(audioTrack3, 0);
        r30Var.f = audioTrack3.getSampleRate();
        int i6 = 5;
        r30Var.g = z2 && i2 < 23 && (i3 == 5 || i3 == 6);
        boolean zK = jya.K(i3);
        r30Var.p = zK;
        r30Var.f4004h = zK ? jya.U(r30Var.f, i5 / i4) : -9223372036854775807L;
        r30Var.s = 0L;
        r30Var.t = 0L;
        r30Var.G = false;
        r30Var.H = 0L;
        r30Var.u = 0L;
        r30Var.o = false;
        r30Var.x = C.TIME_UNSET;
        r30Var.y = C.TIME_UNSET;
        r30Var.q = 0L;
        r30Var.n = 0L;
        r30Var.f4005i = 1.0f;
        if (o()) {
            this.v.setVolume(this.O);
        }
        this.Y.getClass();
        opb opbVar = this.Z;
        if (opbVar != null && i2 >= 23) {
            this.v.setPreferredDevice((AudioDeviceInfo) opbVar.b);
            o20 o20Var2 = this.x;
            if (o20Var2 != null) {
                o20Var2.b((AudioDeviceInfo) this.Z.b);
            }
        }
        if (i2 >= 24 && (o20Var = this.x) != null) {
            this.y = new mna(this.v, o20Var);
        }
        this.M = true;
        du4 du4Var = this.r;
        if (du4Var != null) {
            m3 m3VarA = this.t.a();
            j30 j30Var = ((ub6) du4Var.a).D0;
            Handler handler2 = j30Var.a;
            if (handler2 != null) {
                handler2.post(new g30(j30Var, m3VarA, i6));
            }
        }
        return true;
    }

    public final boolean o() {
        return this.v != null;
    }

    public final void q() {
        Context context;
        k20 k20VarC;
        m20 m20Var;
        if (this.x == null && (context = this.a) != null) {
            this.f0 = Looper.myLooper();
            o20 o20Var = new o20(context, new l52(this, 1), this.z, this.Z);
            this.x = o20Var;
            if (o20Var.j) {
                k20VarC = o20Var.g;
                k20VarC.getClass();
            } else {
                o20Var.j = true;
                n20 n20Var = o20Var.f;
                if (n20Var != null) {
                    n20Var.a.registerContentObserver(n20Var.b, false, n20Var);
                }
                int i2 = jya.a;
                Handler handler = o20Var.c;
                Context context2 = o20Var.a;
                if (i2 >= 23 && (m20Var = o20Var.d) != null) {
                    x20.p(context2).registerAudioDeviceCallback(m20Var, handler);
                }
                k20VarC = k20.c(context2, context2.registerReceiver(o20Var.e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), o20Var.f3775i, o20Var.f3774h);
                o20Var.g = k20VarC;
            }
            this.w = k20VarC;
        }
        this.w.getClass();
    }

    public final void r() {
        this.V = true;
        if (o()) {
            r30 r30Var = this.g;
            if (r30Var.x != C.TIME_UNSET) {
                r30Var.I.getClass();
                r30Var.x = jya.O(SystemClock.elapsedRealtime());
            }
            q30 q30Var = r30Var.e;
            q30Var.getClass();
            q30Var.a();
            this.v.play();
        }
    }

    public final void s() {
        if (this.T) {
            return;
        }
        this.T = true;
        long jK = k();
        r30 r30Var = this.g;
        r30Var.z = r30Var.b();
        r30Var.I.getClass();
        r30Var.x = jya.O(SystemClock.elapsedRealtime());
        r30Var.A = jK;
        if (p(this.v)) {
            this.U = false;
        }
        this.v.stop();
        this.F = 0;
    }

    public final void t(long j) throws AudioSink$WriteException {
        ByteBuffer byteBuffer;
        e(j);
        if (this.R != null) {
            return;
        }
        if (!this.u.d()) {
            ByteBuffer byteBuffer2 = this.P;
            if (byteBuffer2 != null) {
                x(byteBuffer2);
                e(j);
                return;
            }
            return;
        }
        while (!this.u.c()) {
            do {
                a30 a30Var = this.u;
                if (a30Var.d()) {
                    ByteBuffer byteBuffer3 = a30Var.c[a30Var.b()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        a30Var.e(e30.a);
                        byteBuffer = a30Var.c[a30Var.b()];
                    }
                } else {
                    byteBuffer = e30.a;
                }
                if (byteBuffer.hasRemaining()) {
                    x(byteBuffer);
                    e(j);
                } else {
                    ByteBuffer byteBuffer4 = this.P;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    a30 a30Var2 = this.u;
                    ByteBuffer byteBuffer5 = this.P;
                    if (a30Var2.d() && !a30Var2.d) {
                        a30Var2.e(byteBuffer5);
                    }
                }
            } while (this.R == null);
            return;
        }
    }

    public final void u() {
        g();
        cva it = this.e.iterator();
        while (it.hasNext()) {
            ((e30) it.next()).reset();
        }
        cva it2 = this.f.iterator();
        while (it2.hasNext()) {
            ((e30) it2.next()).reset();
        }
        a30 a30Var = this.u;
        if (a30Var != null) {
            ImmutableList immutableList = a30Var.a;
            for (int i2 = 0; i2 < immutableList.size(); i2++) {
                e30 e30Var = (e30) immutableList.get(i2);
                e30Var.flush();
                e30Var.reset();
            }
            a30Var.c = new ByteBuffer[0];
            c30 c30Var = c30.e;
            a30Var.d = false;
        }
        this.V = false;
        this.d0 = false;
    }

    public final void v() {
        if (o()) {
            try {
                this.v.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.C.a).setPitch(this.C.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                te6.K0("Failed to set playback params", e);
            }
            au7 au7Var = new au7(this.v.getPlaybackParams().getSpeed(), this.v.getPlaybackParams().getPitch());
            this.C = au7Var;
            float f = au7Var.a;
            r30 r30Var = this.g;
            r30Var.f4005i = f;
            q30 q30Var = r30Var.e;
            if (q30Var != null) {
                q30Var.a();
            }
            r30Var.e();
        }
    }

    public final void w(int i2, int i3) {
        z52 z52Var;
        AudioTrack audioTrack = this.v;
        if (audioTrack == null || !p(audioTrack) || (z52Var = this.t) == null || !z52Var.k) {
            return;
        }
        this.v.setOffloadDelayPadding(i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:47:0x013f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:54:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x014f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x0157  */
    /* JADX WARN: Code duplicated, block: B:63:0x0173  */
    /* JADX WARN: Code duplicated, block: B:64:0x0186  */
    /* JADX WARN: Code duplicated, block: B:65:0x0193  */
    /* JADX WARN: Code duplicated, block: B:66:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0057 A[SYNTHETIC] */
    public final void x(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        bxb.m(this.R == null);
        if (byteBuffer.hasRemaining()) {
            if (this.t.c != 0) {
                byteBufferOrder = byteBuffer;
            } else {
                int iW = (int) jya.W(jya.O(20L), this.t.e, 1000000L, RoundingMode.UP);
                long jK = k();
                long j = iW;
                if (jK >= j) {
                    byteBufferOrder = byteBuffer;
                } else {
                    z52 z52Var = this.t;
                    int i6 = z52Var.g;
                    int i7 = z52Var.d;
                    int i8 = (int) jK;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i8 < iW) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                i4 = (byteBuffer.get() & 255) << 24;
                            } else if (i6 == 4) {
                                float fG = jya.g(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i4 = (int) (fG < 0.0f ? (-fG) * (-2.1474836E9f) : fG * 2.1474836E9f);
                            } else if (i6 != 21) {
                                if (i6 == 22) {
                                    i2 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i6 == 268435456) {
                                    i2 = (byteBuffer.get() & 255) << 24;
                                    i3 = (byteBuffer.get() & 255) << 16;
                                } else if (i6 == 1342177280) {
                                    i2 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i3 = (byteBuffer.get() & 255) << 8;
                                } else if (i6 != 1610612736) {
                                    g0.e();
                                    return;
                                } else {
                                    i2 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i3 = byteBuffer.get() & 255;
                                }
                                i4 = i2 | i3;
                            } else {
                                i2 = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            }
                            i5 = (int) ((((long) i4) * ((long) i8)) / j);
                            if (i6 != 2) {
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 3) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 4) {
                                if (i6 != 21) {
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                } else if (i6 != 22) {
                                    byteBufferOrder.put((byte) i5);
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                } else if (i6 != 268435456) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                } else if (i6 != 1342177280) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                } else {
                                    if (i6 == 1610612736) {
                                        g0.e();
                                        return;
                                    }
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) i5);
                                }
                            } else if (i5 < 0) {
                                byteBufferOrder.putFloat((-i5) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i5 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i7) {
                                i8++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i2 = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i3 = (b & 255) << 24;
                        i4 = i2 | i3;
                        i5 = (int) ((((long) i4) * ((long) i8)) / j);
                        if (i6 != 2) {
                            byteBufferOrder.put((byte) (i5 >> 16));
                            byteBufferOrder.put((byte) (i5 >> 24));
                        } else if (i6 != 3) {
                            byteBufferOrder.put((byte) (i5 >> 24));
                        } else if (i6 != 4) {
                            if (i6 != 21) {
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 22) {
                                byteBufferOrder.put((byte) i5);
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 268435456) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                            } else if (i6 != 1342177280) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 8));
                            } else {
                                if (i6 == 1610612736) {
                                    g0.e();
                                    return;
                                }
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) i5);
                            }
                        } else if (i5 < 0) {
                            byteBufferOrder.putFloat((-i5) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i5 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i7) {
                            i8++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            }
            this.R = byteBufferOrder;
        }
    }

    public final boolean y() {
        z52 z52Var = this.t;
        return z52Var != null && z52Var.j && jya.a >= 23;
    }
}
