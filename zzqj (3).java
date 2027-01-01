package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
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
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.m53;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqj implements zznx, zzqk {
    private boolean zzA;
    private final Context zza;
    private final zzql zzc;
    private final PlaybackSession zzd;

    @Nullable
    private String zzj;

    @Nullable
    private PlaybackMetrics.Builder zzk;
    private int zzl;

    @Nullable
    private zzau zzo;

    @Nullable
    private zzqi zzp;

    @Nullable
    private zzqi zzq;

    @Nullable
    private zzqi zzr;

    @Nullable
    private zzv zzs;

    @Nullable
    private zzv zzt;

    @Nullable
    private zzv zzu;
    private boolean zzv;
    private boolean zzw;
    private int zzx;
    private int zzy;
    private int zzz;
    private final Executor zzb = zzdi.zza();
    private final zzbe zzf = new zzbe();
    private final zzbd zzg = new zzbd();
    private final HashMap zzi = new HashMap();
    private final HashMap zzh = new HashMap();
    private final long zze = SystemClock.elapsedRealtime();
    private int zzm = 0;
    private int zzn = 0;

    private zzqj(Context context, PlaybackSession playbackSession) {
        this.zza = context.getApplicationContext();
        this.zzd = playbackSession;
        zzqc zzqcVar = new zzqc(zzqc.zza);
        this.zzc = zzqcVar;
        zzqcVar.zza(this);
    }

    private final void zzA(int i2, long j, @Nullable zzv zzvVar, int i3) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i2).setTimeSinceCreatedMillis(j - this.zze);
        if (zzvVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i3 != 1 ? 1 : 2);
            String str = zzvVar.zzo;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = zzvVar.zzp;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = zzvVar.zzk;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = zzvVar.zzj;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = zzvVar.zzw;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = zzvVar.zzx;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = zzvVar.zzI;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = zzvVar.zzK;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = zzvVar.zzd;
            if (str4 != null) {
                String str5 = zzfq.zza;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = zzvVar.zzA;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.zzA = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzu(trackChangeEventBuild);
            }
        });
    }

    private final void zzB(zzbf zzbfVar, @Nullable zzxt zzxtVar) {
        int iZze;
        PlaybackMetrics.Builder builder = this.zzk;
        if (zzxtVar == null || (iZze = zzbfVar.zze(zzxtVar.zza)) == -1) {
            return;
        }
        zzbd zzbdVar = this.zzg;
        int i2 = 0;
        zzbfVar.zzd(iZze, zzbdVar, false);
        zzbe zzbeVar = this.zzf;
        zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L);
        zzag zzagVar = zzbeVar.zzd.zzb;
        if (zzagVar != null) {
            int iZzK = zzfq.zzK(zzagVar.zza);
            if (iZzK == 0) {
                i2 = 3;
            } else if (iZzK != 1) {
                i2 = iZzK != 2 ? 1 : 4;
            } else {
                i2 = 5;
            }
        }
        builder.setStreamType(i2);
        long j = zzbeVar.zzm;
        if (j != C.TIME_UNSET && !zzbeVar.zzk && !zzbeVar.zzi && !zzbeVar.zzb()) {
            builder.setMediaDurationMillis(zzfq.zzs(j));
        }
        builder.setPlaybackType(true != zzbeVar.zzb() ? 1 : 2);
        this.zzA = true;
    }

    private final void zzC() {
        PlaybackMetrics.Builder builder = this.zzk;
        if (builder != null && this.zzA) {
            builder.setAudioUnderrunCount(this.zzz);
            this.zzk.setVideoFramesDropped(this.zzx);
            this.zzk.setVideoFramesPlayed(this.zzy);
            Long l = (Long) this.zzh.get(this.zzj);
            this.zzk.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.zzi.get(this.zzj);
            this.zzk.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.zzk.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.zzk.build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzv(playbackMetricsBuild);
                }
            });
        }
        this.zzk = null;
        this.zzj = null;
        this.zzz = 0;
        this.zzx = 0;
        this.zzy = 0;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzA = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int zzD(int i2) {
        switch (zzfq.zzJ(i2)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    @Nullable
    public static zzqj zza(Context context) {
        MediaMetricsManager mediaMetricsManagerE = m53.e(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerE == null) {
            return null;
        }
        return new zzqj(context, mediaMetricsManagerE.createPlaybackSession());
    }

    private final boolean zzw(@Nullable zzqi zzqiVar) {
        if (zzqiVar != null) {
            return zzqiVar.zzc.equals(this.zzc.zzf());
        }
        return false;
    }

    private final void zzx(long j, @Nullable zzv zzvVar, int i2) {
        if (Objects.equals(this.zzs, zzvVar)) {
            return;
        }
        int i3 = this.zzs == null ? 1 : 0;
        this.zzs = zzvVar;
        zzA(1, j, zzvVar, i3);
    }

    private final void zzy(long j, @Nullable zzv zzvVar, int i2) {
        if (Objects.equals(this.zzt, zzvVar)) {
            return;
        }
        int i3 = this.zzt == null ? 1 : 0;
        this.zzt = zzvVar;
        zzA(0, j, zzvVar, i3);
    }

    private final void zzz(long j, @Nullable zzv zzvVar, int i2) {
        if (Objects.equals(this.zzu, zzvVar)) {
            return;
        }
        int i3 = this.zzu == null ? 1 : 0;
        this.zzu = zzvVar;
        zzA(2, j, zzvVar, i3);
    }

    public final LogSessionId zzb() {
        return this.zzd.getSessionId();
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final void zzc(zznv zznvVar, String str) {
        zzxt zzxtVar = zznvVar.zzd;
        if (zzxtVar == null || !zzxtVar.zzb()) {
            zzC();
            this.zzj = str;
            this.zzk = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
            zzB(zznvVar.zzb, zzxtVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final void zzd(zznv zznvVar, String str, boolean z) {
        zzxt zzxtVar = zznvVar.zzd;
        if ((zzxtVar == null || !zzxtVar.zzb()) && str.equals(this.zzj)) {
            zzC();
        }
        this.zzh.remove(str);
        this.zzi.remove(str);
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzdf(zznv zznvVar, zzba zzbaVar, zzba zzbaVar2, int i2) {
        if (i2 == 1) {
            this.zzv = true;
            i2 = 1;
        }
        this.zzl = i2;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzdg(zznv zznvVar, zzxp zzxpVar) {
        zzxt zzxtVar = zznvVar.zzd;
        if (zzxtVar == null) {
            return;
        }
        zzv zzvVar = zzxpVar.zzb;
        zzvVar.getClass();
        zzqi zzqiVar = new zzqi(zzvVar, 0, this.zzc.zzb(zznvVar.zzb, zzxtVar));
        int i2 = zzxpVar.zza;
        if (i2 != 0) {
            if (i2 == 1) {
                this.zzq = zzqiVar;
                return;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.zzr = zzqiVar;
                return;
            }
        }
        this.zzp = zzqiVar;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzdh(zznv zznvVar, int i2, long j, long j2) {
        zzxt zzxtVar = zznvVar.zzd;
        if (zzxtVar != null) {
            String strZzb = this.zzc.zzb(zznvVar.zzb, zzxtVar);
            HashMap map = this.zzi;
            Long l = (Long) map.get(strZzb);
            HashMap map2 = this.zzh;
            Long l2 = (Long) map2.get(strZzb);
            map.put(strZzb, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strZzb, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i2)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzdi(zznv zznvVar, zzji zzjiVar) {
        this.zzx += zzjiVar.zzg;
        this.zzy += zzjiVar.zze;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0167  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:146:0x0205  */
    /* JADX WARN: Code duplicated, block: B:148:0x020b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0211  */
    /* JADX WARN: Code duplicated, block: B:151:0x0215  */
    /* JADX WARN: Code duplicated, block: B:152:0x0218  */
    /* JADX WARN: Code duplicated, block: B:154:0x021c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0220  */
    /* JADX WARN: Code duplicated, block: B:157:0x0224  */
    /* JADX WARN: Code duplicated, block: B:158:0x022c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0230  */
    /* JADX WARN: Code duplicated, block: B:161:0x023c  */
    /* JADX WARN: Code duplicated, block: B:171:0x028a  */
    /* JADX WARN: Code duplicated, block: B:173:0x028f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0294  */
    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzdj(zzbb zzbbVar, zznw zznwVar) {
        int i2;
        int i3;
        int iZzD;
        int i4;
        int errorCode;
        int iZzU;
        zzq zzqVar;
        int i5;
        int i6;
        if (zznwVar.zzc() == 0) {
            return;
        }
        for (int i7 = 0; i7 < zznwVar.zzc(); i7++) {
            int iZzd = zznwVar.zzd(i7);
            zznv zznvVarZza = zznwVar.zza(iZzd);
            zzql zzqlVar = this.zzc;
            if (iZzd == 0) {
                zzqlVar.zzd(zznvVarZza);
            } else if (iZzd == 11) {
                zzqlVar.zze(zznvVarZza, this.zzl);
            } else {
                zzqlVar.zzc(zznvVarZza);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zznwVar.zzb(0)) {
            zznv zznvVarZza2 = zznwVar.zza(0);
            if (this.zzk != null) {
                zzB(zznvVarZza2.zzb, zznvVarZza2.zzd);
            }
        }
        if (zznwVar.zzb(2) && this.zzk != null) {
            zzgzb zzgzbVarZza = zzbbVar.zzp().zza();
            int size = zzgzbVarZza.size();
            int i8 = 0;
            loop1: while (true) {
                if (i8 >= size) {
                    zzqVar = null;
                    break;
                }
                zzbm zzbmVar = (zzbm) zzgzbVarZza.get(i8);
                int i9 = 0;
                while (true) {
                    i6 = i8 + 1;
                    if (i9 < zzbmVar.zza) {
                        if (zzbmVar.zzc(i9) && (zzqVar = zzbmVar.zza(i9).zzt) != null) {
                            break loop1;
                        } else {
                            i9++;
                        }
                    }
                }
                i8 = i6;
            }
            if (zzqVar != null) {
                PlaybackMetrics.Builder builder = this.zzk;
                String str = zzfq.zza;
                int i10 = 0;
                while (true) {
                    if (i10 >= zzqVar.zzb) {
                        i5 = 1;
                        break;
                    }
                    UUID uuid = zzqVar.zza(i10).zza;
                    if (uuid.equals(zzg.zzd)) {
                        i5 = 3;
                        break;
                    } else if (uuid.equals(zzg.zze)) {
                        i5 = 2;
                        break;
                    } else {
                        if (uuid.equals(zzg.zzc)) {
                            i5 = 6;
                            break;
                        }
                        i10++;
                    }
                }
                builder.setDrmType(i5);
            }
        }
        if (zznwVar.zzb(TTAdConstant.IMAGE_MODE_1011)) {
            this.zzz++;
        }
        zzau zzauVar = this.zzo;
        if (zzauVar != null) {
            Context context = this.zza;
            int i11 = zzauVar.zza;
            if (i11 == 1001) {
                i4 = 20;
            } else {
                zzjr zzjrVar = (zzjr) zzauVar;
                boolean z = zzjrVar.zzc == 1;
                int i12 = zzjrVar.zzg;
                Throwable cause = zzauVar.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof zzin) {
                        iZzU = ((zzin) cause).zzc;
                        i4 = 5;
                    } else if ((cause instanceof zzim) || (cause instanceof zzat)) {
                        iZzU = 0;
                        i4 = 11;
                    } else {
                        boolean z2 = cause instanceof zzil;
                        if (z2 || (cause instanceof zziv)) {
                            if (zzes.zza(context).zzc() == 1) {
                                iZzU = 0;
                                i4 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    iZzU = 0;
                                    i4 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    iZzU = 0;
                                    i4 = 7;
                                } else if (z2 && ((zzil) cause).zzb == 1) {
                                    iZzU = 0;
                                    i4 = 4;
                                } else {
                                    iZzU = 0;
                                    i4 = 8;
                                }
                            }
                        } else if (i11 == 1002) {
                            i4 = 21;
                        } else if (cause instanceof zzup) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = zzfq.zzU(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iZzD = zzD(errorCode);
                                int i13 = iZzD;
                                iZzU = errorCode;
                                i4 = i13;
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i4 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i4 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i4 = 29;
                            } else if (cause3 instanceof zzuz) {
                                iZzU = 0;
                                i4 = 23;
                            } else {
                                i4 = cause3 instanceof zzuo ? 28 : 30;
                            }
                        } else if ((cause instanceof zzii) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                i4 = 32;
                            } else {
                                iZzU = 0;
                                i4 = 31;
                            }
                        } else {
                            iZzU = 0;
                            i4 = 9;
                        }
                    }
                } else if (z) {
                    i4 = 35;
                    if (i12 != 0 && i12 != 1) {
                        if (!z && i12 == 3) {
                            i4 = 15;
                        } else if (!z && i12 == 2) {
                            iZzU = 0;
                            i4 = 23;
                        } else if (cause instanceof zzwb) {
                            iZzU = zzfq.zzU(((zzwb) cause).zzd);
                            i4 = 13;
                        } else {
                            iZzD = 14;
                            if (cause instanceof zzvw) {
                                errorCode = ((zzvw) cause).zza;
                            } else if (cause instanceof OutOfMemoryError) {
                                i4 = 14;
                            } else if (cause instanceof zzsi) {
                                i4 = 17;
                            } else if (cause instanceof zzsl) {
                                errorCode = ((zzsl) cause).zza;
                                iZzD = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                iZzD = zzD(errorCode);
                            } else {
                                i4 = 22;
                            }
                            int i14 = iZzD;
                            iZzU = errorCode;
                            i4 = i14;
                        }
                    }
                } else if (!z) {
                    if (!z) {
                    }
                    if (cause instanceof zzwb) {
                        iZzU = zzfq.zzU(((zzwb) cause).zzd);
                        i4 = 13;
                    } else {
                        iZzD = 14;
                        if (cause instanceof zzvw) {
                            errorCode = ((zzvw) cause).zza;
                        } else if (cause instanceof OutOfMemoryError) {
                            i4 = 14;
                        } else if (cause instanceof zzsi) {
                            i4 = 17;
                        } else if (cause instanceof zzsl) {
                            errorCode = ((zzsl) cause).zza;
                            iZzD = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iZzD = zzD(errorCode);
                        } else {
                            i4 = 22;
                        }
                        int i15 = iZzD;
                        iZzU = errorCode;
                        i4 = i15;
                    }
                } else {
                    if (!z) {
                    }
                    if (cause instanceof zzwb) {
                        iZzU = zzfq.zzU(((zzwb) cause).zzd);
                        i4 = 13;
                    } else {
                        iZzD = 14;
                        if (cause instanceof zzvw) {
                            errorCode = ((zzvw) cause).zza;
                        } else if (cause instanceof OutOfMemoryError) {
                            i4 = 14;
                        } else if (cause instanceof zzsi) {
                            i4 = 17;
                        } else if (cause instanceof zzsl) {
                            errorCode = ((zzsl) cause).zza;
                            iZzD = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iZzD = zzD(errorCode);
                        } else {
                            i4 = 22;
                        }
                        int i16 = iZzD;
                        iZzU = errorCode;
                        i4 = i16;
                    }
                }
                final PlaybackErrorEvent playbackErrorEventBuild = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).setErrorCode(i4).setSubErrorCode(iZzU).setException(zzauVar).build();
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqh
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzr(playbackErrorEventBuild);
                    }
                });
                this.zzA = true;
                this.zzo = null;
            }
            iZzU = 0;
            final PlaybackErrorEvent playbackErrorEventBuild2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).setErrorCode(i4).setSubErrorCode(iZzU).setException(zzauVar).build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzr(playbackErrorEventBuild2);
                }
            });
            this.zzA = true;
            this.zzo = null;
        }
        if (zznwVar.zzb(2)) {
            zzbn zzbnVarZzp = zzbbVar.zzp();
            boolean zZzb = zzbnVarZzp.zzb(2);
            boolean zZzb2 = zzbnVarZzp.zzb(1);
            boolean zZzb3 = zzbnVarZzp.zzb(3);
            if (zZzb || zZzb2) {
                if (!zZzb) {
                    zzx(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzy(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzz(jElapsedRealtime, null, 0);
                }
            } else if (zZzb3) {
                zZzb3 = true;
                if (!zZzb) {
                    zzx(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzy(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzz(jElapsedRealtime, null, 0);
                }
            }
        }
        if (zzw(this.zzp)) {
            zzv zzvVar = this.zzp.zza;
            if (zzvVar.zzx != -1) {
                zzx(jElapsedRealtime, zzvVar, 0);
                this.zzp = null;
            }
        }
        if (zzw(this.zzq)) {
            zzy(jElapsedRealtime, this.zzq.zza, 0);
            this.zzq = null;
        }
        if (zzw(this.zzr)) {
            zzz(jElapsedRealtime, this.zzr.zza, 0);
            this.zzr = null;
        }
        switch (zzes.zza(this.zza).zzc()) {
            case 0:
                i2 = 0;
                break;
            case 1:
                i2 = 9;
                break;
            case 2:
                i2 = 2;
                break;
            case 3:
                i2 = 4;
                break;
            case 4:
                i2 = 5;
                break;
            case 5:
                i2 = 6;
                break;
            case 6:
            case 8:
            default:
                i2 = 1;
                break;
            case 7:
                i2 = 3;
                break;
            case 9:
                i2 = 8;
                break;
            case 10:
                i2 = 7;
                break;
        }
        if (i2 != this.zzn) {
            this.zzn = i2;
            final NetworkEvent networkEventBuild = new NetworkEvent.Builder().setNetworkType(i2).setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzs(networkEventBuild);
                }
            });
        }
        if (zzbbVar.zzh() != 2) {
            this.zzv = false;
        }
        if (((zzns) zzbbVar).zzI() == null) {
            this.zzw = false;
        } else if (zznwVar.zzb(10)) {
            this.zzw = true;
        }
        int iZzh = zzbbVar.zzh();
        if (this.zzv) {
            i3 = 5;
        } else if (this.zzw) {
            i3 = 13;
        } else {
            i3 = 4;
            if (iZzh == 4) {
                i3 = 11;
            } else if (iZzh == 2) {
                int i17 = this.zzm;
                if (i17 == 0 || i17 == 2 || i17 == 12) {
                    i3 = 2;
                } else if (zzbbVar.zzk()) {
                    i3 = zzbbVar.zzi() != 0 ? 10 : 6;
                } else {
                    i3 = 7;
                }
            } else if (iZzh != 3) {
                i3 = (iZzh != 1 || this.zzm == 0) ? this.zzm : 12;
            } else if (zzbbVar.zzk()) {
                i3 = zzbbVar.zzi() != 0 ? 9 : 3;
            }
        }
        if (this.zzm != i3) {
            this.zzm = i3;
            this.zzA = true;
            final PlaybackStateEvent playbackStateEventBuild = new PlaybackStateEvent.Builder().setState(this.zzm).setTimeSinceCreatedMillis(jElapsedRealtime - this.zze).build();
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqe
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzt(playbackStateEventBuild);
                }
            });
        }
        if (zznwVar.zzb(1028)) {
            this.zzc.zzg(zznwVar.zza(1028));
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzg(zznv zznvVar, zzau zzauVar) {
        this.zzo = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzp(zznv zznvVar, zzbv zzbvVar) {
        zzqi zzqiVar = this.zzp;
        if (zzqiVar != null) {
            zzv zzvVar = zzqiVar.zza;
            if (zzvVar.zzx == -1) {
                zzt zztVarZza = zzvVar.zza();
                zztVarZza.zzv(zzbvVar.zzb);
                zztVarZza.zzw(zzbvVar.zzc);
                this.zzp = new zzqi(zztVarZza.zzQ(), 0, zzqiVar.zzc);
            }
        }
    }

    public final /* synthetic */ void zzr(PlaybackErrorEvent playbackErrorEvent) {
        this.zzd.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void zzs(NetworkEvent networkEvent) {
        this.zzd.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void zzt(PlaybackStateEvent playbackStateEvent) {
        this.zzd.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final /* synthetic */ void zzu(TrackChangeEvent trackChangeEvent) {
        this.zzd.reportTrackChangeEvent(trackChangeEvent);
    }

    public final /* synthetic */ void zzv(PlaybackMetrics playbackMetrics) {
        this.zzd.reportPlaybackMetrics(playbackMetrics);
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzh(zznv zznvVar, zzxk zzxkVar, zzxp zzxpVar, IOException iOException, boolean z) {
    }
}
