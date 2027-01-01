package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzesm implements zzend {
    private final Context zza;
    private final zzcxv zzb;

    @Nullable
    private final zzbkm zzc;
    private final zzher zzd;
    private final zzfqv zze;

    public zzesm(Context context, zzcxv zzcxvVar, zzfqv zzfqvVar, zzher zzherVar, @Nullable zzbkm zzbkmVar) {
        this.zza = context;
        this.zzb = zzcxvVar;
        this.zze = zzfqvVar;
        this.zzd = zzherVar;
        this.zzc = zzbkmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar;
        return (this.zzc == null || (zzflvVar = zzflqVar.zzs) == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzesi zzesiVar = new zzesi(this, new View(this.zza), null, zzesk.zza, (zzflr) zzflqVar.zzu.get(0));
        zzcwr zzcwrVarZzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, null), zzesiVar);
        zzesl zzeslVarZzl = zzcwrVarZzf.zzl();
        zzflv zzflvVar = zzflqVar.zzs;
        final zzbkh zzbkhVar = new zzbkh(zzeslVarZzl, zzflvVar.zzb, zzflvVar.zza);
        zzfqp zzfqpVar = zzfqp.CUSTOM_RENDER_SYN;
        zzfqv zzfqvVar = this.zze;
        Objects.requireNonNull(zzfqvVar);
        return zzfqg.zzd(new zzfqb() { // from class: com.google.android.gms.internal.ads.zzesj
            @Override // com.google.android.gms.internal.ads.zzfqb
            public final /* synthetic */ void zza() throws RemoteException {
                this.zza.zzc(zzbkhVar);
            }
        }, this.zzd, zzfqpVar, zzfqvVar).zzj(zzfqp.CUSTOM_RENDER_ACK).zze(zzheh.zza(zzcwrVarZzf.zzi())).zzi();
    }

    public final /* synthetic */ void zzc(zzbkh zzbkhVar) throws RemoteException {
        this.zzc.zze(zzbkhVar);
    }
}
