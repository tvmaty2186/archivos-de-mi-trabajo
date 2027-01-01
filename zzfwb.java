package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import defpackage.vb7;
import defpackage.zu5;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfwb extends zzfvw {
    public zzfwb(ClientApi clientApi, Context context, int i2, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, @Nullable com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock) {
        super(clientApi, context, i2, zzfnfVar, zzfpVar, zzcbVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    @Override // com.google.android.gms.internal.ads.zzfvw
    public final zu5 zza(Context context) {
        zzfwb zzfwbVar;
        zzbwg zzbwgVarZzd = this.zzd.zzd();
        if (zzbwgVarZzd == null) {
            return zzheh.zzc(new zzfuj(1, "Failed to create a rewarded ad."));
        }
        zzflh zzflhVar = (zzflh) this.zza.zzk(new vb7(context), ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza, zzbwgVarZzd, this.zzc);
        if (zzflhVar == null) {
            return zzheh.zzc(new zzfuj(1, "Failed to create a rewarded ad."));
        }
        zzhfd zzhfdVarZze = zzhfd.zze();
        try {
            zzB(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzc);
            zzfui zzfuiVar = this.zzf;
            if (zzfuiVar != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzY)).booleanValue()) {
                    zzfwbVar = this;
                    zzflhVar.zzt(new zzfut(zzfuiVar, this.zzi, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzab)).longValue(), zzfwbVar));
                } else {
                    zzfwbVar = this;
                }
            } else {
                zzfwbVar = this;
            }
            zzflhVar.zzb(((com.google.android.gms.ads.internal.client.zzfp) zzfwbVar.zze.get()).zzc, new zzfwa(zzflhVar, new zzfvj(zzfwbVar, zzhfdVarZze), ((com.google.android.gms.ads.internal.client.zzfp) zzfwbVar.zze.get()).zza));
            return zzhfdVarZze;
        } catch (RemoteException unused) {
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to load rewarded ad.");
            return zzheh.zzc(new zzfuj(1, "remote exception"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final long zzb() {
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzW)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    @Nullable
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzdx zzc(Object obj) {
        try {
            return ((zzcdm) obj).zzl();
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Failed to get response info for the rewarded ad.", e);
            return null;
        }
    }

    public zzfwb(String str, ClientApi clientApi, Context context, int i2, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, @Nullable com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock, @Nullable zzfui zzfuiVar) {
        super(str, clientApi, context, i2, zzfnfVar, zzfpVar, zzceVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock, zzfuiVar);
    }
}
