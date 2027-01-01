package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$ConfigurationException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$InitializationException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$WriteException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ub6 extends cc6 implements mb6 {
    public final Context C0;
    public final j30 D0;
    public final i62 E0;
    public final x26 F0;
    public int G0;
    public boolean H0;
    public boolean I0;
    public b J0;
    public b K0;
    public long L0;
    public boolean M0;
    public boolean N0;
    public boolean O0;
    public int P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub6(Context context, pb6 pb6Var, Handler handler, lf3 lf3Var, i62 i62Var) {
        super(1, pb6Var, 44100.0f);
        x26 x26Var = jya.a >= 35 ? new x26() : null;
        this.C0 = context.getApplicationContext();
        this.E0 = i62Var;
        this.F0 = x26Var;
        this.P0 = -1000;
        this.D0 = new j30(handler, lf3Var, 0);
        i62Var.r = new du4(this);
    }

    @Override // defpackage.cc6
    public final n42 A(yb6 yb6Var, b bVar, b bVar2) {
        n42 n42VarB = yb6Var.b(bVar, bVar2);
        int i2 = n42VarB.e;
        if (this.E == null && o0(bVar2)) {
            i2 |= 32768;
        }
        if (u0(yb6Var, bVar2) > this.G0) {
            i2 |= 64;
        }
        int i3 = i2;
        return new n42(yb6Var.a, bVar, bVar2, i3 != 0 ? 0 : n42VarB.d, i3);
    }

    @Override // defpackage.cc6
    public final float L(float f, b[] bVarArr) {
        int iMax = -1;
        for (b bVar : bVarArr) {
            int i2 = bVar.E;
            if (i2 != -1) {
                iMax = Math.max(iMax, i2);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    @Override // defpackage.cc6
    public final ArrayList M(a23 a23Var, b bVar, boolean z) {
        ImmutableList immutableListG;
        if (bVar.n == null) {
            immutableListG = ImmutableList.of();
        } else if (this.E0.i(bVar) != 0) {
            List listE = nc6.e(MimeTypes.AUDIO_RAW, false, false);
            yb6 yb6Var = listE.isEmpty() ? null : (yb6) listE.get(0);
            if (yb6Var != null) {
                immutableListG = ImmutableList.of(yb6Var);
            } else {
                immutableListG = nc6.g(a23Var, bVar, z, false);
            }
        } else {
            immutableListG = nc6.g(a23Var, bVar, z, false);
        }
        HashMap map = nc6.a;
        ArrayList arrayList = new ArrayList(immutableListG);
        Collections.sort(arrayList, new si1(new kw3(bVar, 15), 2));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    @Override // defpackage.cc6
    public final p52 N(yb6 yb6Var, b bVar, MediaCrypto mediaCrypto, float f) {
        boolean z;
        b[] bVarArr = this.j;
        bVarArr.getClass();
        int iU0 = u0(yb6Var, bVar);
        String str = yb6Var.a;
        if (bVarArr.length != 1) {
            for (b bVar2 : bVarArr) {
                if (yb6Var.b(bVar, bVar2).d != 0) {
                    iU0 = Math.max(iU0, u0(yb6Var, bVar2));
                }
            }
        }
        this.G0 = iU0;
        int i2 = jya.a;
        if (i2 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Build.MANUFACTURER)) {
            String str2 = Build.DEVICE;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.H0 = z;
        this.I0 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = yb6Var.c;
        int i3 = this.G0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i4 = bVar.D;
        String str4 = bVar.n;
        mediaFormat.setInteger("channel-count", i4);
        int i5 = bVar.E;
        mediaFormat.setInteger("sample-rate", i5);
        iw6.V(mediaFormat, bVar.q);
        iw6.L(mediaFormat, "max-input-size", i3);
        if (i2 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f != -1.0f) {
                if (i2 == 23) {
                    String str5 = Build.MODEL;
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
            int i6 = bVar.D;
            mx3 mx3Var = new mx3();
            mx3Var.m = rk6.p(MimeTypes.AUDIO_RAW);
            mx3Var.C = i6;
            mx3Var.D = i5;
            mx3Var.E = 4;
            if (this.E0.i(new b(mx3Var)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.P0));
        }
        this.K0 = (!MimeTypes.AUDIO_RAW.equals(yb6Var.b) || MimeTypes.AUDIO_RAW.equals(str4)) ? null : bVar;
        return new p52(yb6Var, mediaFormat, bVar, null, mediaCrypto, this.F0);
    }

    @Override // defpackage.cc6
    public final void O(j42 j42Var) {
        b bVar;
        if (jya.a < 29 || (bVar = j42Var.c) == null || !Objects.equals(bVar.n, MimeTypes.AUDIO_OPUS) || !this.g0) {
            return;
        }
        ByteBuffer byteBuffer = j42Var.f3362h;
        byteBuffer.getClass();
        b bVar2 = j42Var.c;
        bVar2.getClass();
        int i2 = bVar2.G;
        if (byteBuffer.remaining() == 8) {
            this.E0.w(i2, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C.NANOS_PER_SECOND));
        }
    }

    @Override // defpackage.cc6
    public final void U(Exception exc) {
        te6.c0("MediaCodecAudioRenderer", "Audio codec error", exc);
        j30 j30Var = this.D0;
        Handler handler = j30Var.a;
        if (handler != null) {
            handler.post(new g30(j30Var, exc, 0));
        }
    }

    @Override // defpackage.cc6
    public final void V(String str, long j, long j2) {
        j30 j30Var = this.D0;
        Handler handler = j30Var.a;
        if (handler != null) {
            handler.post(new g30(j30Var, str, j, j2));
        }
    }

    @Override // defpackage.cc6
    public final void W(String str) {
        j30 j30Var = this.D0;
        Handler handler = j30Var.a;
        if (handler != null) {
            handler.post(new g30(j30Var, str, 3));
        }
    }

    @Override // defpackage.cc6
    public final n42 X(j72 j72Var) throws ExoPlaybackException {
        b bVar = (b) j72Var.c;
        bVar.getClass();
        this.J0 = bVar;
        n42 n42VarX = super.X(j72Var);
        j30 j30Var = this.D0;
        Handler handler = j30Var.a;
        if (handler != null) {
            handler.post(new g30(j30Var, bVar, n42VarX));
        }
        return n42VarX;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0102 A[Catch: AudioSink$ConfigurationException -> 0x0100, TryCatch #0 {AudioSink$ConfigurationException -> 0x0100, blocks: (B:44:0x00d7, B:47:0x00df, B:49:0x00e3, B:51:0x00ec, B:55:0x00fa, B:58:0x0102, B:62:0x0109, B:63:0x010e), top: B:67:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    @Override // defpackage.cc6
    public final void Y(b bVar, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iA;
        b bVar2 = this.K0;
        boolean z = true;
        int[] iArr = null;
        if (bVar2 != null) {
            bVar = bVar2;
        } else if (this.K != null) {
            mediaFormat.getClass();
            String str = bVar.n;
            int i2 = bVar.D;
            if (MimeTypes.AUDIO_RAW.equals(str)) {
                iA = bVar.F;
            } else if (jya.a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iA = mediaFormat.containsKey("v-bits-per-sample") ? jya.A(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iA = mediaFormat.getInteger("pcm-encoding");
            }
            mx3 mx3Var = new mx3();
            mx3Var.m = rk6.p(MimeTypes.AUDIO_RAW);
            mx3Var.E = iA;
            mx3Var.F = bVar.G;
            mx3Var.G = bVar.H;
            mx3Var.k = bVar.l;
            mx3Var.a = bVar.a;
            mx3Var.b = bVar.b;
            mx3Var.c = ImmutableList.copyOf((Collection) bVar.c);
            mx3Var.d = bVar.d;
            mx3Var.e = bVar.e;
            mx3Var.f = bVar.f;
            mx3Var.C = mediaFormat.getInteger("channel-count");
            mx3Var.D = mediaFormat.getInteger("sample-rate");
            bVar = new b(mx3Var);
            boolean z2 = this.H0;
            int i3 = bVar.D;
            if (z2 && i3 == 6 && i2 < 6) {
                iArr = new int[i2];
                for (int i4 = 0; i4 < i2; i4++) {
                    iArr[i4] = i4;
                }
            } else if (this.I0) {
                if (i3 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i3 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i3 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i3 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i3 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i5 = jya.a;
            i62 i62Var = this.E0;
            if (i5 >= 29) {
                if (this.g0) {
                    ms8 ms8Var = this.d;
                    ms8Var.getClass();
                    if (ms8Var.a != 0) {
                        ms8 ms8Var2 = this.d;
                        ms8Var2.getClass();
                        int i6 = ms8Var2.a;
                        i62Var.getClass();
                        if (i5 < 29) {
                            z = false;
                        }
                        bxb.m(z);
                        i62Var.j = i6;
                    } else {
                        i62Var.getClass();
                        if (i5 >= 29) {
                            z = false;
                        }
                        bxb.m(z);
                        i62Var.j = 0;
                    }
                } else {
                    i62Var.getClass();
                    if (i5 >= 29) {
                        z = false;
                    }
                    bxb.m(z);
                    i62Var.j = 0;
                }
            }
            i62Var.d(bVar, iArr);
        } catch (AudioSink$ConfigurationException e) {
            throw d(e, e.format, false, 5001);
        }
    }

    @Override // defpackage.cc6
    public final void Z() {
        this.E0.getClass();
    }

    @Override // defpackage.mb6
    public final void b(au7 au7Var) {
        i62 i62Var = this.E0;
        i62Var.getClass();
        i62Var.C = new au7(jya.g(au7Var.a, 0.1f, 8.0f), jya.g(au7Var.b, 0.1f, 8.0f));
        if (i62Var.y()) {
            i62Var.v();
            return;
        }
        b62 b62Var = new b62(au7Var, C.TIME_UNSET, C.TIME_UNSET);
        if (i62Var.o()) {
            i62Var.A = b62Var;
        } else {
            i62Var.B = b62Var;
        }
    }

    @Override // defpackage.cc6
    public final void b0() {
        this.E0.L = true;
    }

    @Override // defpackage.mb6
    public final boolean c() {
        boolean z = this.O0;
        this.O0 = false;
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    @Override // defpackage.cc6
    public final boolean e0(long j, long j2, rb6 rb6Var, ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, b bVar) throws ExoPlaybackException {
        int i5;
        int i6;
        byteBuffer.getClass();
        if (this.K0 != null && (i3 & 2) != 0) {
            rb6Var.getClass();
            rb6Var.n(i2);
            return true;
        }
        i62 i62Var = this.E0;
        if (z) {
            if (rb6Var != null) {
                rb6Var.n(i2);
            }
            this.x0.g += i4;
            i62Var.L = true;
            return true;
        }
        try {
            if (!i62Var.l(byteBuffer, j3, i4)) {
                return false;
            }
            if (rb6Var != null) {
                rb6Var.n(i2);
            }
            this.x0.f += i4;
            return true;
        } catch (AudioSink$InitializationException e) {
            b bVar2 = this.J0;
            boolean z3 = e.isRecoverable;
            if (this.g0) {
                ms8 ms8Var = this.d;
                ms8Var.getClass();
                if (ms8Var.a != 0) {
                    i6 = 5004;
                } else {
                    i6 = 5001;
                }
            } else {
                i6 = 5001;
            }
            throw d(e, bVar2, z3, i6);
        } catch (AudioSink$WriteException e2) {
            boolean z4 = e2.isRecoverable;
            if (this.g0) {
                ms8 ms8Var2 = this.d;
                ms8Var2.getClass();
                if (ms8Var2.a != 0) {
                    i5 = 5003;
                } else {
                    i5 = 5002;
                }
            } else {
                i5 = 5002;
            }
            throw d(e2, bVar, z4, i5);
        }
    }

    @Override // defpackage.tg0
    public final String g() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.mb6
    public final au7 getPlaybackParameters() {
        return this.E0.C;
    }

    @Override // defpackage.mb6, defpackage.nb6
    public final long getPositionUs() {
        if (this.f4197h == 2) {
            v0();
        }
        return this.L0;
    }

    @Override // defpackage.cc6
    public final void h0() throws ExoPlaybackException {
        try {
            i62 i62Var = this.E0;
            if (!i62Var.S && i62Var.o() && i62Var.f()) {
                i62Var.s();
                i62Var.S = true;
            }
        } catch (AudioSink$WriteException e) {
            throw d(e, e.format, e.isRecoverable, this.g0 ? 5003 : 5002);
        }
    }

    @Override // defpackage.tg0, defpackage.hy7
    public final void handleMessage(int i2, Object obj) {
        opb opbVar;
        x26 x26Var;
        i62 i62Var = this.E0;
        if (i2 == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (i62Var.O != fFloatValue) {
                i62Var.O = fFloatValue;
                if (i62Var.o()) {
                    i62Var.v.setVolume(i62Var.O);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 3) {
            d20 d20Var = (d20) obj;
            d20Var.getClass();
            if (i62Var.z.equals(d20Var)) {
                return;
            }
            i62Var.z = d20Var;
            if (i62Var.a0) {
                return;
            }
            o20 o20Var = i62Var.x;
            if (o20Var != null) {
                o20Var.f3775i = d20Var;
                o20Var.a(k20.b(o20Var.a, d20Var, o20Var.f3774h));
            }
            i62Var.g();
            return;
        }
        if (i2 == 6) {
            ga0 ga0Var = (ga0) obj;
            ga0Var.getClass();
            if (i62Var.Y.equals(ga0Var)) {
                return;
            }
            if (i62Var.v != null) {
                i62Var.Y.getClass();
            }
            i62Var.Y = ga0Var;
            return;
        }
        if (i2 == 12) {
            if (jya.a >= 23) {
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                if (audioDeviceInfo == null) {
                    opbVar = null;
                } else {
                    i62Var.getClass();
                    opbVar = new opb(audioDeviceInfo, 6);
                }
                i62Var.Z = opbVar;
                o20 o20Var2 = i62Var.x;
                if (o20Var2 != null) {
                    o20Var2.b(audioDeviceInfo);
                }
                AudioTrack audioTrack = i62Var.v;
                if (audioTrack != null) {
                    opb opbVar2 = i62Var.Z;
                    audioTrack.setPreferredDevice(opbVar2 != null ? (AudioDeviceInfo) opbVar2.b : null);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 16) {
            obj.getClass();
            this.P0 = ((Integer) obj).intValue();
            rb6 rb6Var = this.K;
            if (rb6Var != null && jya.a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.P0));
                rb6Var.b(bundle);
                return;
            }
            return;
        }
        if (i2 == 9) {
            obj.getClass();
            i62Var.D = ((Boolean) obj).booleanValue();
            b62 b62Var = new b62(i62Var.y() ? au7.d : i62Var.C, C.TIME_UNSET, C.TIME_UNSET);
            if (i62Var.o()) {
                i62Var.A = b62Var;
                return;
            } else {
                i62Var.B = b62Var;
                return;
            }
        }
        if (i2 != 10) {
            if (i2 == 11) {
                uf3 uf3Var = (uf3) obj;
                uf3Var.getClass();
                this.F = uf3Var;
                return;
            }
            return;
        }
        obj.getClass();
        int iIntValue = ((Integer) obj).intValue();
        if (i62Var.X != iIntValue) {
            i62Var.X = iIntValue;
            i62Var.W = iIntValue != 0;
            i62Var.g();
        }
        if (jya.a < 35 || (x26Var = this.F0) == null) {
            return;
        }
        x26Var.d(iIntValue);
    }

    @Override // defpackage.tg0
    public final boolean i() {
        if (!this.t0) {
            return false;
        }
        i62 i62Var = this.E0;
        if (i62Var.o()) {
            return i62Var.S && !i62Var.m();
        }
        return true;
    }

    @Override // defpackage.cc6, defpackage.tg0
    public final boolean k() {
        return this.E0.m() || super.k();
    }

    @Override // defpackage.cc6, defpackage.tg0
    public final void l() {
        j30 j30Var = this.D0;
        this.N0 = true;
        this.J0 = null;
        try {
            this.E0.g();
            try {
                super.l();
            } finally {
                j30Var.a(this.x0);
            }
        } catch (Throwable th) {
            try {
                super.l();
                throw th;
            } finally {
                j30Var.a(this.x0);
            }
        }
    }

    @Override // defpackage.tg0
    public final void m(boolean z, boolean z2) {
        i42 i42Var = new i42(0);
        this.x0 = i42Var;
        j30 j30Var = this.D0;
        Handler handler = j30Var.a;
        if (handler != null) {
            handler.post(new g30(j30Var, i42Var, 7));
        }
        ms8 ms8Var = this.d;
        ms8Var.getClass();
        boolean z3 = ms8Var.b;
        i62 i62Var = this.E0;
        if (z3) {
            bxb.m(i62Var.W);
            if (!i62Var.a0) {
                i62Var.a0 = true;
                i62Var.g();
            }
        } else if (i62Var.a0) {
            i62Var.a0 = false;
            i62Var.g();
        }
        zx7 zx7Var = this.f;
        zx7Var.getClass();
        i62Var.q = zx7Var;
        h5a h5aVar = this.g;
        h5aVar.getClass();
        i62Var.g.I = h5aVar;
    }

    @Override // defpackage.cc6, defpackage.tg0
    public final void n(long j, boolean z) throws ExoPlaybackException {
        super.n(j, z);
        this.E0.g();
        this.L0 = j;
        this.O0 = false;
        this.M0 = true;
    }

    @Override // defpackage.tg0
    public final void o() {
        x26 x26Var;
        m20 m20Var;
        o20 o20Var = this.E0.x;
        if (o20Var != null) {
            Context context = o20Var.a;
            if (o20Var.j) {
                o20Var.g = null;
                if (jya.a >= 23 && (m20Var = o20Var.d) != null) {
                    x20.p(context).unregisterAudioDeviceCallback(m20Var);
                }
                context.unregisterReceiver(o20Var.e);
                n20 n20Var = o20Var.f;
                if (n20Var != null) {
                    n20Var.a.unregisterContentObserver(n20Var);
                }
                o20Var.j = false;
            }
        }
        if (jya.a < 35 || (x26Var = this.F0) == null) {
            return;
        }
        x26Var.b();
    }

    @Override // defpackage.cc6
    public final boolean o0(b bVar) {
        ms8 ms8Var = this.d;
        ms8Var.getClass();
        if (ms8Var.a != 0) {
            int iT0 = t0(bVar);
            if ((iT0 & 512) != 0) {
                ms8 ms8Var2 = this.d;
                ms8Var2.getClass();
                if (ms8Var2.a == 2 || (iT0 & 1024) != 0 || (bVar.G == 0 && bVar.H == 0)) {
                    return true;
                }
            }
        }
        return this.E0.i(bVar) != 0;
    }

    @Override // defpackage.tg0
    public final void p() {
        i62 i62Var = this.E0;
        this.O0 = false;
        try {
            try {
                C();
                g0();
                ab6 ab6Var = this.E;
                if (ab6Var != null) {
                    ab6Var.O(null);
                }
                this.E = null;
                if (this.N0) {
                    this.N0 = false;
                    i62Var.u();
                }
            } catch (Throwable th) {
                ab6 ab6Var2 = this.E;
                if (ab6Var2 != null) {
                    ab6Var2.O(null);
                }
                this.E = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.N0) {
                this.N0 = false;
                i62Var.u();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cc6
    public final int p0(a23 a23Var, b bVar) {
        int iT0;
        ImmutableList immutableListG;
        boolean z;
        boolean z2;
        int iA = tg0.a(1, 0, 0, 0);
        String str = bVar.n;
        String str2 = bVar.n;
        if (!rk6.k(str)) {
            return tg0.a(0, 0, 0, 0);
        }
        int i2 = bVar.M;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        i62 i62Var = this.E0;
        if (z4) {
            if (z3) {
                List listE = nc6.e(MimeTypes.AUDIO_RAW, false, false);
                if ((listE.isEmpty() ? null : (yb6) listE.get(0)) == null) {
                    iT0 = 0;
                }
            }
            iT0 = t0(bVar);
            if (i62Var.i(bVar) != 0) {
                return tg0.a(4, 8, 32, iT0);
            }
        } else {
            iT0 = 0;
        }
        if (MimeTypes.AUDIO_RAW.equals(str2) && i62Var.i(bVar) == 0) {
            return iA;
        }
        int i4 = bVar.D;
        int i5 = bVar.E;
        mx3 mx3Var = new mx3();
        mx3Var.m = rk6.p(MimeTypes.AUDIO_RAW);
        mx3Var.C = i4;
        mx3Var.D = i5;
        mx3Var.E = 2;
        if (i62Var.i(new b(mx3Var)) == 0) {
            return iA;
        }
        if (str2 == null) {
            immutableListG = ImmutableList.of();
        } else if (i62Var.i(bVar) != 0) {
            List listE2 = nc6.e(MimeTypes.AUDIO_RAW, false, false);
            yb6 yb6Var = listE2.isEmpty() ? null : (yb6) listE2.get(0);
            if (yb6Var != null) {
                immutableListG = ImmutableList.of(yb6Var);
            } else {
                immutableListG = nc6.g(a23Var, bVar, false, false);
            }
        } else {
            immutableListG = nc6.g(a23Var, bVar, false, false);
        }
        if (immutableListG.isEmpty()) {
            return iA;
        }
        if (!z4) {
            return tg0.a(2, 0, 0, 0);
        }
        yb6 yb6Var2 = (yb6) immutableListG.get(0);
        boolean zE = yb6Var2.e(bVar);
        if (!zE) {
            int i6 = 1;
            while (true) {
                if (i6 >= immutableListG.size()) {
                    z = zE;
                    z2 = true;
                    break;
                }
                yb6 yb6Var3 = (yb6) immutableListG.get(i6);
                if (yb6Var3.e(bVar)) {
                    z2 = false;
                    yb6Var2 = yb6Var3;
                    z = true;
                    break;
                }
                i6++;
            }
        } else {
            z = zE;
            z2 = true;
            break;
        }
        int i7 = z ? 4 : 3;
        if (z && yb6Var2.f(bVar)) {
            i3 = 16;
        }
        return iT0 | (yb6Var2.g ? 64 : 0) | i7 | i3 | 32 | (z2 ? 128 : 0);
    }

    @Override // defpackage.tg0
    public final void q() {
        this.E0.r();
    }

    @Override // defpackage.tg0
    public final void r() {
        v0();
        i62 i62Var = this.E0;
        i62Var.V = false;
        if (i62Var.o()) {
            r30 r30Var = i62Var.g;
            r30Var.e();
            if (r30Var.x == C.TIME_UNSET) {
                q30 q30Var = r30Var.e;
                q30Var.getClass();
                q30Var.a();
            } else {
                r30Var.z = r30Var.b();
                if (!i62.p(i62Var.v)) {
                    return;
                }
            }
            i62Var.v.pause();
        }
    }

    public final int t0(b bVar) {
        z20 z20VarH = this.E0.h(bVar);
        if (!z20VarH.a) {
            return 0;
        }
        int i2 = z20VarH.b ? 1536 : 512;
        return z20VarH.c ? i2 | VttCssStyle.STYLE_HAS_SHADOW_WIDTH : i2;
    }

    public final int u0(yb6 yb6Var, b bVar) {
        int i2;
        if (!"OMX.google.raw.decoder".equals(yb6Var.a) || (i2 = jya.a) >= 24 || (i2 == 23 && jya.N(this.C0))) {
            return bVar.o;
        }
        return -1;
    }

    public final void v0() {
        long j;
        long jMax;
        long j2;
        i();
        i62 i62Var = this.E0;
        mna mnaVar = i62Var.b;
        if (!i62Var.o() || i62Var.M) {
            j = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(i62Var.g.a(), jya.U(i62Var.t.e, i62Var.k()));
            ArrayDeque arrayDeque = i62Var.f2993h;
            while (!arrayDeque.isEmpty() && jMin >= ((b62) arrayDeque.getFirst()).c) {
                i62Var.B = (b62) arrayDeque.remove();
            }
            b62 b62Var = i62Var.B;
            long jW = jMin - b62Var.c;
            long jY = jya.y(jW, b62Var.a.a);
            if (arrayDeque.isEmpty()) {
                wp9 wp9Var = (wp9) mnaVar.d;
                if (!wp9Var.isActive()) {
                    j = Long.MIN_VALUE;
                } else if (wp9Var.o >= 1024) {
                    long j3 = wp9Var.n;
                    up9 up9Var = wp9Var.j;
                    up9Var.getClass();
                    long j4 = j3 - ((long) ((up9Var.k * up9Var.b) * 2));
                    int i2 = wp9Var.f4512h.a;
                    int i3 = wp9Var.g.a;
                    j = Long.MIN_VALUE;
                    long j5 = wp9Var.o;
                    jW = i2 == i3 ? jya.W(jW, j4, j5, RoundingMode.DOWN) : jya.W(jW, j4 * ((long) i2), j5 * ((long) i3), RoundingMode.DOWN);
                } else {
                    j = Long.MIN_VALUE;
                    jW = (long) (((double) wp9Var.c) * jW);
                }
                b62 b62Var2 = i62Var.B;
                j2 = b62Var2.b + jW;
                b62Var2.d = jW - jY;
            } else {
                j = Long.MIN_VALUE;
                b62 b62Var3 = i62Var.B;
                j2 = b62Var3.b + jY + b62Var3.d;
            }
            long j6 = ((dl9) mnaVar.b).q;
            jMax = jya.U(i62Var.t.e, j6) + j2;
            long j7 = i62Var.g0;
            if (j6 > j7) {
                long jU = jya.U(i62Var.t.e, j6 - j7);
                i62Var.g0 = j6;
                i62Var.h0 += jU;
                if (i62Var.i0 == null) {
                    i62Var.i0 = new Handler(Looper.myLooper());
                }
                i62Var.i0.removeCallbacksAndMessages(null);
                i62Var.i0.postDelayed(new u81(i62Var, 18), 100L);
            }
        }
        if (jMax != j) {
            if (!this.M0) {
                jMax = Math.max(this.L0, jMax);
            }
            this.L0 = jMax;
            this.M0 = false;
        }
    }

    @Override // defpackage.tg0
    public final mb6 f() {
        return this;
    }
}
