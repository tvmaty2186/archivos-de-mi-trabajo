package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import defpackage.lp4;
import defpackage.vb7;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeol extends zzbxs {
    final /* synthetic */ zzeom zza;
    private final zzeng zzb;

    public /* synthetic */ zzeol(zzeom zzeomVar, zzeng zzengVar, byte[] bArr) {
        Objects.requireNonNull(zzeomVar);
        this.zza = zzeomVar;
        this.zzb = zzengVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zze(lp4 lp4Var) throws RemoteException {
        this.zza.zzd((View) vb7.G(lp4Var));
        ((zzeos) this.zzb.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzf(String str) throws RemoteException {
        ((zzeos) this.zzb.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        ((zzeos) this.zzb.zzc).zzx(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzh(zzbwp zzbwpVar) throws RemoteException {
        this.zza.zze(zzbwpVar);
        ((zzeos) this.zzb.zzc).zzj();
    }
}
