package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeiy {
    private final Context zza;
    private final zzher zzb;
    private final zzher zzc;
    private final zzioz zzd;
    private final VersionInfoParcel zze;
    private final zzeiu zzf;
    private final zzeaw zzg;

    public zzeiy(Context context, zzher zzherVar, zzher zzherVar2, zzioz zziozVar, VersionInfoParcel versionInfoParcel, zzeiu zzeiuVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = zzherVar;
        this.zzc = zzherVar2;
        this.zzd = zziozVar;
        this.zze = versionInfoParcel;
        this.zzf = zzeiuVar;
        this.zzg = zzeawVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzc() {
        try {
            ((zzejt) this.zzd.zzb()).zzi(this.zze.afmaVersion);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqf)).booleanValue()) {
                zzeav zzeavVarZza = this.zzg.zza();
                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "ptard");
                zzeavVarZza.zzc("ptard", "l");
                zzeavVarZza.zzd();
            }
        } catch (RemoteException | NullPointerException e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqg)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "Preconnect Local");
            }
        }
    }

    public final void zza() {
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(this.zza.getPackageName())) {
            this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeiw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzb();
                }
            });
            return;
        }
        zzeiv zzeivVar = new zzeiv(this);
        zzeja zzejaVarZzb = this.zzf.zzb();
        zzejaVarZzb.zzb(zzeivVar);
        final zzehi zzehiVarZza = zzejaVarZzb.zza().zza();
        zzher zzherVar = this.zzb;
        Objects.requireNonNull(zzehiVarZza);
        zzherVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeix
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzehiVarZza.zza();
            }
        });
    }

    public final /* synthetic */ zzeaw zzd() {
        return this.zzg;
    }
}
