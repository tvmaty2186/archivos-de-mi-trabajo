package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ge6 implements dk {
    public boolean A;
    public final Context a;
    public final ha2 b;
    public final PlaybackSession c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2854i;
    public PlaybackMetrics.Builder j;
    public int k;
    public PlaybackException n;
    public ee6 o;
    public ee6 p;
    public ee6 q;
    public ox3 r;
    public ox3 s;
    public ox3 t;
    public boolean u;
    public int v;
    public boolean w;
    public int x;
    public int y;
    public int z;
    public final jda e = new jda();
    public final hda f = new hda();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f2853h = new HashMap();
    public final HashMap g = new HashMap();
    public final long d = SystemClock.elapsedRealtime();
    public int l = 0;
    public int m = 0;

    public ge6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.c = playbackSession;
        ha2 ha2Var = new ha2();
        this.b = ha2Var;
        ha2Var.d = this;
    }

    public final boolean a(ee6 ee6Var) {
        String str;
        if (ee6Var == null) {
            return false;
        }
        String str2 = (String) ee6Var.c;
        ha2 ha2Var = this.b;
        synchronized (ha2Var) {
            str = ha2Var.f;
        }
        return str2.equals(str);
    }

    public final void b() {
        PlaybackMetrics.Builder builder = this.j;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.z);
            this.j.setVideoFramesDropped(this.x);
            this.j.setVideoFramesPlayed(this.y);
            Long l = (Long) this.g.get(this.f2854i);
            this.j.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.f2853h.get(this.f2854i);
            this.j.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.j.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.c.reportPlaybackMetrics(this.j.build());
        }
        this.j = null;
        this.f2854i = null;
        this.z = 0;
        this.x = 0;
        this.y = 0;
        this.r = null;
        this.s = null;
        this.t = null;
        this.A = false;
    }

    public final void c(kda kdaVar, ye6 ye6Var) {
        int iB;
        PlaybackMetrics.Builder builder = this.j;
        if (ye6Var == null || (iB = kdaVar.b(ye6Var.a)) == -1) {
            return;
        }
        hda hdaVar = this.f;
        int i2 = 0;
        kdaVar.f(iB, hdaVar, false);
        int i3 = hdaVar.c;
        jda jdaVar = this.e;
        kdaVar.n(i3, jdaVar);
        od6 od6Var = jdaVar.c.b;
        if (od6Var != null) {
            int iU = iya.u(od6Var.a, od6Var.b);
            if (iU == 0) {
                i2 = 3;
            } else if (iU != 1) {
                i2 = iU != 2 ? 1 : 4;
            } else {
                i2 = 5;
            }
        }
        builder.setStreamType(i2);
        if (jdaVar.m != C.TIME_UNSET && !jdaVar.k && !jdaVar.f3400h && !jdaVar.a()) {
            builder.setMediaDurationMillis(iya.G(jdaVar.m));
        }
        builder.setPlaybackType(jdaVar.a() ? 2 : 1);
        this.A = true;
    }

    /* JADX WARN: Code duplicated, block: B:344:0x059d A[PHI: r7
      0x059d: PHI (r7v24 int) = (r7v23 int), (r7v22 int), (r7v22 int) binds: [B:351:0x05b1, B:334:0x0582, B:335:0x0584] A[DONT_GENERATE, DONT_INLINE]] */
    public final void d(tu7 tu7Var, pz pzVar) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vz vzVar;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ge6 ge6Var;
        ox3 ox3Var;
        DrmInitData drmInitData;
        int i16;
        if (((zp3) pzVar.a).a.size() == 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            boolean z2 = true;
            if (i17 >= ((zp3) pzVar.a).a.size()) {
                break;
            }
            int iA = ((zp3) pzVar.a).a(i17);
            bk bkVar = (bk) ((SparseArray) pzVar.b).get(iA);
            bkVar.getClass();
            ha2 ha2Var = this.b;
            if (iA == 0) {
                synchronized (ha2Var) {
                    try {
                        ha2Var.d.getClass();
                        kda kdaVar = ha2Var.e;
                        ha2Var.e = bkVar.b;
                        Iterator it = ha2Var.c.values().iterator();
                        while (it.hasNext()) {
                            fa2 fa2Var = (fa2) it.next();
                            if (!fa2Var.b(kdaVar, ha2Var.e) || fa2Var.a(bkVar)) {
                                it.remove();
                                if (fa2Var.e) {
                                    if (fa2Var.a.equals(ha2Var.f)) {
                                        ha2Var.f = null;
                                    }
                                    ha2Var.d.f(bkVar, fa2Var.a);
                                }
                            }
                        }
                        ha2Var.c(bkVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iA == 11) {
                int i18 = this.k;
                synchronized (ha2Var) {
                    try {
                        ha2Var.d.getClass();
                        if (i18 != 0) {
                            z2 = false;
                        }
                        Iterator it2 = ha2Var.c.values().iterator();
                        while (it2.hasNext()) {
                            fa2 fa2Var2 = (fa2) it2.next();
                            if (fa2Var2.a(bkVar)) {
                                it2.remove();
                                if (fa2Var2.e) {
                                    boolean zEquals = fa2Var2.a.equals(ha2Var.f);
                                    if (z2 && zEquals) {
                                        boolean z3 = fa2Var2.f;
                                    }
                                    if (zEquals) {
                                        ha2Var.f = null;
                                    }
                                    ha2Var.d.f(bkVar, fa2Var2.a);
                                }
                            }
                        }
                        ha2Var.c(bkVar);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                ha2Var.d(bkVar);
            }
            i17++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (pzVar.S(0)) {
            bk bkVar2 = (bk) ((SparseArray) pzVar.b).get(0);
            bkVar2.getClass();
            if (this.j != null) {
                c(bkVar2.b, bkVar2.d);
            }
        }
        if (pzVar.S(2) && this.j != null) {
            cva it3 = ((sf3) tu7Var).n().a.iterator();
            loop3: while (true) {
                if (!it3.hasNext()) {
                    drmInitData = null;
                    break;
                }
                xha xhaVar = (xha) it3.next();
                for (int i19 = 0; i19 < xhaVar.a; i19++) {
                    if (xhaVar.e[i19] && (drmInitData = xhaVar.b.d[i19].o) != null) {
                        break loop3;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builder = this.j;
                int i20 = iya.a;
                int i21 = 0;
                while (true) {
                    if (i21 >= drmInitData.schemeDataCount) {
                        i16 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.get(i21).uuid;
                    if (uuid.equals(gw0.c)) {
                        i16 = 3;
                        break;
                    } else if (uuid.equals(gw0.d)) {
                        i16 = 2;
                        break;
                    } else {
                        if (uuid.equals(gw0.b)) {
                            i16 = 6;
                            break;
                        }
                        i21++;
                    }
                }
                builder.setDrmType(i16);
            }
        }
        if (pzVar.S(TTAdConstant.IMAGE_MODE_1011)) {
            this.z++;
        }
        PlaybackException playbackException = this.n;
        if (playbackException == null) {
            i12 = 2;
            i7 = 13;
            i3 = 6;
            i4 = 8;
            i5 = 7;
            i6 = 9;
            i11 = 1;
        } else {
            Context context = this.a;
            boolean z4 = this.v == 4;
            if (playbackException.errorCode == 1001) {
                vzVar = new vz(20, 0, 5);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    z = exoPlaybackException.type == 1;
                    i2 = exoPlaybackException.rendererFormatSupport;
                } else {
                    i2 = 0;
                    z = false;
                }
                Throwable cause = playbackException.getCause();
                cause.getClass();
                int i22 = 27;
                if (!(cause instanceof IOException)) {
                    int i23 = 24;
                    i3 = 6;
                    i4 = 8;
                    i5 = 7;
                    i6 = 9;
                    if (z && (i2 == 0 || i2 == 1)) {
                        vzVar = new vz(35, 0, 5);
                    } else if (z && i2 == 3) {
                        vzVar = new vz(15, 0, 5);
                    } else if (z && i2 == 2) {
                        vzVar = new vz(23, 0, 5);
                    } else if (cause instanceof MediaCodecRenderer$DecoderInitializationException) {
                        i7 = 13;
                        vzVar = new vz(13, iya.m(((MediaCodecRenderer$DecoderInitializationException) cause).diagnosticInfo), 5);
                    } else {
                        i7 = 13;
                        if (cause instanceof MediaCodecDecoderException) {
                            vzVar = new vz(14, iya.m(((MediaCodecDecoderException) cause).diagnosticInfo), 5);
                        } else if (cause instanceof OutOfMemoryError) {
                            vzVar = new vz(14, 0, 5);
                        } else if (cause instanceof AudioSink$InitializationException) {
                            vzVar = new vz(17, ((AudioSink$InitializationException) cause).audioTrackState, 5);
                        } else if (cause instanceof AudioSink$WriteException) {
                            vzVar = new vz(18, ((AudioSink$WriteException) cause).errorCode, 5);
                        } else if (iya.a < 16 || !(cause instanceof MediaCodec.CryptoException)) {
                            vzVar = new vz(22, 0, 5);
                        } else {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (iya.l(errorCode)) {
                                case 6002:
                                    break;
                                case 6003:
                                    i23 = 28;
                                    break;
                                case 6004:
                                    i23 = 25;
                                    break;
                                case 6005:
                                    i23 = 26;
                                    break;
                                default:
                                    i23 = 27;
                                    break;
                            }
                            vzVar = new vz(i23, errorCode, 5);
                        }
                    }
                    i7 = 13;
                } else if (cause instanceof HttpDataSource$InvalidResponseCodeException) {
                    vzVar = new vz(5, ((HttpDataSource$InvalidResponseCodeException) cause).responseCode, 5);
                } else {
                    if ((cause instanceof HttpDataSource$InvalidContentTypeException) || (cause instanceof ParserException)) {
                        i8 = 9;
                        i9 = 7;
                        i10 = 8;
                        i3 = 6;
                        vzVar = new vz(z4 ? 10 : 11, 0, 5);
                    } else {
                        boolean z5 = cause instanceof HttpDataSource$HttpDataSourceException;
                        if (z5 || (cause instanceof UdpDataSource$UdpDataSourceException)) {
                            i8 = 9;
                            if (b17.b(context).c() == 1) {
                                vzVar = new vz(3, 0, 5);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    i3 = 6;
                                    vzVar = new vz(6, 0, 5);
                                    i6 = 9;
                                    i7 = 13;
                                    i4 = 8;
                                    i5 = 7;
                                } else {
                                    i3 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        i9 = 7;
                                        vzVar = new vz(7, 0, 5);
                                    } else {
                                        i9 = 7;
                                        if (z5 && ((HttpDataSource$HttpDataSourceException) cause).type == 1) {
                                            vzVar = new vz(4, 0, 5);
                                        } else {
                                            i10 = 8;
                                            vzVar = new vz(8, 0, 5);
                                        }
                                    }
                                    i6 = 9;
                                    i5 = i9;
                                    i7 = 13;
                                    i4 = 8;
                                }
                            }
                        } else if (playbackException.errorCode == 1002) {
                            vzVar = new vz(21, 0, 5);
                        } else if (cause instanceof DrmSession$DrmSessionException) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            int i24 = iya.a;
                            if (i24 >= 21 && (cause3 instanceof MediaDrm.MediaDrmStateException)) {
                                int iM = iya.m(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (iya.l(iM)) {
                                    case 6002:
                                        i22 = 24;
                                        break;
                                    case 6003:
                                        i22 = 28;
                                        break;
                                    case 6004:
                                        i22 = 25;
                                        break;
                                    case 6005:
                                        i22 = 26;
                                        break;
                                }
                                vzVar = new vz(i22, iM, 5);
                            } else if (i24 >= 23 && (cause3 instanceof MediaDrmResetException)) {
                                vzVar = new vz(27, 0, 5);
                            } else if (i24 >= 18 && (cause3 instanceof NotProvisionedException)) {
                                vzVar = new vz(24, 0, 5);
                            } else if (i24 >= 18 && (cause3 instanceof DeniedByServerException)) {
                                vzVar = new vz(29, 0, 5);
                            } else if (cause3 instanceof UnsupportedDrmException) {
                                vzVar = new vz(23, 0, 5);
                            } else {
                                vzVar = cause3 instanceof DefaultDrmSessionManager$MissingSchemeDataException ? new vz(28, 0, 5) : new vz(30, 0, 5);
                            }
                        } else if ((cause instanceof FileDataSource$FileDataSourceException) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            vzVar = (iya.a >= 21 && (cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new vz(32, 0, 5) : new vz(31, 0, 5);
                        } else {
                            i8 = 9;
                            vzVar = new vz(9, 0, 5);
                        }
                        i6 = i8;
                        i7 = 13;
                        i3 = 6;
                        i4 = 8;
                        i5 = 7;
                    }
                    i6 = i8;
                    i5 = i9;
                    i4 = i10;
                    i7 = 13;
                }
                this.c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.d).setErrorCode(vzVar.b).setSubErrorCode(vzVar.c).setException(playbackException).build());
                i11 = 1;
                this.A = true;
                this.n = null;
                i12 = 2;
            }
            i7 = 13;
            i3 = 6;
            i4 = 8;
            i5 = 7;
            i6 = 9;
            this.c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.d).setErrorCode(vzVar.b).setSubErrorCode(vzVar.c).setException(playbackException).build());
            i11 = 1;
            this.A = true;
            this.n = null;
            i12 = 2;
        }
        if (pzVar.S(i12)) {
            yha yhaVarN = ((sf3) tu7Var).n();
            boolean zA = yhaVarN.a(i12);
            boolean zA2 = yhaVarN.a(i11);
            boolean zA3 = yhaVarN.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    ox3Var = null;
                } else {
                    ox3Var = null;
                    if (!iya.a(this.r, null)) {
                        this.r = null;
                        g(1, jElapsedRealtime, null);
                    }
                }
                if (!zA2 && !iya.a(this.s, ox3Var)) {
                    this.s = ox3Var;
                    g(0, jElapsedRealtime, ox3Var);
                }
                if (!zA3 && !iya.a(this.t, ox3Var)) {
                    this.t = ox3Var;
                    g(2, jElapsedRealtime, ox3Var);
                }
            }
        }
        if (a(this.o)) {
            ox3 ox3Var2 = (ox3) this.o.b;
            if (ox3Var2.r != -1) {
                if (!iya.a(this.r, ox3Var2)) {
                    this.r = ox3Var2;
                    g(1, jElapsedRealtime, ox3Var2);
                }
                this.o = null;
            }
        }
        if (a(this.p)) {
            ox3 ox3Var3 = (ox3) this.p.b;
            if (!iya.a(this.s, ox3Var3)) {
                this.s = ox3Var3;
                g(0, jElapsedRealtime, ox3Var3);
            }
            this.p = null;
        }
        if (a(this.q)) {
            ox3 ox3Var4 = (ox3) this.q.b;
            if (!iya.a(this.t, ox3Var4)) {
                this.t = ox3Var4;
                g(2, jElapsedRealtime, ox3Var4);
            }
            this.q = null;
        }
        switch (b17.b(this.a).c()) {
            case 0:
                i13 = 0;
                break;
            case 1:
                i13 = i6;
                break;
            case 2:
                i13 = 2;
                break;
            case 3:
                i13 = 4;
                break;
            case 4:
                i13 = 5;
                break;
            case 5:
                i13 = i3;
                break;
            case 6:
            case 8:
            default:
                i13 = 1;
                break;
            case 7:
                i13 = 3;
                break;
            case 9:
                i13 = i4;
                break;
            case 10:
                i13 = i5;
                break;
        }
        if (i13 != this.m) {
            this.m = i13;
            this.c.reportNetworkEvent(new NetworkEvent.Builder().setNetworkType(i13).setTimeSinceCreatedMillis(jElapsedRealtime - this.d).build());
        }
        sf3 sf3Var = (sf3) tu7Var;
        if (sf3Var.r() != 2) {
            this.u = false;
        }
        sf3Var.Y();
        if (sf3Var.j0.f == null) {
            this.w = false;
            i14 = 10;
        } else {
            i14 = 10;
            if (pzVar.S(10)) {
                this.w = true;
            }
        }
        int iR = sf3Var.r();
        if (this.u) {
            i15 = 5;
        } else if (this.w) {
            i15 = i7;
        } else if (iR == 4) {
            i15 = 11;
        } else {
            int i25 = 2;
            if (iR == 2) {
                int i26 = this.l;
                if (i26 == 0 || i26 == 2) {
                    i15 = i25;
                } else if (sf3Var.q()) {
                    sf3Var.Y();
                    i15 = sf3Var.j0.m != 0 ? i14 : i3;
                } else {
                    i15 = i5;
                }
            } else {
                i25 = 3;
                if (iR != 3) {
                    i15 = (iR != 1 || this.l == 0) ? this.l : 12;
                } else if (sf3Var.q()) {
                    sf3Var.Y();
                    if (sf3Var.j0.m != 0) {
                        i15 = i6;
                    } else {
                        i15 = i25;
                    }
                } else {
                    i15 = 4;
                }
            }
        }
        if (this.l != i15) {
            this.l = i15;
            this.A = true;
            this.c.reportPlaybackStateEvent(new PlaybackStateEvent.Builder().setState(this.l).setTimeSinceCreatedMillis(jElapsedRealtime - this.d).build());
        }
        if (pzVar.S(1028)) {
            ha2 ha2Var2 = this.b;
            bk bkVar3 = (bk) ((SparseArray) pzVar.b).get(1028);
            bkVar3.getClass();
            synchronized (ha2Var2) {
                ha2Var2.f = null;
                Iterator it4 = ha2Var2.c.values().iterator();
                while (it4.hasNext()) {
                    fa2 fa2Var3 = (fa2) it4.next();
                    it4.remove();
                    if (fa2Var3.e && (ge6Var = ha2Var2.d) != null) {
                        ge6Var.f(bkVar3, fa2Var3.a);
                    }
                }
            }
        }
    }

    public final void e(bk bkVar, String str) {
        ye6 ye6Var = bkVar.d;
        if (ye6Var == null || !ye6Var.a()) {
            b();
            this.f2854i = str;
            this.j = new PlaybackMetrics.Builder().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.2");
            c(bkVar.b, ye6Var);
        }
    }

    public final void f(bk bkVar, String str) {
        ye6 ye6Var = bkVar.d;
        if ((ye6Var == null || !ye6Var.a()) && str.equals(this.f2854i)) {
            b();
        }
        this.g.remove(str);
        this.f2853h.remove(str);
    }

    public final void g(int i2, long j, ox3 ox3Var) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i2).setTimeSinceCreatedMillis(j - this.d);
        if (ox3Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(2);
            String str = ox3Var.k;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = ox3Var.l;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = ox3Var.f3848i;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = ox3Var.f3847h;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = ox3Var.q;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = ox3Var.r;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = ox3Var.y;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = ox3Var.z;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = ox3Var.c;
            if (str4 != null) {
                int i8 = iya.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = ox3Var.s;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        this.c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }
}
