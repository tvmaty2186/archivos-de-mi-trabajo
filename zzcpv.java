package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcpv implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzcpv(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzcpv zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzcpv(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcca zzb() {
        Context contextZza = ((zzcox) this.zza).zza();
        zzfrw zzfrwVar = (zzfrw) this.zzb.zzb();
        zzher zzherVarZzc = zzfpl.zzc();
        zzbvm zzbvmVarZza = com.google.android.gms.ads.internal.zzt.zzr().zza(contextZza, VersionInfoParcel.forPackage(), zzfrwVar);
        zzbvg zzbvgVar = zzbvj.zza;
        zzbvmVarZza.zza("google.afma.request.getAdDictionary", zzbvgVar, zzbvgVar);
        return new zzccd(contextZza, com.google.android.gms.ads.internal.zzt.zzr().zza(contextZza, VersionInfoParcel.forPackage(), zzfrwVar).zza("google.afma.sdkConstants.getSdkConstants", zzbvgVar, zzbvgVar), VersionInfoParcel.forPackage(), zzherVarZzc);
    }
}
