package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbnj;
import com.google.android.gms.internal.ads.zzbnn;
import com.google.android.gms.internal.ads.zzcbc;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.vb7;
import defpackage.yz0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzav extends zzax {
    final /* synthetic */ FrameLayout zza;
    final /* synthetic */ FrameLayout zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ zzaw zzd;

    public zzav(zzaw zzawVar, FrameLayout frameLayout, FrameLayout frameLayout2, Context context) {
        this.zza = frameLayout;
        this.zzb = frameLayout2;
        this.zzc = context;
        Objects.requireNonNull(zzawVar);
        this.zzd = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zza() {
        zzay.zza().zzi(this.zzc, zzay.zzg().afmaVersion, "gmob-apps", yz0.c(HandleInvocationsFromAdViewer.KEY_ACTION, "no_ads_fallback", "flow", "native_ad_view_delegate"), true);
        return new zzfk();
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final Object zzb() throws RemoteException {
        Context context = this.zzc;
        zzbjr.zza(context);
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zzmv)).booleanValue()) {
            zzaw zzawVar = this.zzd;
            return zzawVar.zzp().zza(this.zzc, this.zza, this.zzb);
        }
        try {
            return zzbnj.zzdH(((zzbnn) com.google.android.gms.ads.internal.util.client.zzs.zza(context, "com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl", zzau.zza)).zze(new vb7(context), new vb7(this.zza), new vb7(this.zzb), ModuleDescriptor.MODULE_VERSION));
        } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e) {
            zzaw zzawVar2 = this.zzd;
            zzawVar2.zzs(zzcbc.zza(this.zzc));
            zzawVar2.zzr().zzh(e, "ClientApiBroker.createNativeAdViewDelegate");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final Object zzc(zzco zzcoVar) throws RemoteException {
        return zzcoVar.zzd(new vb7(this.zza), new vb7(this.zzb));
    }
}
