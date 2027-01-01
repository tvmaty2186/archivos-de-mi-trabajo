package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zztr {

    @Nullable
    private final Context zza;
    private Boolean zzb;

    public zztr(@Nullable Context context) {
        this.zza = context == null ? null : context.getApplicationContext();
    }

    public final zzra zza(zzv zzvVar, zzd zzdVar) {
        int i2;
        boolean zBooleanValue;
        zzvVar.getClass();
        zzdVar.getClass();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 29 || (i2 = zzvVar.zzK) == -1) {
            return zzra.zza;
        }
        Context context = this.zza;
        Boolean bool = this.zzb;
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = zzcj.zza(context).getParameters("offloadVariableRateSupported");
                this.zzb = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.zzb = Boolean.FALSE;
            }
            zBooleanValue = this.zzb.booleanValue();
        }
        String str = zzvVar.zzp;
        str.getClass();
        int iZzg = zzas.zzg(str, zzvVar.zzk);
        if (iZzg == 0 || i3 < zzfq.zzH(iZzg)) {
            return zzra.zza;
        }
        int iZzF = zzfq.zzF(zzvVar);
        if (iZzF == 0) {
            return zzra.zza;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i2).setChannelMask(iZzF).setEncoding(iZzg).build();
            if (i3 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, zzdVar.zza());
                if ((directPlaybackSupport & 1) == 0) {
                    return zzra.zza;
                }
                z = (directPlaybackSupport & 3) == 3;
                zzqz zzqzVar = new zzqz();
                zzqzVar.zza(true);
                zzqzVar.zzb(z);
                zzqzVar.zzc(zBooleanValue);
                return zzqzVar.zzd();
            }
            if (i3 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, zzdVar.zza())) {
                    return zzra.zza;
                }
                zzqz zzqzVar2 = new zzqz();
                zzqzVar2.zza(true);
                zzqzVar2.zzc(zBooleanValue);
                return zzqzVar2.zzd();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, zzdVar.zza());
            if (playbackOffloadSupport == 0) {
                return zzra.zza;
            }
            zzqz zzqzVar3 = new zzqz();
            if (i3 > 32 && playbackOffloadSupport == 2) {
                z = true;
            }
            zzqzVar3.zza(true);
            zzqzVar3.zzb(z);
            zzqzVar3.zzc(zBooleanValue);
            return zzqzVar3.zzd();
        } catch (IllegalArgumentException unused) {
            return zzra.zza;
        }
    }

    public zztr() {
        this(null);
    }
}
