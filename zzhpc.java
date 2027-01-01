package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhpc implements zzhoj {
    static final /* synthetic */ zzhpc zza = new zzhpc();

    private /* synthetic */ zzhpc() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        int i2 = zzhpd.zza;
        zzhgz zzhgzVarZzb = ((zzhov) zzhgtVar).zzb();
        zzhgd zzhgdVarZzd = zzhok.zza().zzd(zzhgzVarZzb.zzc());
        if (zzhok.zza().zze(zzhgzVarZzb.zzc())) {
            zzhvg zzhvgVarZzd = zzhgdVarZzd.zzd(zzhgzVarZzb.zzd());
            return new zzhou(zzhgx.zza(zzhvgVarZzd.zza(), zzhvgVarZzd.zzb(), zzhqi.zzc(zzhvgVarZzd.zzi()), zzhgzVarZzb.zzb(), num), zzhga.zza());
        }
        j2b.m("Creating new keys is not allowed.");
        return null;
    }
}
