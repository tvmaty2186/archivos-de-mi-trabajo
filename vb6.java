package defpackage;

import android.content.Context;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.facebook.g0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vb6 extends dc6 implements nb6 {
    public final Context E0;
    public final k30 F0;
    public final j62 G0;
    public int H0;
    public boolean I0;
    public ox3 J0;
    public long K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public vf3 O0;

    public vb6(Context context, qb6 qb6Var, Handler handler, mf3 mf3Var, j62 j62Var) {
        super(1, qb6Var, 44100.0f);
        this.E0 = context.getApplicationContext();
        this.G0 = j62Var;
        this.F0 = new k30(handler, mf3Var);
        j62Var.r = new h9c(this, 29);
    }

    public static ImmutableList m0(a23 a23Var, ox3 ox3Var, boolean z, j62 j62Var) {
        String str = ox3Var.l;
        if (str == null) {
            return ImmutableList.of();
        }
        if (j62Var.f(ox3Var) != 0) {
            List listE = oc6.e(MimeTypes.AUDIO_RAW, false, false);
            xb6 xb6Var = listE.isEmpty() ? null : (xb6) listE.get(0);
            if (xb6Var != null) {
                return ImmutableList.of(xb6Var);
            }
        }
        a23Var.getClass();
        List listE2 = oc6.e(str, z, false);
        String strB = oc6.b(ox3Var);
        if (strB == null) {
            return ImmutableList.copyOf((Collection) listE2);
        }
        List listE3 = oc6.e(strB, z, false);
        ev4 ev4VarBuilder = ImmutableList.builder();
        ev4VarBuilder.f(listE2);
        ev4VarBuilder.f(listE3);
        return ev4VarBuilder.b();
    }

    @Override // defpackage.dc6
    public final float G(float f, ox3[] ox3VarArr) {
        int iMax = -1;
        for (ox3 ox3Var : ox3VarArr) {
            int i2 = ox3Var.z;
            if (i2 != -1) {
                iMax = Math.max(iMax, i2);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // defpackage.dc6
    public final ArrayList H(a23 a23Var, ox3 ox3Var, boolean z) {
        ImmutableList immutableListM0 = m0(a23Var, ox3Var, z, this.G0);
        Pattern pattern = oc6.a;
        ArrayList arrayList = new ArrayList(immutableListM0);
        Collections.sort(arrayList, new si1(new kw3(ox3Var, 16), 3));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    @Override // defpackage.dc6
    public final ob6 I(xb6 xb6Var, ox3 ox3Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        ox3[] ox3VarArr = this.f4289h;
        ox3VarArr.getClass();
        int iL0 = l0(xb6Var, ox3Var);
        if (ox3VarArr.length != 1) {
            for (ox3 ox3Var2 : ox3VarArr) {
                if (xb6Var.b(ox3Var, ox3Var2).d != 0) {
                    iL0 = Math.max(iL0, l0(xb6Var, ox3Var2));
                }
            }
        }
        this.H0 = iL0;
        String str = xb6Var.a;
        int i2 = iya.a;
        if (i2 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(iya.c)) {
            String str2 = iya.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.I0 = z;
        String str3 = xb6Var.c;
        int i3 = this.H0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i4 = ox3Var.y;
        String str4 = ox3Var.l;
        mediaFormat.setInteger("channel-count", i4);
        int i5 = ox3Var.z;
        mediaFormat.setInteger("sample-rate", i5);
        jx6.E(mediaFormat, ox3Var.n);
        jx6.B(mediaFormat, "max-input-size", i3);
        if (i2 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f != -1.0f) {
                if (i2 == 23) {
                    String str5 = iya.d;
                    if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                        mediaFormat.setFloat("operating-rate", f);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f);
                }
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(str4)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24) {
            int i6 = ox3Var.y;
            nx3 nx3Var = new nx3();
            nx3Var.k = MimeTypes.AUDIO_RAW;
            nx3Var.x = i6;
            nx3Var.y = i5;
            nx3Var.z = 4;
            if (this.G0.f(new ox3(nx3Var)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        this.J0 = (!MimeTypes.AUDIO_RAW.equals(xb6Var.b) || MimeTypes.AUDIO_RAW.equals(str4)) ? null : ox3Var;
        return new ob6(xb6Var, mediaFormat, ox3Var, null, mediaCrypto);
    }

    @Override // defpackage.dc6
    public final void N(Exception exc) {
        hw6.X("MediaCodecAudioRenderer", "Audio codec error", exc);
        k30 k30Var = this.F0;
        Handler handler = k30Var.a;
        if (handler != null) {
            handler.post(new h30(k30Var, exc, 3));
        }
    }

    @Override // defpackage.dc6
    public final void O(String str, long j, long j2) {
        k30 k30Var = this.F0;
        Handler handler = k30Var.a;
        if (handler != null) {
            handler.post(new h30(k30Var, str, j, j2));
        }
    }

    @Override // defpackage.dc6
    public final void P(String str) {
        k30 k30Var = this.F0;
        Handler handler = k30Var.a;
        if (handler != null) {
            handler.post(new h30(k30Var, str, 0));
        }
    }

    @Override // defpackage.dc6
    public final o42 Q(b72 b72Var) throws ExoPlaybackException {
        o42 o42VarQ = super.Q(b72Var);
        ox3 ox3Var = (ox3) b72Var.c;
        k30 k30Var = this.F0;
        Handler handler = k30Var.a;
        if (handler != null) {
            handler.post(new h30(k30Var, ox3Var, o42VarQ));
        }
        return o42VarQ;
    }

    @Override // defpackage.dc6
    public final void R(ox3 ox3Var, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iO;
        ox3 ox3Var2 = this.J0;
        int[] iArr = null;
        if (ox3Var2 != null) {
            ox3Var = ox3Var2;
        } else if (this.I != null) {
            String str = ox3Var.l;
            int i2 = ox3Var.y;
            if (MimeTypes.AUDIO_RAW.equals(str)) {
                iO = ox3Var.A;
            } else if (iya.a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iO = mediaFormat.containsKey("v-bits-per-sample") ? iya.o(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iO = mediaFormat.getInteger("pcm-encoding");
            }
            nx3 nx3Var = new nx3();
            nx3Var.k = MimeTypes.AUDIO_RAW;
            nx3Var.z = iO;
            nx3Var.A = ox3Var.B;
            nx3Var.B = ox3Var.C;
            nx3Var.x = mediaFormat.getInteger("channel-count");
            nx3Var.y = mediaFormat.getInteger("sample-rate");
            ox3Var = new ox3(nx3Var);
            if (this.I0 && ox3Var.y == 6 && i2 < 6) {
                iArr = new int[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    iArr[i3] = i3;
                }
            }
        }
        try {
            this.G0.b(ox3Var, iArr);
        } catch (AudioSink$ConfigurationException e) {
            throw c(e, e.format, false, 5001);
        }
    }

    @Override // defpackage.dc6
    public final void S() {
        this.G0.getClass();
    }

    @Override // defpackage.dc6
    public final void U() {
        this.G0.G = true;
    }

    @Override // defpackage.dc6
    public final void V(k42 k42Var) {
        if (!this.L0 || k42Var.e(Integer.MIN_VALUE)) {
            return;
        }
        if (Math.abs(k42Var.f - this.K0) > 500000) {
            this.K0 = k42Var.f;
        }
        this.L0 = false;
    }

    @Override // defpackage.dc6
    public final boolean X(long j, long j2, sb6 sb6Var, ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, ox3 ox3Var) throws ExoPlaybackException {
        byteBuffer.getClass();
        if (this.J0 != null && (i3 & 2) != 0) {
            sb6Var.getClass();
            sb6Var.A(i2, false);
            return true;
        }
        j62 j62Var = this.G0;
        if (z) {
            if (sb6Var != null) {
                sb6Var.A(i2, false);
            }
            this.z0.g += i4;
            j62Var.G = true;
            return true;
        }
        try {
            if (!j62Var.j(byteBuffer, j3, i4)) {
                return false;
            }
            if (sb6Var != null) {
                sb6Var.A(i2, false);
            }
            this.z0.f += i4;
            return true;
        } catch (AudioSink$InitializationException e) {
            throw c(e, e.format, e.isRecoverable, 5001);
        } catch (AudioSink$WriteException e2) {
            throw c(e2, ox3Var, e2.isRecoverable, 5002);
        }
    }

    @Override // defpackage.nb6
    public final void a(zt7 zt7Var) {
        j62 j62Var = this.G0;
        j62Var.getClass();
        zt7 zt7Var2 = new zt7(iya.g(zt7Var.a, 0.1f, 8.0f), iya.g(zt7Var.b, 0.1f, 8.0f));
        if (!j62Var.k || iya.a < 23) {
            j62Var.r(zt7Var2, j62Var.g().b);
        } else {
            j62Var.s(zt7Var2);
        }
    }

    @Override // defpackage.dc6
    public final void a0() throws ExoPlaybackException {
        try {
            j62 j62Var = this.G0;
            if (!j62Var.S && j62Var.m() && j62Var.c()) {
                j62Var.o();
                j62Var.S = true;
            }
        } catch (AudioSink$WriteException e) {
            throw c(e, e.format, e.isRecoverable, 5002);
        }
    }

    @Override // defpackage.ug0
    public final String e() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.dc6, defpackage.ug0
    public final boolean g() {
        if (!this.v0) {
            return false;
        }
        j62 j62Var = this.G0;
        if (j62Var.m()) {
            return j62Var.S && !j62Var.k();
        }
        return true;
    }

    @Override // defpackage.dc6
    public final boolean g0(ox3 ox3Var) {
        return this.G0.f(ox3Var) != 0;
    }

    @Override // defpackage.nb6
    /* JADX INFO: renamed from: getPlaybackParameters */
    public final zt7 mo825getPlaybackParameters() {
        j62 j62Var = this.G0;
        return j62Var.k ? j62Var.y : j62Var.g().a;
    }

    @Override // defpackage.nb6
    public final long getPositionUs() {
        if (this.f == 2) {
            n0();
        }
        return this.K0;
    }

    @Override // defpackage.dc6, defpackage.ug0
    public final boolean h() {
        return this.G0.k() || super.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if ((r5.isEmpty() ? null : (defpackage.xb6) r5.get(0)) != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int h0(defpackage.a23 r13, defpackage.ox3 r14) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb6.h0(a23, ox3):int");
    }

    @Override // defpackage.ug0, defpackage.iy7
    public final void handleMessage(int i2, Object obj) {
        j62 j62Var = this.G0;
        if (i2 == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            if (j62Var.J != fFloatValue) {
                j62Var.J = fFloatValue;
                if (j62Var.m()) {
                    int i3 = iya.a;
                    AudioTrack audioTrack = j62Var.u;
                    float f = j62Var.J;
                    if (i3 >= 21) {
                        audioTrack.setVolume(f);
                        return;
                    } else {
                        audioTrack.setStereoVolume(f, f);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 == 3) {
            c20 c20Var = (c20) obj;
            if (j62Var.v.equals(c20Var)) {
                return;
            }
            j62Var.v = c20Var;
            if (j62Var.Z) {
                return;
            }
            j62Var.d();
            return;
        }
        if (i2 == 6) {
            ha0 ha0Var = (ha0) obj;
            if (j62Var.X.equals(ha0Var)) {
                return;
            }
            ha0Var.getClass();
            if (j62Var.u != null) {
                j62Var.X.getClass();
            }
            j62Var.X = ha0Var;
            return;
        }
        switch (i2) {
            case 9:
                j62Var.r(j62Var.g().a, ((Boolean) obj).booleanValue());
                break;
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                if (j62Var.W != iIntValue) {
                    j62Var.W = iIntValue;
                    j62Var.V = iIntValue != 0;
                    j62Var.d();
                }
                break;
            case 11:
                this.O0 = (vf3) obj;
                break;
            case 12:
                if (iya.a >= 23) {
                    tb6.a(j62Var, obj);
                }
                break;
        }
    }

    @Override // defpackage.dc6, defpackage.ug0
    public final void i() {
        k30 k30Var = this.F0;
        this.N0 = true;
        try {
            this.G0.d();
            try {
                super.i();
            } finally {
                k30Var.a(this.z0);
            }
        } catch (Throwable th) {
            try {
                super.i();
                throw th;
            } finally {
                k30Var.a(this.z0);
            }
        }
    }

    @Override // defpackage.ug0
    public final void j(boolean z, boolean z2) {
        i42 i42Var = new i42(1);
        this.z0 = i42Var;
        k30 k30Var = this.F0;
        Handler handler = k30Var.a;
        if (handler != null) {
            handler.post(new h30(k30Var, i42Var, 5));
        }
        ns8 ns8Var = this.c;
        ns8Var.getClass();
        boolean z3 = ns8Var.a;
        j62 j62Var = this.G0;
        if (z3) {
            j62Var.getClass();
            jna.h(iya.a >= 21);
            jna.h(j62Var.V);
            if (!j62Var.Z) {
                j62Var.Z = true;
                j62Var.d();
            }
        } else if (j62Var.Z) {
            j62Var.Z = false;
            j62Var.d();
        }
        ay7 ay7Var = this.e;
        ay7Var.getClass();
        j62Var.q = ay7Var;
    }

    @Override // defpackage.dc6, defpackage.ug0
    public final void k(long j, boolean z) throws ExoPlaybackException {
        super.k(j, z);
        this.G0.d();
        this.K0 = j;
        this.L0 = true;
        this.M0 = true;
    }

    @Override // defpackage.ug0
    public final void l() {
        j62 j62Var = this.G0;
        try {
            try {
                z();
                Z();
                gz6 gz6Var = this.C;
                if (gz6Var != null) {
                    gz6Var.O(null);
                }
                this.C = null;
                if (this.N0) {
                    this.N0 = false;
                    j62Var.q();
                }
            } catch (Throwable th) {
                gz6 gz6Var2 = this.C;
                if (gz6Var2 != null) {
                    gz6Var2.O(null);
                }
                this.C = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.N0) {
                this.N0 = false;
                j62Var.q();
            }
            throw th2;
        }
    }

    public final int l0(xb6 xb6Var, ox3 ox3Var) {
        int i2;
        if (!"OMX.google.raw.decoder".equals(xb6Var.a) || (i2 = iya.a) >= 24 || (i2 == 23 && iya.x(this.E0))) {
            return ox3Var.m;
        }
        return -1;
    }

    @Override // defpackage.ug0
    public final void m() {
        j62 j62Var = this.G0;
        j62Var.U = true;
        if (j62Var.m()) {
            q30 q30Var = j62Var.f3371i.f;
            q30Var.getClass();
            q30Var.a();
            j62Var.u.play();
        }
    }

    @Override // defpackage.ug0
    public final void n() {
        n0();
        j62 j62Var = this.G0;
        j62Var.U = false;
        if (j62Var.m()) {
            s30 s30Var = j62Var.f3371i;
            s30Var.l = 0L;
            s30Var.w = 0;
            s30Var.v = 0;
            s30Var.m = 0L;
            s30Var.C = 0L;
            s30Var.F = 0L;
            s30Var.k = false;
            if (s30Var.x == C.TIME_UNSET) {
                q30 q30Var = s30Var.f;
                q30Var.getClass();
                q30Var.a();
                j62Var.u.pause();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x0140  */
    /* JADX WARN: Code duplicated, block: B:73:0x0147  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0155  */
    /* JADX WARN: Code duplicated, block: B:78:0x0162  */
    /* JADX WARN: Code duplicated, block: B:79:0x0165  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x018a  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c3 A[Catch: Exception -> 0x01c9, TRY_LEAVE, TryCatch #0 {Exception -> 0x01c9, blocks: (B:92:0x019e, B:94:0x01c3), top: B:168:0x019e }] */
    public final void n0() {
        long j;
        long jMax;
        j62 j62Var;
        long j2;
        long jA;
        long jN;
        long jD;
        k30 k30Var;
        Handler handler;
        long j3;
        boolean timestamp;
        long j4;
        Method method;
        long jMax2;
        long j5;
        long j6;
        boolean zG = g();
        j62 j62Var2 = this.G0;
        mna mnaVar = j62Var2.b;
        if (!j62Var2.m() || j62Var2.H) {
            j = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            s30 s30Var = j62Var2.f3371i;
            j62 j62Var3 = (j62) s30Var.a.b;
            AudioTrack audioTrack = s30Var.c;
            audioTrack.getClass();
            j = Long.MIN_VALUE;
            if (audioTrack.getPlayState() == 3) {
                long[] jArr = s30Var.b;
                j2 = 1000;
                long jA2 = (s30Var.a() * 1000000) / ((long) s30Var.g);
                if (jA2 == 0) {
                    j62Var = j62Var3;
                } else {
                    long jNanoTime = System.nanoTime() / 1000;
                    j62Var = j62Var3;
                    if (jNanoTime - s30Var.m >= 30000) {
                        int i2 = s30Var.v;
                        jArr[i2] = jA2 - jNanoTime;
                        s30Var.v = (i2 + 1) % 10;
                        int i3 = s30Var.w;
                        if (i3 < 10) {
                            s30Var.w = i3 + 1;
                        }
                        s30Var.m = jNanoTime;
                        s30Var.l = 0L;
                        int i4 = 0;
                        while (true) {
                            int i5 = s30Var.w;
                            if (i4 >= i5) {
                                break;
                            }
                            s30Var.l = (jArr[i4] / ((long) i5)) + s30Var.l;
                            i4++;
                        }
                    }
                    if (!s30Var.f4089h) {
                        q30 q30Var = s30Var.f;
                        q30Var.getClass();
                        o30 o30Var = (o30) q30Var.g;
                        if (o30Var != null) {
                            AudioTimestamp audioTimestamp = o30Var.b;
                            j3 = 500000;
                            if (jNanoTime - q30Var.e >= q30Var.d) {
                                q30Var.e = jNanoTime;
                                timestamp = o30Var.a.getTimestamp(audioTimestamp);
                                if (timestamp) {
                                    long j7 = audioTimestamp.framePosition;
                                    if (o30Var.d > j7) {
                                        o30Var.c++;
                                    }
                                    o30Var.d = j7;
                                    o30Var.e = j7 + (o30Var.c << 32);
                                }
                                int i6 = q30Var.b;
                                if (i6 != 0) {
                                    if (i6 != 1) {
                                        if (i6 != 2) {
                                            if (i6 != 3) {
                                                if (i6 != 4) {
                                                    g0.e();
                                                    return;
                                                }
                                            } else if (timestamp) {
                                                q30Var.a();
                                            }
                                        } else if (!timestamp) {
                                            q30Var.a();
                                        }
                                    } else if (!timestamp) {
                                        q30Var.a();
                                    } else if (o30Var.e > q30Var.f) {
                                        q30Var.b(2);
                                    }
                                } else if (timestamp) {
                                    if (audioTimestamp.nanoTime / 1000 >= q30Var.c) {
                                        q30Var.f = o30Var.e;
                                        q30Var.b(1);
                                    }
                                } else if (jNanoTime - q30Var.c > 500000) {
                                    q30Var.b(3);
                                }
                            }
                            if (timestamp) {
                                if (o30Var != null) {
                                    j5 = o30Var.b.nanoTime / 1000;
                                } else {
                                    j5 = C.TIME_UNSET;
                                }
                                if (o30Var != null) {
                                    j6 = o30Var.e;
                                } else {
                                    j6 = -1;
                                }
                                if (Math.abs(j5 - jNanoTime) > 5000000) {
                                    j62Var.h();
                                    j62Var.i();
                                    hw6.u0();
                                    q30Var.b(4);
                                    j4 = 5000000;
                                } else {
                                    j4 = 5000000;
                                    if (Math.abs(((j6 * 1000000) / ((long) s30Var.g)) - jA2) > 5000000) {
                                        j62Var.h();
                                        j62Var.i();
                                        hw6.u0();
                                        q30Var.b(4);
                                    } else if (q30Var.b == 4) {
                                        q30Var.a();
                                    }
                                }
                            } else {
                                j4 = 5000000;
                            }
                            if (s30Var.q && (method = s30Var.n) != null && jNanoTime - s30Var.r >= j3) {
                                try {
                                    AudioTrack audioTrack2 = s30Var.c;
                                    audioTrack2.getClass();
                                    Integer num = (Integer) method.invoke(audioTrack2, null);
                                    int i7 = iya.a;
                                    long jIntValue = (((long) num.intValue()) * 1000) - s30Var.f4090i;
                                    s30Var.o = jIntValue;
                                    jMax2 = Math.max(jIntValue, 0L);
                                    s30Var.o = jMax2;
                                    if (jMax2 > j4) {
                                        hw6.u0();
                                        s30Var.o = 0L;
                                    }
                                } catch (Exception unused) {
                                    s30Var.n = null;
                                }
                                s30Var.r = jNanoTime;
                            }
                        } else {
                            j3 = 500000;
                        }
                        timestamp = false;
                        if (timestamp) {
                            if (o30Var != null) {
                                j5 = o30Var.b.nanoTime / 1000;
                            } else {
                                j5 = C.TIME_UNSET;
                            }
                            if (o30Var != null) {
                                j6 = o30Var.e;
                            } else {
                                j6 = -1;
                            }
                            if (Math.abs(j5 - jNanoTime) > 5000000) {
                                j62Var.h();
                                j62Var.i();
                                hw6.u0();
                                q30Var.b(4);
                                j4 = 5000000;
                            } else {
                                j4 = 5000000;
                                if (Math.abs(((j6 * 1000000) / ((long) s30Var.g)) - jA2) > 5000000) {
                                    j62Var.h();
                                    j62Var.i();
                                    hw6.u0();
                                    q30Var.b(4);
                                } else if (q30Var.b == 4) {
                                    q30Var.a();
                                }
                            }
                        } else {
                            j4 = 5000000;
                        }
                        if (s30Var.q) {
                            AudioTrack audioTrack3 = s30Var.c;
                            audioTrack3.getClass();
                            Integer num2 = (Integer) method.invoke(audioTrack3, null);
                            int i8 = iya.a;
                            long jIntValue2 = (((long) num2.intValue()) * 1000) - s30Var.f4090i;
                            s30Var.o = jIntValue2;
                            jMax2 = Math.max(jIntValue2, 0L);
                            s30Var.o = jMax2;
                            if (jMax2 > j4) {
                                hw6.u0();
                                s30Var.o = 0L;
                            }
                            s30Var.r = jNanoTime;
                        }
                    }
                }
            } else {
                j62Var = j62Var3;
                j2 = 1000;
            }
            long jNanoTime2 = System.nanoTime() / j2;
            q30 q30Var2 = s30Var.f;
            q30Var2.getClass();
            boolean z = q30Var2.b == 2;
            if (z) {
                o30 o30Var2 = (o30) q30Var2.g;
                jA = iya.n(jNanoTime2 - (o30Var2 != null ? o30Var2.b.nanoTime / j2 : C.TIME_UNSET), s30Var.j) + (((o30Var2 != null ? o30Var2.e : -1L) * 1000000) / ((long) s30Var.g));
            } else {
                jA = s30Var.w == 0 ? (s30Var.a() * 1000000) / ((long) s30Var.g) : s30Var.l + jNanoTime2;
                if (!zG) {
                    jA = Math.max(0L, jA - s30Var.o);
                }
            }
            if (s30Var.D != z) {
                s30Var.F = s30Var.C;
                s30Var.E = s30Var.B;
            }
            long j8 = jNanoTime2 - s30Var.F;
            if (j8 < 1000000) {
                long jN2 = iya.n(j8, s30Var.j) + s30Var.E;
                long j9 = (j8 * j2) / 1000000;
                jA = (((j2 - j9) * jN2) + (jA * j9)) / j2;
            }
            if (!s30Var.k) {
                long j10 = s30Var.B;
                if (jA > j10) {
                    s30Var.k = true;
                    long jG = iya.G(jA - j10);
                    float f = s30Var.j;
                    if (f != 1.0f) {
                        jG = Math.round(jG / ((double) f));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - iya.G(jG);
                    h9c h9cVar = j62Var.r;
                    if (h9cVar != null && (handler = (k30Var = ((vb6) h9cVar.b).F0).a) != null) {
                        handler.post(new h30(k30Var, jCurrentTimeMillis));
                    }
                }
            }
            s30Var.C = jNanoTime2;
            s30Var.B = jA;
            s30Var.D = z;
            long jMin = Math.min(jA, (j62Var2.i() * 1000000) / ((long) j62Var2.t.e));
            ArrayDeque arrayDeque = j62Var2.j;
            while (!arrayDeque.isEmpty() && jMin >= ((c62) arrayDeque.getFirst()).d) {
                j62Var2.x = (c62) arrayDeque.remove();
            }
            c62 c62Var = j62Var2.x;
            long j11 = jMin - c62Var.d;
            if (c62Var.a.equals(zt7.d)) {
                jN = j62Var2.x.c + j11;
            } else if (arrayDeque.isEmpty()) {
                xp9 xp9Var = (xp9) mnaVar.d;
                if (xp9Var.o >= 1024) {
                    long j12 = xp9Var.n;
                    vp9 vp9Var = xp9Var.j;
                    vp9Var.getClass();
                    long j13 = j12 - ((long) ((vp9Var.k * vp9Var.b) * 2));
                    int i9 = xp9Var.f4578h.a;
                    int i10 = xp9Var.g.a;
                    long j14 = xp9Var.o;
                    jD = i9 == i10 ? iya.D(j11, j13, j14) : iya.D(j11, j13 * ((long) i9), j14 * ((long) i10));
                } else {
                    jD = (long) (((double) xp9Var.c) * j11);
                }
                jN = jD + j62Var2.x.c;
            } else {
                c62 c62Var2 = (c62) arrayDeque.getFirst();
                jN = c62Var2.c - iya.n(c62Var2.d - jMin, j62Var2.x.a.a);
            }
            jMax = ((((el9) mnaVar.b).t * 1000000) / ((long) j62Var2.t.e)) + jN;
        }
        if (jMax != j) {
            if (!this.M0) {
                jMax = Math.max(this.K0, jMax);
            }
            this.K0 = jMax;
            this.M0 = false;
        }
    }

    @Override // defpackage.dc6
    public final o42 x(xb6 xb6Var, ox3 ox3Var, ox3 ox3Var2) {
        o42 o42VarB = xb6Var.b(ox3Var, ox3Var2);
        int i2 = o42VarB.e;
        if (l0(xb6Var, ox3Var2) > this.H0) {
            i2 |= 64;
        }
        int i3 = i2;
        return new o42(xb6Var.a, ox3Var, ox3Var2, i3 != 0 ? 0 : o42VarB.d, i3);
    }

    @Override // defpackage.ug0
    public final nb6 d() {
        return this;
    }
}
