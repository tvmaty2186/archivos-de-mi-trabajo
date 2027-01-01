package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import defpackage.hl9;
import defpackage.lp4;
import defpackage.uy;
import defpackage.vb7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdvr extends zzbnw {
    private final Context zza;
    private final zzdre zzb;
    private zzdsd zzc;
    private zzdqz zzd;

    public zzdvr(Context context, zzdre zzdreVar, zzdsd zzdsdVar, zzdqz zzdqzVar) {
        this.zza = context;
        this.zzb = zzdreVar;
        this.zzc = zzdsdVar;
        this.zzd = zzdqzVar;
    }

    public final /* synthetic */ zzdqz zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final String zze(String str) {
        return (String) this.zzb.zzad().get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final zzbng zzf(String str) {
        return (zzbng) this.zzb.zzaa().get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final List zzg() {
        try {
            zzdre zzdreVar = this.zzb;
            hl9 hl9VarZzaa = zzdreVar.zzaa();
            hl9 hl9VarZzad = zzdreVar.zzad();
            String[] strArr = new String[hl9VarZzaa.c + hl9VarZzad.c];
            int i2 = 0;
            for (int i3 = 0; i3 < hl9VarZzaa.c; i3++) {
                strArr[i2] = (String) hl9VarZzaa.f(i3);
                i2++;
            }
            for (int i4 = 0; i4 < hl9VarZzad.c; i4++) {
                strArr[i2] = (String) hl9VarZzad.f(i4);
                i2++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final String zzh() {
        return this.zzb.zzS();
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzi(String str) {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null) {
            zzdqzVar.zza(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzj() {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null) {
            zzdqzVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final com.google.android.gms.ads.internal.client.zzea zzk() {
        return this.zzb.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzl() {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null) {
            zzdqzVar.zzd();
        }
        this.zzd = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final lp4 zzm() {
        return new vb7(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzn(lp4 lp4Var) {
        zzdsd zzdsdVar;
        Object objG = vb7.G(lp4Var);
        if (!(objG instanceof ViewGroup) || (zzdsdVar = this.zzc) == null || !zzdsdVar.zzd((ViewGroup) objG)) {
            return false;
        }
        this.zzb.zzT().zzaq(new zzdvq(this, NativeCustomFormatAd.ASSET_NAME_VIDEO));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzo() {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null && !zzdqzVar.zzM()) {
            return false;
        }
        zzdre zzdreVar = this.zzb;
        return zzdreVar.zzW() != null && zzdreVar.zzT() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzp() {
        zzdre zzdreVar = this.zzb;
        zzemy zzemyVarZzZ = zzdreVar.zzZ();
        if (zzemyVarZzZ == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Trying to start OMID session before creation.");
            return false;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzd(zzemyVarZzZ.zza());
        if (zzdreVar.zzW() == null) {
            return true;
        }
        zzdreVar.zzW().zze("onSdkLoaded", new uy(0));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzq(lp4 lp4Var) {
        zzdqz zzdqzVar;
        Object objG = vb7.G(lp4Var);
        if (!(objG instanceof View) || this.zzb.zzZ() == null || (zzdqzVar = this.zzd) == null) {
            return;
        }
        zzdqzVar.zzN((View) objG);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzr() {
        try {
            String strZzac = this.zzb.zzac();
            if (Objects.equals(strZzac, "Google")) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Illegal argument specified for omid partner name.");
            } else if (TextUtils.isEmpty(strZzac)) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Not starting OMID session. OM partner name has not been configured.");
            } else {
                zzdqz zzdqzVar = this.zzd;
                if (zzdqzVar != null) {
                    zzdqzVar.zzL(strZzac, false);
                }
            }
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final zzbnd zzs() throws RemoteException {
        try {
            return this.zzd.zzP().zza();
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzt(lp4 lp4Var) {
        zzdsd zzdsdVar;
        Object objG = vb7.G(lp4Var);
        if (!(objG instanceof ViewGroup) || (zzdsdVar = this.zzc) == null || !zzdsdVar.zze((ViewGroup) objG)) {
            return false;
        }
        this.zzb.zzU().zzaq(new zzdvq(this, NativeCustomFormatAd.ASSET_NAME_VIDEO));
        return true;
    }
}
