package com.google.android.gms.ads.internal.client;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcae;
import com.google.android.gms.internal.ads.zzcai;
import com.google.android.gms.internal.ads.zzcbc;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.vb7;
import defpackage.yz0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzac extends zzax {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzaw zzb;

    public zzac(zzaw zzawVar, Activity activity) {
        this.zza = activity;
        Objects.requireNonNull(zzawVar);
        this.zzb = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zza() {
        zzay.zza().zzi(this.zza, zzay.zzg().afmaVersion, "gmob-apps", yz0.c(HandleInvocationsFromAdViewer.KEY_ACTION, "no_ads_fallback", "flow", "ad_overlay"), true);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final Object zzb() throws RemoteException {
        Activity activity = this.zza;
        zzbjr.zza(activity);
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zzmv)).booleanValue()) {
            zzaw zzawVar = this.zzb;
            return zzawVar.zzq().zza(this.zza);
        }
        try {
            return zzcae.zzH(((zzcai) com.google.android.gms.ads.internal.util.client.zzs.zza(activity, "com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl", zzab.zza)).zze(new vb7(activity)));
        } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e) {
            zzaw zzawVar2 = this.zzb;
            zzawVar2.zzs(zzcbc.zza(this.zza.getApplicationContext()));
            zzawVar2.zzr().zzh(e, "ClientApiBroker.createAdOverlay");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final Object zzc(zzco zzcoVar) throws RemoteException {
        return zzcoVar.zzf(new vb7(this.zza));
    }
}
