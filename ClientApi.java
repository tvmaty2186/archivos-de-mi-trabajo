package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzbq;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.ads.internal.client.zzch;
import com.google.android.gms.ads.internal.client.zzcn;
import com.google.android.gms.ads.internal.client.zzcy;
import com.google.android.gms.ads.internal.client.zzdt;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzac;
import com.google.android.gms.ads.internal.overlay.zzag;
import com.google.android.gms.ads.internal.overlay.zzai;
import com.google.android.gms.ads.internal.overlay.zzaj;
import com.google.android.gms.ads.internal.overlay.zzv;
import com.google.android.gms.ads.internal.overlay.zzw;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbnk;
import com.google.android.gms.internal.ads.zzbnp;
import com.google.android.gms.internal.ads.zzbru;
import com.google.android.gms.internal.ads.zzbrx;
import com.google.android.gms.internal.ads.zzbwg;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzccw;
import com.google.android.gms.internal.ads.zzcdm;
import com.google.android.gms.internal.ads.zzcfq;
import com.google.android.gms.internal.ads.zzcoo;
import com.google.android.gms.internal.ads.zzdrx;
import com.google.android.gms.internal.ads.zzdrz;
import com.google.android.gms.internal.ads.zzecn;
import com.google.android.gms.internal.ads.zzeto;
import com.google.android.gms.internal.ads.zzfgr;
import com.google.android.gms.internal.ads.zzfif;
import com.google.android.gms.internal.ads.zzfjv;
import com.google.android.gms.internal.ads.zzflj;
import defpackage.lp4;
import defpackage.vb7;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class ClientApi extends zzcn {
    @KeepForSdk
    public ClientApi() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zza(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzbwg zzbwgVar, int i2) {
        Context context = (Context) vb7.G(lp4Var);
        zzfif zzfifVarZzj = zzcoo.zza(context, zzbwgVar, i2).zzj();
        zzfifVarZzj.zzd(context);
        zzfifVarZzj.zzb(zzrVar);
        zzfifVarZzj.zzc(str);
        return zzfifVarZzj.zza().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zzb(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzbwg zzbwgVar, int i2) {
        Context context = (Context) vb7.G(lp4Var);
        zzfjv zzfjvVarZzn = zzcoo.zza(context, zzbwgVar, i2).zzn();
        zzfjvVarZzn.zzd(context);
        zzfjvVarZzn.zzb(zzrVar);
        zzfjvVarZzn.zzc(str);
        return zzfjvVarZzn.zza().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbq zzc(lp4 lp4Var, String str, zzbwg zzbwgVar, int i2) {
        Context context = (Context) vb7.G(lp4Var);
        return new zzeto(zzcoo.zza(context, zzbwgVar, i2), context, str);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbnk zzd(lp4 lp4Var, lp4 lp4Var2) {
        return new zzdrz((FrameLayout) vb7.G(lp4Var), (FrameLayout) vb7.G(lp4Var2), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzccw zze(lp4 lp4Var, zzbwg zzbwgVar, int i2) {
        Context context = (Context) vb7.G(lp4Var);
        zzflj zzfljVarZzq = zzcoo.zza(context, zzbwgVar, i2).zzq();
        zzfljVarZzq.zzc(context);
        return zzfljVarZzq.zza().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcaf zzf(lp4 lp4Var) {
        Activity activity = (Activity) vb7.G(lp4Var);
        AdOverlayInfoParcel adOverlayInfoParcelZza = AdOverlayInfoParcel.zza(activity.getIntent());
        if (adOverlayInfoParcelZza == null) {
            return new zzw(activity);
        }
        int i2 = adOverlayInfoParcelZza.zzk;
        if (i2 == 1) {
            return new zzv(activity);
        }
        if (i2 == 2) {
            return new zzai(activity);
        }
        if (i2 == 3) {
            return new zzaj(activity);
        }
        if (i2 != 4) {
            return i2 != 5 ? new zzw(activity) : new zzag(activity);
        }
        return new zzac(activity, adOverlayInfoParcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzch zzg(lp4 lp4Var, zzbwg zzbwgVar, int i2) {
        return zzcoo.zza((Context) vb7.G(lp4Var), zzbwgVar, i2).zzf();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcy zzh(lp4 lp4Var, int i2) {
        return zzcoo.zza((Context) vb7.G(lp4Var), null, i2).zze();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    @Deprecated
    public final zzbu zzi(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, int i2) {
        return new zzs((Context) vb7.G(lp4Var), zzrVar, str, new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, i2, true, false));
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbnp zzj(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3) {
        return new zzdrx((View) vb7.G(lp4Var), (HashMap) vb7.G(lp4Var2), (HashMap) vb7.G(lp4Var3));
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcdm zzk(lp4 lp4Var, String str, zzbwg zzbwgVar, int i2) {
        Context context = (Context) vb7.G(lp4Var);
        zzflj zzfljVarZzq = zzcoo.zza(context, zzbwgVar, i2).zzq();
        zzfljVarZzq.zzc(context);
        zzfljVarZzq.zzb(str);
        return zzfljVarZzq.zza().zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zzl(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzbwg zzbwgVar, int i2) {
        Context context = (Context) vb7.G(lp4Var);
        zzfgr zzfgrVarZzl = zzcoo.zza(context, zzbwgVar, i2).zzl();
        zzfgrVarZzl.zzb(str);
        zzfgrVarZzl.zzc(context);
        return zzfgrVarZzl.zza().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcfq zzm(lp4 lp4Var, zzbwg zzbwgVar, int i2) {
        return zzcoo.zza((Context) vb7.G(lp4Var), zzbwgVar, i2).zzs();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbzy zzn(lp4 lp4Var, zzbwg zzbwgVar, int i2) {
        return zzcoo.zza((Context) vb7.G(lp4Var), zzbwgVar, i2).zzu();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbrx zzo(lp4 lp4Var, zzbwg zzbwgVar, int i2, zzbru zzbruVar) {
        Context context = (Context) vb7.G(lp4Var);
        zzecn zzecnVarZzA = zzcoo.zza(context, zzbwgVar, i2).zzA();
        zzecnVarZzA.zzc(context);
        zzecnVarZzA.zzb(zzbruVar);
        return zzecnVarZzA.zza().zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzdt zzp(lp4 lp4Var, zzbwg zzbwgVar, int i2) {
        return zzcoo.zza((Context) vb7.G(lp4Var), zzbwgVar, i2).zzC();
    }
}
