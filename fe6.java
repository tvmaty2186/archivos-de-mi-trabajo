package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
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
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.datasource.FileDataSource$FileDataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$HttpDataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidContentTypeException;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import io.bidmachine.media3.datasource.UdpDataSource$UdpDataSourceException;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$InitializationException;
import io.bidmachine.media3.exoplayer.audio.AudioSink$WriteException;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import io.bidmachine.media3.exoplayer.drm.DrmSession$DrmSessionException;
import io.bidmachine.media3.exoplayer.drm.UnsupportedDrmException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fe6 implements ck {
    public int A;
    public boolean B;
    public final Context a;
    public final ga2 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics.Builder k;
    public int l;
    public PlaybackException o;
    public wj1 p;
    public wj1 q;
    public wj1 r;
    public b s;
    public b t;
    public b u;
    public boolean v;
    public int w;
    public boolean x;
    public int y;
    public int z;
    public final Executor b = lb0.w();
    public final ida f = new ida();
    public final gda g = new gda();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f2765i = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f2764h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public fe6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ga2 ga2Var = new ga2();
        this.c = ga2Var;
        ga2Var.d = this;
    }

    public static fe6 g(Context context) {
        MediaMetricsManager mediaMetricsManagerE = m53.e(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerE == null) {
            return null;
        }
        return new fe6(context, mediaMetricsManagerE.createPlaybackSession());
    }

    public final boolean f(wj1 wj1Var) {
        String str;
        if (wj1Var == null) {
            return false;
        }
        String str2 = (String) wj1Var.d;
        ga2 ga2Var = this.c;
        synchronized (ga2Var) {
            str = ga2Var.f;
        }
        return str2.equals(str);
    }

    public final void h() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = (Long) this.f2764h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.f2765i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.b.execute(new oi5(10, this, this.k.build()));
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    public final LogSessionId i() {
        return this.d.getSessionId();
    }

    public final void j(lda ldaVar, xe6 xe6Var) {
        int iB;
        PlaybackMetrics.Builder builder = this.k;
        if (xe6Var == null || (iB = ldaVar.b(xe6Var.a)) == -1) {
            return;
        }
        gda gdaVar = this.g;
        int i2 = 0;
        ldaVar.f(iB, gdaVar, false);
        int i3 = gdaVar.c;
        ida idaVar = this.f;
        ldaVar.n(i3, idaVar);
        nd6 nd6Var = idaVar.b.b;
        if (nd6Var != null) {
            int iH = jya.H(nd6Var.a, nd6Var.b);
            if (iH == 0) {
                i2 = 3;
            } else if (iH != 1) {
                i2 = iH != 2 ? 1 : 4;
            } else {
                i2 = 5;
            }
        }
        builder.setStreamType(i2);
        if (idaVar.l != C.TIME_UNSET && !idaVar.j && !idaVar.f3014h && !idaVar.a()) {
            builder.setMediaDurationMillis(jya.b0(idaVar.l));
        }
        builder.setPlaybackType(idaVar.a() ? 2 : 1);
        this.B = true;
    }

    /* JADX WARN: Code duplicated, block: B:252:0x0436  */
    /* JADX WARN: Code duplicated, block: B:385:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:388:0x0613  */
    /* JADX WARN: Code duplicated, block: B:392:0x0627 A[Catch: all -> 0x0636, TryCatch #1 {all -> 0x0636, blocks: (B:390:0x0623, B:392:0x0627, B:395:0x0638, B:396:0x0642, B:398:0x0648, B:400:0x0655, B:402:0x0659), top: B:411:0x0623 }] */
    /* JADX WARN: Code duplicated, block: B:398:0x0648 A[Catch: all -> 0x0636, TryCatch #1 {all -> 0x0636, blocks: (B:390:0x0623, B:392:0x0627, B:395:0x0638, B:396:0x0642, B:398:0x0648, B:400:0x0655, B:402:0x0659), top: B:411:0x0623 }] */
    /* JADX WARN: Code duplicated, block: B:408:0x0663 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:411:0x0623 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(uu7 uu7Var, j8c j8cVar) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        vz vzVar;
        vz vzVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        wj1 wj1Var;
        int i11;
        int i12;
        int i13;
        boolean z2;
        ga2 ga2Var;
        String str;
        Iterator it;
        ea2 ea2Var;
        fe6 fe6Var;
        b bVar;
        DrmInitData drmInitData;
        int i14;
        if (((yp3) j8cVar.a).a.size() == 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            boolean z3 = true;
            if (i15 >= ((yp3) j8cVar.a).a.size()) {
                break;
            }
            int iA = ((yp3) j8cVar.a).a(i15);
            ak akVar = (ak) ((SparseArray) j8cVar.b).get(iA);
            akVar.getClass();
            ga2 ga2Var2 = this.c;
            if (iA == 0) {
                synchronized (ga2Var2) {
                    try {
                        ga2Var2.d.getClass();
                        lda ldaVar = ga2Var2.e;
                        ga2Var2.e = akVar.b;
                        Iterator it2 = ga2Var2.c.values().iterator();
                        while (it2.hasNext()) {
                            ea2 ea2Var2 = (ea2) it2.next();
                            if (!ea2Var2.b(ldaVar, ga2Var2.e) || ea2Var2.a(akVar)) {
                                it2.remove();
                                if (ea2Var2.e) {
                                    if (ea2Var2.a.equals(ga2Var2.f)) {
                                        ga2Var2.a(ea2Var2);
                                    }
                                    ga2Var2.d.m(akVar, ea2Var2.a);
                                }
                            }
                        }
                        ga2Var2.d(akVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iA == 11) {
                int i16 = this.l;
                synchronized (ga2Var2) {
                    try {
                        ga2Var2.d.getClass();
                        if (i16 != 0) {
                            z3 = false;
                        }
                        Iterator it3 = ga2Var2.c.values().iterator();
                        while (it3.hasNext()) {
                            ea2 ea2Var3 = (ea2) it3.next();
                            if (ea2Var3.a(akVar)) {
                                it3.remove();
                                if (ea2Var3.e) {
                                    boolean zEquals = ea2Var3.a.equals(ga2Var2.f);
                                    if (z3 && zEquals) {
                                        boolean z4 = ea2Var3.f;
                                    }
                                    if (zEquals) {
                                        ga2Var2.a(ea2Var3);
                                    }
                                    ga2Var2.d.m(akVar, ea2Var3.a);
                                }
                            }
                        }
                        ga2Var2.d(akVar);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                ga2Var2.e(akVar);
            }
            i15++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j8cVar.l(0)) {
            ak akVar2 = (ak) ((SparseArray) j8cVar.b).get(0);
            akVar2.getClass();
            if (this.k != null) {
                j(akVar2.b, akVar2.d);
            }
        }
        if (j8cVar.l(2) && this.k != null) {
            cva it4 = ((rf3) uu7Var).l().a.iterator();
            loop3: while (true) {
                if (!it4.hasNext()) {
                    drmInitData = null;
                    break;
                }
                wha whaVar = (wha) it4.next();
                for (int i17 = 0; i17 < whaVar.a; i17++) {
                    if (whaVar.e[i17] && (drmInitData = whaVar.b.d[i17].r) != null) {
                        break loop3;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builder = this.k;
                int i18 = 0;
                while (true) {
                    if (i18 >= drmInitData.schemeDataCount) {
                        i14 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.get(i18).uuid;
                    if (uuid.equals(hw0.d)) {
                        i14 = 3;
                        break;
                    } else if (uuid.equals(hw0.e)) {
                        i14 = 2;
                        break;
                    } else {
                        if (uuid.equals(hw0.c)) {
                            i14 = 6;
                            break;
                        }
                        i18++;
                    }
                }
                builder.setDrmType(i14);
            }
        }
        if (j8cVar.l(TTAdConstant.IMAGE_MODE_1011)) {
            this.A++;
        }
        PlaybackException playbackException = this.o;
        int i19 = 4;
        if (playbackException == null) {
            i9 = 1;
            i10 = 2;
            i8 = 13;
            i3 = 6;
            i4 = 8;
            i5 = 7;
        } else {
            Context context = this.a;
            boolean z5 = this.w == 4;
            if (playbackException.errorCode == 1001) {
                vzVar = new vz(20, 0, 4);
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
                int i20 = 27;
                if (!(cause instanceof IOException)) {
                    int i21 = 24;
                    i3 = 6;
                    i4 = 8;
                    i5 = 7;
                    if (z && (i2 == 0 || i2 == 1)) {
                        vzVar = new vz(35, 0, 4);
                    } else if (z && i2 == 3) {
                        vzVar = new vz(15, 0, 4);
                    } else if (z && i2 == 2) {
                        vzVar = new vz(23, 0, 4);
                    } else {
                        if (cause instanceof MediaCodecRenderer$DecoderInitializationException) {
                            vzVar2 = new vz(13, jya.x(((MediaCodecRenderer$DecoderInitializationException) cause).diagnosticInfo), 4);
                        } else if (cause instanceof MediaCodecDecoderException) {
                            vzVar = new vz(14, ((MediaCodecDecoderException) cause).errorCode, 4);
                        } else if (cause instanceof OutOfMemoryError) {
                            vzVar = new vz(14, 0, 4);
                        } else if (cause instanceof AudioSink$InitializationException) {
                            vzVar2 = new vz(17, ((AudioSink$InitializationException) cause).audioTrackState, 4);
                        } else if (cause instanceof AudioSink$WriteException) {
                            vzVar2 = new vz(18, ((AudioSink$WriteException) cause).errorCode, 4);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (jya.w(errorCode)) {
                                case 6002:
                                    break;
                                case 6003:
                                    i21 = 28;
                                    break;
                                case 6004:
                                    i21 = 25;
                                    break;
                                case 6005:
                                    i21 = 26;
                                    break;
                                default:
                                    i21 = 27;
                                    break;
                            }
                            vzVar2 = new vz(i21, errorCode, 4);
                        } else {
                            vzVar = new vz(22, 0, 4);
                        }
                        vzVar = vzVar2;
                    }
                } else if (cause instanceof HttpDataSource$InvalidResponseCodeException) {
                    vzVar = new vz(5, ((HttpDataSource$InvalidResponseCodeException) cause).responseCode, 4);
                } else {
                    if ((cause instanceof HttpDataSource$InvalidContentTypeException) || (cause instanceof ParserException)) {
                        i6 = 7;
                        i7 = 8;
                        i3 = 6;
                        vzVar = new vz(z5 ? 10 : 11, 0, 4);
                    } else {
                        boolean z6 = cause instanceof HttpDataSource$HttpDataSourceException;
                        if (z6 || (cause instanceof UdpDataSource$UdpDataSourceException)) {
                            if (a17.j(context).k() == 1) {
                                vzVar = new vz(3, 0, 4);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    i3 = 6;
                                    vzVar = new vz(6, 0, 4);
                                    i4 = 8;
                                    i5 = 7;
                                } else {
                                    i3 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        i6 = 7;
                                        vzVar = new vz(7, 0, 4);
                                    } else {
                                        i6 = 7;
                                        if (z6 && ((HttpDataSource$HttpDataSourceException) cause).type == 1) {
                                            vzVar = new vz(4, 0, 4);
                                        } else {
                                            i7 = 8;
                                            vzVar = new vz(8, 0, 4);
                                        }
                                    }
                                    i5 = i6;
                                    i4 = 8;
                                }
                            }
                        } else if (playbackException.errorCode == 1002) {
                            vzVar = new vz(21, 0, 4);
                        } else if (cause instanceof DrmSession$DrmSessionException) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int iX = jya.x(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (jya.w(iX)) {
                                    case 6002:
                                        i20 = 24;
                                        break;
                                    case 6003:
                                        i20 = 28;
                                        break;
                                    case 6004:
                                        i20 = 25;
                                        break;
                                    case 6005:
                                        i20 = 26;
                                        break;
                                }
                                vzVar = new vz(i20, iX, 4);
                            } else if (jya.a >= 23 && (cause3 instanceof MediaDrmResetException)) {
                                vzVar = new vz(27, 0, 4);
                            } else if (cause3 instanceof NotProvisionedException) {
                                vzVar = new vz(24, 0, 4);
                            } else if (cause3 instanceof DeniedByServerException) {
                                vzVar = new vz(29, 0, 4);
                            } else if (cause3 instanceof UnsupportedDrmException) {
                                vzVar = new vz(23, 0, 4);
                            } else {
                                vzVar = cause3 instanceof DefaultDrmSessionManager$MissingSchemeDataException ? new vz(28, 0, 4) : new vz(30, 0, 4);
                            }
                        } else if ((cause instanceof FileDataSource$FileDataSourceException) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            vzVar = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new vz(32, 0, 4) : new vz(31, 0, 4);
                        } else {
                            vzVar = new vz(9, 0, 4);
                        }
                    }
                    i5 = i6;
                    i4 = i7;
                }
                i8 = 13;
                this.b.execute(new oi5(i8, this, new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(vzVar.b).setSubErrorCode(vzVar.c).setException(playbackException).build()));
                i9 = 1;
                this.B = true;
                this.o = null;
                i10 = 2;
            }
            i3 = 6;
            i4 = 8;
            i5 = 7;
            i8 = 13;
            this.b.execute(new oi5(i8, this, new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(vzVar.b).setSubErrorCode(vzVar.c).setException(playbackException).build()));
            i9 = 1;
            this.B = true;
            this.o = null;
            i10 = 2;
        }
        if (j8cVar.l(i10)) {
            zha zhaVarL = ((rf3) uu7Var).l();
            boolean zA = zhaVarL.a(i10);
            boolean zA2 = zhaVarL.a(i9);
            boolean zA3 = zhaVarL.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    bVar = null;
                } else if (Objects.equals(this.s, null)) {
                    bVar = null;
                } else {
                    int i22 = this.s == null ? 1 : 0;
                    this.s = null;
                    bVar = null;
                    n(1, jElapsedRealtime, null, i22);
                }
                if (!zA2 && !Objects.equals(this.t, bVar)) {
                    int i23 = this.t == null ? 1 : 0;
                    this.t = bVar;
                    n(0, jElapsedRealtime, bVar, i23);
                }
                if (!zA3 && !Objects.equals(this.u, bVar)) {
                    int i24 = this.u == null ? 1 : 0;
                    this.u = bVar;
                    n(2, jElapsedRealtime, bVar, i24);
                }
                wj1Var = bVar;
            } else {
                i19 = 4;
                wj1Var = 0;
            }
        } else {
            i19 = 4;
            wj1Var = 0;
        }
        if (f(this.p)) {
            wj1 wj1Var2 = this.p;
            b bVar2 = (b) wj1Var2.c;
            if (bVar2.v != -1) {
                int i25 = wj1Var2.b;
                if (!Objects.equals(this.s, bVar2)) {
                    int i26 = (this.s == null && i25 == 0) ? 1 : i25;
                    this.s = bVar2;
                    n(1, jElapsedRealtime, bVar2, i26);
                }
                this.p = wj1Var;
            }
        }
        if (f(this.q)) {
            wj1 wj1Var3 = this.q;
            b bVar3 = (b) wj1Var3.c;
            int i27 = wj1Var3.b;
            if (!Objects.equals(this.t, bVar3)) {
                int i28 = (this.t == null && i27 == 0) ? 1 : i27;
                this.t = bVar3;
                n(0, jElapsedRealtime, bVar3, i28);
            }
            this.q = wj1Var;
        }
        if (f(this.r)) {
            wj1 wj1Var4 = this.r;
            b bVar4 = (b) wj1Var4.c;
            int i29 = wj1Var4.b;
            if (!Objects.equals(this.u, bVar4)) {
                int i30 = (this.u == null && i29 == 0) ? 1 : i29;
                this.u = bVar4;
                n(2, jElapsedRealtime, bVar4, i30);
            }
            this.r = wj1Var;
        }
        switch (a17.j(this.a).k()) {
            case 0:
                i11 = 0;
                break;
            case 1:
                i11 = 9;
                break;
            case 2:
                i11 = 2;
                break;
            case 3:
                i11 = i19;
                break;
            case 4:
                i11 = 5;
                break;
            case 5:
                i11 = i3;
                break;
            case 6:
            case 8:
            default:
                i11 = 1;
                break;
            case 7:
                i11 = 3;
                break;
            case 9:
                i11 = i4;
                break;
            case 10:
                i11 = i5;
                break;
        }
        if (i11 != this.n) {
            this.n = i11;
            i12 = 9;
            this.b.execute(new oi5(i12, this, new NetworkEvent.Builder().setNetworkType(i11).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
        } else {
            i12 = 9;
        }
        rf3 rf3Var = (rf3) uu7Var;
        if (rf3Var.p() != 2) {
            this.v = false;
        }
        rf3Var.S();
        if (rf3Var.h0.f == null) {
            this.x = false;
            i13 = 10;
        } else {
            i13 = 10;
            if (j8cVar.l(10)) {
                this.x = true;
            }
        }
        int iP = rf3Var.p();
        int i31 = 12;
        if (this.v) {
            i13 = 5;
        } else if (this.x) {
            i13 = i8;
        } else if (iP == i19) {
            i13 = 11;
        } else {
            if (iP != 2) {
                i13 = 3;
                if (iP != 3) {
                    z2 = true;
                    i13 = (iP != 1 || this.m == 0) ? this.m : 12;
                } else if (rf3Var.o()) {
                    rf3Var.S();
                    if (rf3Var.h0.n != 0) {
                        i13 = i12;
                    }
                } else {
                    i13 = i19;
                }
                if (this.m != i13) {
                    this.m = i13;
                    this.B = z2;
                    this.b.execute(new oi5(i31, this, new PlaybackStateEvent.Builder().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
                }
                if (j8cVar.l(1028)) {
                    ga2Var = this.c;
                    ak akVar3 = (ak) ((SparseArray) j8cVar.b).get(1028);
                    akVar3.getClass();
                    synchronized (ga2Var) {
                        try {
                            str = ga2Var.f;
                            if (str != null) {
                                ea2 ea2Var4 = (ea2) ga2Var.c.get(str);
                                ea2Var4.getClass();
                                ga2Var.a(ea2Var4);
                            }
                            it = ga2Var.c.values().iterator();
                            while (it.hasNext()) {
                                ea2Var = (ea2) it.next();
                                it.remove();
                                if (!ea2Var.e && (fe6Var = ga2Var.d) != null) {
                                    fe6Var.m(akVar3, ea2Var.a);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            int i32 = this.m;
            if (i32 == 0 || i32 == 2 || i32 == 12) {
                i13 = 2;
            } else if (rf3Var.o()) {
                rf3Var.S();
                if (rf3Var.h0.n == 0) {
                    i13 = i3;
                }
            } else {
                i13 = i5;
            }
        }
        z2 = true;
        if (this.m != i13) {
            this.m = i13;
            this.B = z2;
            this.b.execute(new oi5(i31, this, new PlaybackStateEvent.Builder().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
        }
        if (j8cVar.l(1028)) {
            ga2Var = this.c;
            ak akVar4 = (ak) ((SparseArray) j8cVar.b).get(1028);
            akVar4.getClass();
            synchronized (ga2Var) {
                str = ga2Var.f;
                if (str != null) {
                    ea2 ea2Var5 = (ea2) ga2Var.c.get(str);
                    ea2Var5.getClass();
                    ga2Var.a(ea2Var5);
                }
                it = ga2Var.c.values().iterator();
                while (it.hasNext()) {
                    ea2Var = (ea2) it.next();
                    it.remove();
                    if (!ea2Var.e) {
                    }
                }
            }
        }
    }

    public final void l(ak akVar, String str) {
        xe6 xe6Var = akVar.d;
        if (xe6Var == null || !xe6Var.b()) {
            h();
            this.j = str;
            this.k = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.7.1");
            j(akVar.b, xe6Var);
        }
    }

    public final void m(ak akVar, String str) {
        xe6 xe6Var = akVar.d;
        if ((xe6Var == null || !xe6Var.b()) && str.equals(this.j)) {
            h();
        }
        this.f2764h.remove(str);
        this.f2765i.remove(str);
    }

    public final void n(int i2, long j, b bVar, int i3) {
        int i4;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i2).setTimeSinceCreatedMillis(j - this.e);
        if (bVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i3 != 1) {
                i4 = 3;
                if (i3 != 2) {
                    i4 = i3 != 3 ? 1 : 4;
                }
            } else {
                i4 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i4);
            String str = bVar.m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = bVar.n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = bVar.k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i5 = bVar.j;
            if (i5 != -1) {
                timeSinceCreatedMillis.setBitrate(i5);
            }
            int i6 = bVar.u;
            if (i6 != -1) {
                timeSinceCreatedMillis.setWidth(i6);
            }
            int i7 = bVar.v;
            if (i7 != -1) {
                timeSinceCreatedMillis.setHeight(i7);
            }
            int i8 = bVar.D;
            if (i8 != -1) {
                timeSinceCreatedMillis.setChannelCount(i8);
            }
            int i9 = bVar.E;
            if (i9 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i9);
            }
            String str4 = bVar.d;
            if (str4 != null) {
                int i10 = jya.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = bVar.w;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        this.b.execute(new oi5(11, this, timeSinceCreatedMillis.build()));
    }
}
