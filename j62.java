package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.g0;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j62 implements l30 {
    public static final Object d0 = new Object();
    public static ExecutorService e0;
    public static int f0;
    public int A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;
    public float J;
    public f30[] K;
    public ByteBuffer[] L;
    public ByteBuffer M;
    public int N;
    public ByteBuffer O;
    public byte[] P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int W;
    public ha0 X;
    public w52 Y;
    public boolean Z;
    public final l20 a;
    public long a0;
    public final mna b;
    public boolean b0;
    public final boolean c;
    public boolean c0;
    public final q41 d;
    public final xka e;
    public final f30[] f;
    public final f30[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pm1 f3370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s30 f3371i;
    public final ArrayDeque j;
    public final boolean k;
    public final int l;
    public h62 m;
    public final e61 n;
    public final e61 o;
    public final oya p;
    public ay7 q;
    public h9c r;
    public a62 s;
    public a62 t;
    public AudioTrack u;
    public c20 v;
    public c62 w;
    public c62 x;
    public zt7 y;
    public ByteBuffer z;

    public j62(mna mnaVar) {
        this.a = (l20) mnaVar.c;
        mna mnaVar2 = (mna) mnaVar.b;
        this.b = mnaVar2;
        int i2 = iya.a;
        this.c = false;
        this.k = false;
        this.l = 0;
        this.p = (oya) mnaVar.d;
        pm1 pm1Var = new pm1(1);
        this.f3370h = pm1Var;
        pm1Var.c();
        this.f3371i = new s30(new gz6(this, 15));
        q41 q41Var = new q41();
        this.d = q41Var;
        xka xkaVar = new xka();
        xkaVar.m = iya.f;
        this.e = xkaVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new uv8(), q41Var, xkaVar);
        Collections.addAll(arrayList, (f30[]) mnaVar2.c);
        this.f = (f30[]) arrayList.toArray(new f30[0]);
        this.g = new f30[]{new qq3()};
        this.J = 1.0f;
        this.v = c20.g;
        this.W = 0;
        this.X = new ha0();
        zt7 zt7Var = zt7.d;
        this.x = new c62(zt7Var, false, 0L, 0L);
        this.y = zt7Var;
        this.R = -1;
        this.K = new f30[0];
        this.L = new ByteBuffer[0];
        this.j = new ArrayDeque();
        this.n = new e61(2);
        this.o = new e61(2);
    }

    public static AudioFormat e(int i2, int i3, int i4) {
        return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    public static boolean n(AudioTrack audioTrack) {
        return iya.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final void a(long j) {
        zt7 zt7Var;
        boolean z;
        k30 k30Var;
        Handler handler;
        boolean zT = t();
        mna mnaVar = this.b;
        if (zT) {
            zt7Var = g().a;
            xp9 xp9Var = (xp9) mnaVar.d;
            float f = zt7Var.a;
            if (xp9Var.c != f) {
                xp9Var.c = f;
                xp9Var.f4579i = true;
            }
            float f2 = zt7Var.b;
            if (xp9Var.d != f2) {
                xp9Var.d = f2;
                xp9Var.f4579i = true;
            }
        } else {
            zt7Var = zt7.d;
        }
        zt7 zt7Var2 = zt7Var;
        int i2 = 0;
        if (t()) {
            boolean z2 = g().b;
            ((el9) mnaVar.b).m = z2;
            z = z2;
        } else {
            z = false;
        }
        this.j.add(new c62(zt7Var2, z, Math.max(0L, j), (i() * 1000000) / ((long) this.t.e)));
        f30[] f30VarArr = this.t.f31i;
        ArrayList arrayList = new ArrayList();
        for (f30 f30Var : f30VarArr) {
            if (f30Var.isActive()) {
                arrayList.add(f30Var);
            } else {
                f30Var.flush();
            }
        }
        int size = arrayList.size();
        this.K = (f30[]) arrayList.toArray(new f30[size]);
        this.L = new ByteBuffer[size];
        int i3 = 0;
        while (true) {
            f30[] f30VarArr2 = this.K;
            if (i3 >= f30VarArr2.length) {
                break;
            }
            f30 f30Var2 = f30VarArr2[i3];
            f30Var2.flush();
            this.L[i3] = f30Var2.getOutput();
            i3++;
        }
        h9c h9cVar = this.r;
        if (h9cVar == null || (handler = (k30Var = ((vb6) h9cVar.b).F0).a) == null) {
            return;
        }
        handler.post(new i30(k30Var, z, i2));
    }

    public final void b(ox3 ox3Var, int[] iArr) {
        f30[] f30VarArr;
        int iP;
        int iIntValue;
        int iA;
        int i2;
        int i3;
        int i4;
        int iH;
        int[] iArr2;
        String str = ox3Var.l;
        int i5 = ox3Var.z;
        int i6 = ox3Var.y;
        int i7 = ox3Var.A;
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            jna.d(iya.w(i7));
            int iP2 = iya.p(i7, i6);
            f30[] f30VarArr2 = (this.c && (i7 == 536870912 || i7 == 805306368 || i7 == 4)) ? this.g : this.f;
            int i8 = ox3Var.B;
            int i9 = ox3Var.C;
            xka xkaVar = this.e;
            xkaVar.f4570i = i8;
            xkaVar.j = i9;
            if (iya.a < 21 && i6 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i10 = 0; i10 < 6; i10++) {
                    iArr2[i10] = i10;
                }
            } else {
                iArr2 = iArr;
            }
            this.d.f3933i = iArr2;
            b30 b30Var = new b30(i5, i6, i7);
            for (f30 f30Var : f30VarArr2) {
                try {
                    b30 b30VarA = f30Var.a(b30Var);
                    if (f30Var.isActive()) {
                        b30Var = b30VarA;
                    }
                } catch (AudioProcessor$UnhandledAudioFormatException e) {
                    throw new AudioSink$ConfigurationException(e, ox3Var);
                }
            }
            int i11 = b30Var.c;
            int i12 = b30Var.b;
            i3 = b30Var.a;
            int iK = iya.k(i12);
            iP = iya.p(i11, i12);
            i4 = iP2;
            iA = i11;
            f30VarArr = f30VarArr2;
            iIntValue = iK;
            i2 = 0;
        } else {
            f30VarArr = new f30[0];
            iP = -1;
            if (u(this.v, ox3Var)) {
                String str2 = ox3Var.l;
                str2.getClass();
                iA = qk6.a(str2, ox3Var.f3848i);
                iIntValue = iya.k(i6);
                i2 = 1;
            } else {
                Pair pairA = this.a.a(ox3Var);
                if (pairA == null) {
                    throw new AudioSink$ConfigurationException("Unable to configure passthrough for: " + ox3Var, ox3Var);
                }
                int iIntValue2 = ((Integer) pairA.first).intValue();
                iIntValue = ((Integer) pairA.second).intValue();
                iA = iIntValue2;
                i2 = 2;
            }
            i3 = i5;
            i4 = -1;
        }
        if (iA == 0) {
            throw new AudioSink$ConfigurationException("Invalid output encoding (mode=" + i2 + ") for: " + ox3Var, ox3Var);
        }
        if (iIntValue == 0) {
            throw new AudioSink$ConfigurationException("Invalid output channel config (mode=" + i2 + ") for: " + ox3Var, ox3Var);
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i3, iIntValue, iA);
        jna.h(minBufferSize != -2);
        double d = this.k ? 8.0d : 1.0d;
        this.p.getClass();
        if (i2 == 0) {
            iIntValue = iIntValue;
            long j = i3;
            long j2 = iP;
            iH = iya.h(minBufferSize * 4, a.b(((250000 * j) * j2) / 1000000), a.b(((750000 * j) * j2) / 1000000));
        } else if (i2 == 1) {
            iH = a.b((((long) oya.i(iA)) * 50000000) / 1000000);
        } else {
            if (i2 != 2) {
                gx8.c();
                return;
            }
            iH = a.b((((long) (iA == 5 ? 500000 : 250000)) * ((long) oya.i(iA))) / 1000000);
        }
        int iMax = (((Math.max(minBufferSize, (int) (((double) iH) * d)) + iP) - 1) / iP) * iP;
        this.b0 = false;
        a62 a62Var = new a62(ox3Var, i4, i2, iP, i3, iIntValue, iA, iMax, f30VarArr);
        if (m()) {
            this.s = a62Var;
        } else {
            this.t = a62Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final boolean c() {
        /*
            r9 = this;
            int r0 = r9.R
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.R = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.R
            f30[] r5 = r9.K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.queueEndOfStream()
        L1f:
            r9.p(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L29
            goto L3a
        L29:
            int r0 = r9.R
            int r0 = r0 + r1
            r9.R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            r9.v(r0, r7)
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
        L3a:
            return r2
        L3b:
            r9.R = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j62.c():boolean");
    }

    public final void d() {
        if (m()) {
            this.B = 0L;
            this.C = 0L;
            this.D = 0L;
            this.E = 0L;
            this.c0 = false;
            this.F = 0;
            this.x = new c62(g().a, g().b, 0L, 0L);
            this.I = 0L;
            this.w = null;
            this.j.clear();
            this.M = null;
            this.N = 0;
            this.O = null;
            this.T = false;
            this.S = false;
            this.R = -1;
            this.z = null;
            this.A = 0;
            this.e.o = 0L;
            int i2 = 0;
            while (true) {
                f30[] f30VarArr = this.K;
                if (i2 >= f30VarArr.length) {
                    break;
                }
                f30 f30Var = f30VarArr[i2];
                f30Var.flush();
                this.L[i2] = f30Var.getOutput();
                i2++;
            }
            AudioTrack audioTrack = this.f3371i.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.u.pause();
            }
            if (n(this.u)) {
                h62 h62Var = this.m;
                h62Var.getClass();
                h62Var.a(this.u);
            }
            if (iya.a < 21 && !this.V) {
                this.W = 0;
            }
            a62 a62Var = this.s;
            if (a62Var != null) {
                this.t = a62Var;
                this.s = null;
            }
            s30 s30Var = this.f3371i;
            s30Var.l = 0L;
            s30Var.w = 0;
            s30Var.v = 0;
            s30Var.m = 0L;
            s30Var.C = 0L;
            s30Var.F = 0L;
            s30Var.k = false;
            s30Var.c = null;
            s30Var.f = null;
            AudioTrack audioTrack2 = this.u;
            pm1 pm1Var = this.f3370h;
            pm1Var.b();
            synchronized (d0) {
                try {
                    if (e0 == null) {
                        e0 = Executors.newSingleThreadExecutor(new gm1(2, "ExoPlayer:AudioTrackReleaseThread"));
                    }
                    f0++;
                    e0.execute(new im0(24, audioTrack2, pm1Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.u = null;
        }
        this.o.c = null;
        this.n.c = null;
    }

    public final int f(ox3 ox3Var) {
        String str = ox3Var.l;
        int i2 = ox3Var.A;
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (!iya.w(i2)) {
                hw6.u0();
                return 0;
            }
            if (i2 != 2 && (!this.c || i2 != 4)) {
                return 1;
            }
        } else if ((this.b0 || !u(this.v, ox3Var)) && this.a.a(ox3Var) == null) {
            return 0;
        }
        return 2;
    }

    public final c62 g() {
        c62 c62Var = this.w;
        if (c62Var != null) {
            return c62Var;
        }
        ArrayDeque arrayDeque = this.j;
        return !arrayDeque.isEmpty() ? (c62) arrayDeque.getLast() : this.x;
    }

    public final long h() {
        a62 a62Var = this.t;
        return a62Var.c == 0 ? this.B / ((long) a62Var.b) : this.C;
    }

    public final long i() {
        a62 a62Var = this.t;
        return a62Var.c == 0 ? this.D / ((long) a62Var.d) : this.E;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:164:0x0313  */
    /* JADX WARN: Code duplicated, block: B:169:0x0330  */
    /* JADX WARN: Code duplicated, block: B:172:0x0338  */
    /* JADX WARN: Code duplicated, block: B:174:0x034a  */
    /* JADX WARN: Code duplicated, block: B:179:0x035a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0365  */
    /* JADX WARN: Code duplicated, block: B:184:0x037e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0384  */
    /* JADX WARN: Code duplicated, block: B:188:0x0393  */
    /* JADX WARN: Code duplicated, block: B:196:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x014c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0151  */
    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX WARN: Code duplicated, block: B:83:0x015b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d  */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02e1, code lost:
    
        if (r13 == 0) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0104, code lost:
    
        if (r10.a() == 0) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18, types: [int] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j(java.nio.ByteBuffer r26, final long r27, int r29) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 974
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j62.j(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean k() {
        return m() && this.f3371i.b(i());
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0150  */
    /* JADX WARN: Code duplicated, block: B:92:? A[SYNTHETIC] */
    public final boolean l() throws AudioSink$InitializationException {
        boolean z;
        AudioTrack audioTrackA;
        ay7 ay7Var;
        pm1 pm1Var = this.f3370h;
        synchronized (pm1Var) {
            z = pm1Var.b;
        }
        if (!z) {
            return false;
        }
        try {
            a62 a62Var = this.t;
            a62Var.getClass();
            try {
                audioTrackA = a62Var.a(this.Z, this.v, this.W);
            } catch (AudioSink$InitializationException e) {
                h9c h9cVar = this.r;
                if (h9cVar != null) {
                    h9cVar.B(e);
                }
                throw e;
            }
        } catch (AudioSink$InitializationException e2) {
            a62 a62Var2 = this.t;
            if (a62Var2.f30h > 1000000) {
                a62 a62Var3 = new a62(a62Var2.a, a62Var2.b, a62Var2.c, a62Var2.d, a62Var2.e, a62Var2.f, a62Var2.g, 1000000, a62Var2.f31i);
                try {
                    try {
                        audioTrackA = a62Var3.a(this.Z, this.v, this.W);
                        this.t = a62Var3;
                    } catch (AudioSink$InitializationException e3) {
                        h9c h9cVar2 = this.r;
                        if (h9cVar2 != null) {
                            h9cVar2.B(e3);
                        }
                        throw e3;
                    }
                } catch (AudioSink$InitializationException e4) {
                    e2.addSuppressed(e4);
                    if (this.t.c == 1) {
                        throw e2;
                    }
                    this.b0 = true;
                    throw e2;
                }
            }
            if (this.t.c == 1) {
                throw e2;
            }
            this.b0 = true;
            throw e2;
        }
        this.u = audioTrackA;
        if (n(audioTrackA)) {
            AudioTrack audioTrack = this.u;
            if (this.m == null) {
                this.m = new h62(this);
            }
            h62 h62Var = this.m;
            Handler handler = h62Var.b;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new f62(handler, 0), (g62) h62Var.c);
            if (this.l != 3) {
                AudioTrack audioTrack2 = this.u;
                ox3 ox3Var = this.t.a;
                audioTrack2.setOffloadDelayPadding(ox3Var.B, ox3Var.C);
            }
        }
        int i2 = iya.a;
        if (i2 >= 31 && (ay7Var = this.q) != null) {
            v52.a(this.u, ay7Var);
        }
        this.W = this.u.getAudioSessionId();
        s30 s30Var = this.f3371i;
        AudioTrack audioTrack3 = this.u;
        a62 a62Var4 = this.t;
        boolean z2 = a62Var4.c == 2;
        int i3 = a62Var4.g;
        int i4 = a62Var4.d;
        int i5 = a62Var4.f30h;
        s30Var.c = audioTrack3;
        s30Var.d = i4;
        s30Var.e = i5;
        s30Var.f = new q30(audioTrack3, 1);
        s30Var.g = audioTrack3.getSampleRate();
        s30Var.f4089h = z2 && i2 < 23 && (i3 == 5 || i3 == 6);
        boolean zW = iya.w(i3);
        s30Var.q = zW;
        s30Var.f4090i = zW ? (((long) (i5 / i4)) * 1000000) / ((long) s30Var.g) : -9223372036854775807L;
        s30Var.s = 0L;
        s30Var.t = 0L;
        s30Var.u = 0L;
        s30Var.p = false;
        s30Var.x = C.TIME_UNSET;
        s30Var.y = C.TIME_UNSET;
        s30Var.r = 0L;
        s30Var.o = 0L;
        s30Var.j = 1.0f;
        if (m()) {
            AudioTrack audioTrack4 = this.u;
            float f = this.J;
            if (i2 >= 21) {
                audioTrack4.setVolume(f);
            } else {
                audioTrack4.setStereoVolume(f, f);
            }
        }
        this.X.getClass();
        w52 w52Var = this.Y;
        if (w52Var != null && i2 >= 23) {
            u52.a(this.u, w52Var);
        }
        this.H = true;
        return true;
    }

    public final boolean m() {
        return this.u != null;
    }

    public final void o() {
        if (this.T) {
            return;
        }
        this.T = true;
        long jI = i();
        s30 s30Var = this.f3371i;
        s30Var.z = s30Var.a();
        s30Var.x = SystemClock.elapsedRealtime() * 1000;
        s30Var.A = jI;
        this.u.stop();
        this.A = 0;
    }

    public final void p(long j) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.K.length;
        int i2 = length;
        while (i2 >= 0) {
            if (i2 > 0) {
                byteBuffer = this.L[i2 - 1];
            } else {
                byteBuffer = this.M;
                if (byteBuffer == null) {
                    byteBuffer = f30.a;
                }
            }
            if (i2 == length) {
                v(byteBuffer, j);
            } else {
                f30 f30Var = this.K[i2];
                if (i2 > this.R) {
                    f30Var.queueInput(byteBuffer);
                }
                ByteBuffer output = f30Var.getOutput();
                this.L[i2] = output;
                if (output.hasRemaining()) {
                    i2++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i2--;
            }
        }
    }

    public final void q() {
        d();
        for (f30 f30Var : this.f) {
            f30Var.reset();
        }
        for (f30 f30Var2 : this.g) {
            f30Var2.reset();
        }
        this.U = false;
        this.b0 = false;
    }

    public final void r(zt7 zt7Var, boolean z) {
        c62 c62VarG = g();
        if (zt7Var.equals(c62VarG.a) && z == c62VarG.b) {
            return;
        }
        c62 c62Var = new c62(zt7Var, z, C.TIME_UNSET, C.TIME_UNSET);
        if (m()) {
            this.w = c62Var;
        } else {
            this.x = c62Var;
        }
    }

    public final void s(zt7 zt7Var) {
        if (m()) {
            try {
                this.u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(zt7Var.a).setPitch(zt7Var.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                hw6.v0("Failed to set playback params", e);
            }
            zt7Var = new zt7(this.u.getPlaybackParams().getSpeed(), this.u.getPlaybackParams().getPitch());
            float f = zt7Var.a;
            s30 s30Var = this.f3371i;
            s30Var.j = f;
            q30 q30Var = s30Var.f;
            if (q30Var != null) {
                q30Var.a();
            }
        }
        this.y = zt7Var;
    }

    public final boolean t() {
        if (this.Z || !MimeTypes.AUDIO_RAW.equals(this.t.a.l)) {
            return false;
        }
        int i2 = this.t.a.A;
        if (!this.c) {
            return true;
        }
        int i3 = iya.a;
        return (i2 == 536870912 || i2 == 805306368 || i2 == 4) ? false : true;
    }

    public final boolean u(c20 c20Var, ox3 ox3Var) {
        int i2;
        int iK;
        int playbackOffloadSupport;
        int i3 = iya.a;
        if (i3 >= 29 && (i2 = this.l) != 0) {
            String str = ox3Var.l;
            str.getClass();
            int iA = qk6.a(str, ox3Var.f3848i);
            if (iA == 0 || (iK = iya.k(ox3Var.y)) == 0) {
                return false;
            }
            AudioFormat audioFormatE = e(ox3Var.z, iK, iA);
            AudioAttributes audioAttributes = (AudioAttributes) c20Var.a().b;
            if (i3 >= 31) {
                playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatE, audioAttributes);
            } else if (AudioManager.isOffloadedPlaybackSupported(audioFormatE, audioAttributes)) {
                playbackOffloadSupport = (i3 == 30 && iya.d.startsWith("Pixel")) ? 2 : 1;
            } else {
                playbackOffloadSupport = 0;
            }
            if (playbackOffloadSupport != 0) {
                if (playbackOffloadSupport == 1) {
                    return ((ox3Var.B != 0 || ox3Var.C != 0) && (i2 == 1)) ? false : true;
                }
                if (playbackOffloadSupport == 2) {
                    return true;
                }
                g0.e();
                return false;
            }
        }
        return false;
    }

    public final void v(ByteBuffer byteBuffer, long j) throws Exception {
        ByteBuffer byteBuffer2;
        int iWrite;
        int iWrite2;
        h9c h9cVar;
        vf3 vf3Var;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.O;
            if (byteBuffer3 != null) {
                jna.d(byteBuffer3 == byteBuffer);
            } else {
                this.O = byteBuffer;
                if (iya.a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.Q = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            int i2 = iya.a;
            if (i2 < 21) {
                long j2 = this.D;
                s30 s30Var = this.f3371i;
                int iA = s30Var.e - ((int) (j2 - (s30Var.a() * ((long) s30Var.d))));
                if (iA > 0) {
                    iWrite = this.u.write(this.P, this.Q, Math.min(iRemaining2, iA));
                    if (iWrite > 0) {
                        this.Q += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
                byteBuffer2 = byteBuffer;
            } else if (this.Z) {
                jna.h(j != C.TIME_UNSET);
                AudioTrack audioTrack = this.u;
                if (i2 >= 26) {
                    byteBuffer2 = byteBuffer;
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1, j * 1000);
                } else {
                    byteBuffer2 = byteBuffer;
                    if (this.z == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.z = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.z.putInt(1431633921);
                    }
                    if (this.A == 0) {
                        this.z.putInt(4, iRemaining2);
                        this.z.putLong(8, j * 1000);
                        this.z.position(0);
                        this.A = iRemaining2;
                    }
                    int iRemaining3 = this.z.remaining();
                    if (iRemaining3 > 0) {
                        iWrite = audioTrack.write(this.z, iRemaining3, 1);
                        if (iWrite < 0) {
                            this.A = 0;
                        } else if (iWrite < iRemaining3) {
                            iWrite = 0;
                        }
                    }
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.A = 0;
                    } else {
                        this.A -= iWrite2;
                    }
                }
                iWrite = iWrite2;
            } else {
                byteBuffer2 = byteBuffer;
                iWrite = this.u.write(byteBuffer2, iRemaining2, 1);
            }
            this.a0 = SystemClock.elapsedRealtime();
            e61 e61Var = this.o;
            if (iWrite < 0) {
                AudioSink$WriteException audioSink$WriteException = new AudioSink$WriteException(iWrite, this.t.a, ((i2 >= 24 && iWrite == -6) || iWrite == -32) && this.E > 0);
                h9c h9cVar2 = this.r;
                if (h9cVar2 != null) {
                    h9cVar2.B(audioSink$WriteException);
                }
                if (audioSink$WriteException.isRecoverable) {
                    throw audioSink$WriteException;
                }
                e61Var.u(audioSink$WriteException);
                return;
            }
            e61Var.c = null;
            if (n(this.u)) {
                if (this.E > 0) {
                    this.c0 = false;
                }
                if (this.U && (h9cVar = this.r) != null && iWrite < iRemaining2 && !this.c0 && (vf3Var = ((vb6) h9cVar.b).O0) != null) {
                    vf3Var.a.G = true;
                }
            }
            int i3 = this.t.c;
            if (i3 == 0) {
                this.D += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i3 != 0) {
                    jna.h(byteBuffer2 == this.M);
                    this.E = (((long) this.F) * ((long) this.N)) + this.E;
                }
                this.O = null;
            }
        }
    }
}
