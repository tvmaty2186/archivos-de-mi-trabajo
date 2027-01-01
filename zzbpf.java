package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.formats.OnAdManagerAdViewLoadedListener;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbpf extends zzbon {
    private final OnAdManagerAdViewLoadedListener zza;

    public zzbpf(OnAdManagerAdViewLoadedListener onAdManagerAdViewLoadedListener) {
        this.zza = onAdManagerAdViewLoadedListener;
    }

    public final /* synthetic */ OnAdManagerAdViewLoadedListener zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final void zze(com.google.android.gms.ads.internal.client.zzbu zzbuVar, lp4 lp4Var) {
        if (zzbuVar == null || lp4Var == null) {
            return;
        }
        AdManagerAdView adManagerAdView = new AdManagerAdView((Context) vb7.G(lp4Var));
        try {
            if (zzbuVar.zzv() instanceof com.google.android.gms.ads.internal.client.zzg) {
                com.google.android.gms.ads.internal.client.zzg zzgVar = (com.google.android.gms.ads.internal.client.zzg) zzbuVar.zzv();
                adManagerAdView.setAdListener(zzgVar != null ? zzgVar.zzj() : null);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
        }
        try {
            if (zzbuVar.zzu() instanceof zzbgg) {
                zzbgg zzbggVar = (zzbgg) zzbuVar.zzu();
                adManagerAdView.setAppEventListener(zzbggVar != null ? zzbggVar.zzb() : null);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e2);
        }
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzbpe(this, adManagerAdView, zzbuVar));
    }
}
