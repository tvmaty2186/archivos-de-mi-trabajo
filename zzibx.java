package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibx {
    public static zzhha zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        if (!zzhqq.zzd(zzhgoVar)) {
            j2b.m("keyset doesn't contain a valid primary key");
            return null;
        }
        zzhox zzhoxVar = (zzhox) zzhgoVar.zzf(zzhox.class);
        zzhoy zzhoyVarZza = (zzhoxVar == null || zzhoxVar.zza()) ? zzhpb.zza : zzhph.zza().zzb().zza(zzhgoVar, zzhoxVar, "public_key_sign", "sign");
        zzhgn zzhgnVar = (zzhgn) zzhgoVar;
        return new zzibv(new zzibw((zzhha) zzhqgVar.zza(zzhgnVar.zzc()), zzhgnVar.zzc().zzc()), zzhoyVarZza);
    }
}
