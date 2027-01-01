package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfgh implements zzipf {
    public static zzfdy zza(Context context, zzcfw zzcfwVar, zzcfx zzcfxVar, Object obj, zzffa zzffaVar, zzffu zzffuVar, zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, zzioz zziozVar4, zzioz zziozVar5, zzioz zziozVar6, zzioz zziozVar7, Executor executor, zzfrt zzfrtVar) {
        HashSet hashSet = new HashSet();
        hashSet.add((zzffn) obj);
        hashSet.add(zzffaVar);
        hashSet.add(zzffuVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgZ)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzha)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar2.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhc)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar4.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhd)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar5.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeh)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar7.zzb());
        }
        return new zzfdy(context, executor, hashSet, zzfrtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }
}
