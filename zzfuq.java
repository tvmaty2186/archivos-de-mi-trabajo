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
public final class zzfuq extends zzfvw {
    public zzfuq(ClientApi clientApi, Context context, int i2, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, @Nullable com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock) {
        super(clientApi, context, i2, zzfnfVar, zzfpVar, zzcbVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    @Override // com.google.android.gms.internal.ads.zzfvw
    public final zu5 zza(Context context) {
        zzfuq zzfuqVar;
        zzbwg zzbwgVarZzd = this.zzd.zzd();
        if (zzbwgVarZzd == null) {
            return zzheh.zzc(new zzfuj(1, "Failed to create an app open ad manager."));
        }
        zzfhx zzfhxVar = (zzfhx) this.zza.zzl(new vb7(context), com.google.android.gms.ads.internal.client.zzr.zzd(), ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza, zzbwgVarZzd, this.zzc);
        if (zzfhxVar == null) {
            return zzheh.zzc(new zzfuj(1, "Failed to create an app open ad manager."));
        }
        zzhfd zzhfdVarZze = zzhfd.zze();
        try {
            zzB(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzc);
            zzfui zzfuiVar = this.zzf;
            if (zzfuiVar != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzY)).booleanValue()) {
                    zzfuqVar = this;
                    zzfhxVar.zzL(new zzfut(zzfuiVar, this.zzi, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzac)).longValue(), zzfuqVar));
                } else {
                    zzfuqVar = this;
                }
            } else {
                zzfuqVar = this;
            }
            zzfhxVar.zzI(new zzfup(new zzfvj(zzfuqVar, zzhfdVarZze), ((com.google.android.gms.ads.internal.client.zzfp) zzfuqVar.zze.get()).zza));
            zzfhxVar.zzd(((com.google.android.gms.ads.internal.client.zzfp) zzfuqVar.zze.get()).zzc);
            return zzhfdVarZze;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load app open ad.", e);
            return zzheh.zzc(new zzfuj(1, "remote exception"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final long zzb() {
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzX)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    @Nullable
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzdx zzc(Object obj) {
        try {
            return ((zzbhk) obj).zzg();
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Failed to get response info for the app open ad.", e);
            return null;
        }
    }

    public zzfuq(String str, ClientApi clientApi, Context context, int i2, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, @Nullable com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock, @Nullable zzfui zzfuiVar) {
        super(str, clientApi, context, i2, zzfnfVar, zzfpVar, zzceVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock, zzfuiVar);
    }
}
