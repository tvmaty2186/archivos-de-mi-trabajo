package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.j2b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zztn implements zzrn {
    public static final /* synthetic */ int zza = 0;

    @Nullable
    private final Context zzb;

    @Nullable
    private final zztm zzc;
    private final float zzd;
    private zzeg zze;
    private zzdp zzf;
    private zzqp zzg;
    private zzqv zzh;

    @Nullable
    private Looper zzi;

    @Nullable
    private Context zzj;
    private final zztr zzk;

    static {
        zzgwu.zza(zztj.zza);
    }

    public /* synthetic */ zztn(zztl zztlVar, byte[] bArr) {
        this.zzb = zztlVar.zzd();
        zztr zztrVarZzg = zztlVar.zzg();
        zztrVarZzg.getClass();
        this.zzk = zztrVarZzg;
        this.zzg = zztlVar.zze();
        this.zzc = zztlVar.zzd() != null ? new zztm(this, null) : null;
        this.zzd = 8.0f;
        this.zzf = zzdp.zza;
    }

    private final void zzk(zzrg zzrgVar) {
        Context context;
        zzl();
        zzqv zzqvVar = this.zzh;
        if (zzqvVar == null && (context = this.zzb) != null) {
            zzqv zzqvVar2 = new zzqv(context, new zzqu() { // from class: com.google.android.gms.internal.ads.zztk
                @Override // com.google.android.gms.internal.ads.zzqu
                public final /* synthetic */ void zza(zzqp zzqpVar) {
                    this.zza.zzh(zzqpVar);
                }
            }, zzrgVar.zzb, zzrgVar.zzc);
            this.zzh = zzqvVar2;
            this.zzg = zzqvVar2.zzd();
        } else if (zzqvVar != null) {
            AudioDeviceInfo audioDeviceInfo = zzrgVar.zzc;
            if (audioDeviceInfo != null) {
                zzqvVar.zzc(audioDeviceInfo);
            }
            this.zzh.zzb(zzrgVar.zzb);
        }
        this.zzg.getClass();
    }

    private final void zzl() {
        if (this.zzb == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zzi;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        String strZzm = zzm(looper);
        String strZzm2 = zzm(looperMyLooper);
        if (z) {
            this.zzi = looperMyLooper;
        } else {
            j2b.h(zzgwq.zzd("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", strZzm, strZzm2));
        }
    }

    private static String zzm(@Nullable Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final zzri zza(zzrg zzrgVar) {
        zzk(zzrgVar);
        zztr zztrVar = this.zzk;
        zzv zzvVar = zzrgVar.zza;
        zzd zzdVar = zzrgVar.zzb;
        zzra zzraVarZza = zztrVar.zza(zzvVar, zzdVar);
        zzrh zzrhVar = new zzrh();
        int i2 = 0;
        if (!Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_RAW) ? this.zzg.zzf(zzvVar, zzdVar) != null : zzvVar.zzL == 2) {
            i2 = 2;
        }
        zzrhVar.zzd(i2);
        zzrhVar.zza(zzraVarZza.zzb);
        zzrhVar.zzb(zzraVarZza.zzc);
        zzrhVar.zzc(zzraVarZza.zzd);
        return zzrhVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final zzrm zzb(zzrg zzrgVar) throws zzre {
        int i2;
        int iZzI;
        int iIntValue;
        int i3;
        int iIntValue2;
        zzk(zzrgVar);
        zzv zzvVar = zzrgVar.zza;
        String str = zzvVar.zzp;
        if (Objects.equals(str, MimeTypes.AUDIO_RAW)) {
            int i4 = zzvVar.zzL;
            zzgvz.zza(zzfq.zzE(i4));
            i2 = zzvVar.zzK;
            iIntValue2 = zzfq.zzF(zzvVar);
            iZzI = zzfq.zzI(i4) * zzvVar.zzI;
            iIntValue = i4;
            i3 = 0;
        } else {
            i2 = zzvVar.zzK;
            zzra zzraVar = zzra.zza;
            Pair pairZzf = this.zzg.zzf(zzvVar, zzrgVar.zzb);
            if (pairZzf == null) {
                throw new zzre("Unable to configure passthrough for: ".concat(String.valueOf(zzvVar)));
            }
            iZzI = -1;
            iIntValue = ((Integer) pairZzf.first).intValue();
            i3 = 2;
            iIntValue2 = ((Integer) pairZzf.second).intValue();
        }
        int i5 = i2;
        int i6 = zzvVar.zzj;
        if (Objects.equals(str, MimeTypes.AUDIO_DTS_EXPRESS) && i6 == -1) {
            i6 = 768000;
        }
        int i7 = i6;
        int iMax = zzrgVar.zzf;
        if (iMax == -1) {
            int i8 = iZzI;
            int minBufferSize = AudioTrack.getMinBufferSize(i5, iIntValue2, iIntValue);
            zzgvz.zzh(minBufferSize != -2);
            int i9 = i8 == -1 ? 1 : i8;
            int i10 = i9;
            iMax = (((Math.max(minBufferSize, zzud.zza(minBufferSize, iIntValue, i3, i9, i5, i7)) + i10) - 1) / i10) * i10;
        }
        zzrl zzrlVar = new zzrl();
        zzrlVar.zzb(i5);
        zzrlVar.zzc(iIntValue2);
        zzrlVar.zza(iIntValue);
        zzrlVar.zze(iMax);
        zzrlVar.zzg(zzrgVar.zzd);
        zzrlVar.zzf(zzrgVar.zzb);
        zzrlVar.zzd(false);
        zzrlVar.zzh(zzrgVar.zze);
        return new zzrm(zzrlVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final void zzc(zzrk zzrkVar) {
        zzl();
        if (this.zze == null) {
            this.zze = new zzeg(Thread.currentThread());
        }
        this.zze.zzc(zzrkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final void zzd(zzdp zzdpVar) {
        this.zzf = zzdpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final void zze() {
        zzeg zzegVar = this.zze;
        if (zzegVar != null) {
            zzegVar.zzg();
        }
        zzqv zzqvVar = this.zzh;
        if (zzqvVar != null) {
            zzqvVar.zze();
        }
    }

    public final zzth zzf(zzrm zzrmVar) throws zzrj {
        Context context;
        try {
            int i2 = zzrmVar.zzg;
            int i3 = zzrmVar.zzh;
            Context context2 = null;
            if (i3 != -1 && (context = this.zzb) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.zzj;
                if (context3 == null || context3.getDeviceId() != i3) {
                    this.zzj = context.createDeviceContext(i3);
                }
                context2 = this.zzj;
                i2 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zzrmVar.zzf.zza()).setAudioFormat(new AudioFormat.Builder().setSampleRate(zzrmVar.zzb).setChannelMask(zzrmVar.zzc).setEncoding(zzrmVar.zza).build()).setTransferMode(1).setBufferSizeInBytes(zzrmVar.zze).setSessionId(i2);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                sessionId.setOffloadedPlayback(false);
            }
            if (i4 >= 34 && context2 != null) {
                sessionId.setContext(context2);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new zzth(audioTrackBuild, zzrmVar, this.zzc, this.zzd, this.zzf);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new zzrj();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new zzrj(e);
        }
    }

    @Nullable
    public final zzqp zzg() {
        return this.zzg;
    }

    public final void zzh(zzqp zzqpVar) {
        zzl();
        zzqp zzqpVar2 = this.zzg;
        if (zzqpVar2 == null || zzqpVar.equals(zzqpVar2)) {
            return;
        }
        this.zzg = zzqpVar;
        zzeg zzegVar = this.zze;
        if (zzegVar != null) {
            zzegVar.zze(-1, zzti.zza);
            zzegVar.zzf();
        }
    }

    public final /* synthetic */ void zzi(zzqp zzqpVar) {
        this.zzg = zzqpVar;
    }

    public final /* synthetic */ zzqv zzj() {
        return this.zzh;
    }
}
