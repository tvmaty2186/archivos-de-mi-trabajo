package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbwg;
import com.google.android.gms.internal.ads.zzcbc;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.vb7;
import defpackage.yz0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzar extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbwg zzb;
    final /* synthetic */ zzaw zzc;

    public zzar(zzaw zzawVar, Context context, zzbwg zzbwgVar) {
        this.zza = context;
        this.zzb = zzbwgVar;
        Objects.requireNonNull(zzawVar);
        this.zzc = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zza() {
        zzay.zza().zzi(this.zza, zzay.zzg().afmaVersion, "gmob-apps", yz0.c(HandleInvocationsFromAdViewer.KEY_ACTION, "no_ads_fallback", "flow", "ads_preloader"), true);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final Object zzb() throws RemoteException {
        zzch zzcfVar;
        Context context = this.zza;
        vb7 vb7Var = new vb7(context);
        zzbjr.zza(context);
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zzmv)).booleanValue()) {
            return this.zzc.zzt().zza(this.zza, this.zzb);
        }
        try {
            zzci zzciVar = (zzci) com.google.android.gms.ads.internal.util.client.zzs.zza(context, "com.google.android.gms.ads.ChimeraAdPreloaderCreatorImpl", zzaq.zza);
            zzbwg zzbwgVar = this.zzb;
            IBinder iBinderZze = zzciVar.zze(vb7Var, zzbwgVar, ModuleDescriptor.MODULE_VERSION);
            if (iBinderZze == null) {
                zzcfVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                zzcfVar = iInterfaceQueryLocalInterface instanceof zzch ? (zzch) iInterfaceQueryLocalInterface : new zzcf(iBinderZze);
            }
            zzcfVar.zzl(zzbwgVar);
            return zzcfVar;
        } catch (RemoteException e) {
            e = e;
            zzaw zzawVar = this.zzc;
            zzawVar.zzs(zzcbc.zza(this.zza));
            zzawVar.zzr().zzh(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e2) {
            e = e2;
            zzaw zzawVar2 = this.zzc;
            zzawVar2.zzs(zzcbc.zza(this.zza));
            zzawVar2.zzr().zzh(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            zzaw zzawVar3 = this.zzc;
            zzawVar3.zzs(zzcbc.zza(this.zza));
            zzawVar3.zzr().zzh(e, "ClientApiBroker.getAdPreloader");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final Object zzc(zzco zzcoVar) throws RemoteException {
        return zzcoVar.zzg(new vb7(this.zza), this.zzb, ModuleDescriptor.MODULE_VERSION);
    }
}
