package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzefi implements zzasw {
    final /* synthetic */ zzefj zza;

    public zzefi(zzefj zzefjVar) {
        Objects.requireNonNull(zzefjVar);
        this.zza = zzefjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final void zza(int i2) {
        zzasx zzasxVarZzd;
        try {
            zzfsi zzfsiVarZza = zzfsj.zza();
            int i3 = 3;
            if (i2 != 0) {
                if (i2 == 1) {
                    i3 = 4;
                } else if (i2 != 2) {
                    i3 = i2 != 3 ? 7 : 6;
                } else {
                    i3 = 5;
                }
            }
            zzfsiVarZza.zzh(i3);
            if (i2 == 0 && (zzasxVarZzd = this.zza.zzc().zzd()) != null) {
                zzfsiVarZza.zzb(zzasxVarZzd.zzb());
                zzfsiVarZza.zzc(zzasxVarZzd.zzc());
                zzfsiVarZza.zzd(zzasxVarZzd.zzd());
                zzfsiVarZza.zze(zzasxVarZzd.zze());
                zzfsiVarZza.zzf(zzasxVarZzd.zzf());
                if (!TextUtils.isEmpty(zzasxVarZzd.zza())) {
                    zzfsiVarZza.zza(zzasxVarZzd.zza());
                }
                if (!TextUtils.isEmpty(zzasxVarZzd.zzg())) {
                    zzfsiVarZza.zzg(zzasxVarZzd.zzg());
                }
            }
            zzefj zzefjVar = this.zza;
            zzefjVar.zzc().zzc();
            zzeaw zzeawVarZzd = zzefjVar.zzd();
            String strEncodeToString = Base64.encodeToString(((zzfsj) zzfsiVarZza.zzbu()).zzaN(), 1);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgf)).booleanValue()) {
                zzeav zzeavVarZza = zzeawVarZzd.zza();
                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "irda");
                zzeavVarZza.zzc("irdd", strEncodeToString);
                zzeavVarZza.zzf();
            }
            zzefjVar.zze().zzQ(true);
        } catch (Exception e) {
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgg)).booleanValue();
            zzefj zzefjVar2 = this.zza;
            if (zBooleanValue) {
                if (zzefjVar2.zzb == null) {
                    zzefjVar2.zzb = zzcbc.zzc(zzefjVar2.zzb());
                }
                zzefjVar2.zzb.zzh(e, "InstallReferrerUnsampled.onInstallReferrerSetupFinished");
            } else {
                if (zzefjVar2.zza == null) {
                    zzefjVar2.zza = zzcbc.zza(zzefjVar2.zzb());
                }
                zzefjVar2.zza.zzh(e, "InstallReferrer.onInstallReferrerSetupFinished");
            }
        }
    }
}
